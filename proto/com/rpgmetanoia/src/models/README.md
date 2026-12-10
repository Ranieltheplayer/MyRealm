# Model architecture: current state and refactoring guide

This document records an initial, conservative review of MyRealm's model
architecture. It describes what the code does today and proposes an order for
future investigation. The examples below are discussion aids, not approved
implementation changes. Preserve existing gameplay and public APIs unless a
specific change is reviewed, approved, and validated.

## Scope and principles

The initial review followed the `Bandittos` NPC model into the shared
`Entity`, `Family`, and behavior types. It also checked the source tree for an
obvious `modelcreationhandler` package, registries, and build descriptors.
No `modelcreationhandler` package or registry abstraction was found under
`src` in that search. This is a bounded first pass, not a claim that every
model, behavior, or call site has been audited.

Use the following principles for subsequent work:

- Keep the existing package structure and concrete game-content models.
- Make changes one area at a time; do not combine API migrations with unrelated
  architecture work.
- Preserve current ordering, capacity, null, invalid-index, and removal
  behavior unless a gameplay/API change is explicitly approved.
- Prefer a small compatibility-preserving improvement over a new framework.
- Verify call sites and tests before broadening a refactor.
- Do not add database or networking infrastructure as part of model cleanup.

## Current structure

| Area | Current responsibility | Relevant code |
| --- | --- | --- |
| Shared runtime models | Mutable state and common operations for entities, skills, items, equipment, locations, and other model categories | [`common/models/`](../common/models/) |
| Game-content models | Concrete authored game content, organized by category and world/domain subpackages | This `models` package and its subpackages |
| Model capabilities | Small interfaces such as damage, health, attack, inventory, and equipment capabilities | [`blueprints/models/entity/`](../blueprints/models/entity/) |
| Behavior categories | Category types for entity, item, equipment, skill, environment, and other behaviors | [`behavior/types/`](../behavior/types/) |
| Runnable behavior implementations | Concrete actions; entity actions commonly extend `EntityBehavior` and implement `Runnable` | [`behavior/runnables/`](../behavior/runnables/) |
| Model identity | Integer ID and name held by a mutable identity object | [`Identity.java`](./Identity.java) |

`Bandittos` is a concrete entity model. It delegates storage and core state to
`Entity`, implements entity capability interfaces, and exposes a few
forwarding methods. Its constructor selects the available skill and behavior
capacities. This is representative of the current inheritance/composition
boundary; it does not by itself establish that every concrete model needs
refactoring.

## Storage contract: `Entity`, `Family`, and `Skill`

### Current implementation

[`Entity`](../common/models/Entity.java) owns five arrays: equipment, inventory
items, materials, skills, and entity behaviors. Constructors allocate them at
the requested capacity, clamp negative capacities to zero, and keep a separate
count for each array. Its public operations add, read by index, pop, or pop
and return entries.

The current observable behavior is:

- Storage has a fixed capacity; adding a null entry or adding when full is
  ignored.
- Index reads outside the populated range return `null`.
- Pop operations remove the last populated entry (LIFO) and clear the vacated
  array cell.
- Counts describe the populated prefix, not the allocated capacity.
- `pushFamilialBehavior()` copies the family's current behaviors into the
  entity's behavior storage; it does not create a live view.
- The entity constructor that accepts combat statistics allocates zero
  equipment, inventory, material, skill, and behavior slots.

[`Family`](../common/models/submodels/Family.java) applies the same
fixed-capacity, counted-array, LIFO pattern to entity behaviors, with a default
capacity of 10. [`Skill`](../common/models/Skill.java) uses it for skill
behaviors, but its no-argument constructor defaults to zero behavior capacity.
These differences are existing API behavior and should not be normalized
without call-site review.

### Trade-offs and limitations

Arrays are a reasonable choice when capacity is deliberately fixed and indexed
access is part of the model contract: they have low overhead, predictable
memory use, and direct slot access. However, the current API makes capacity
constraints implicit: callers cannot distinguish a successful add from a
silently ignored add, and runtime growth requires constructing a differently
sized model. Separate counters and array operations also repeat across model
classes.

An `ArrayList` could retain insertion order, indexed reads, and last-entry
removal while growing as needed. Its costs include resizing/allocation and
changed capacity/overflow behavior. It would not be a drop-in replacement if
existing callers depend on a full collection ignoring additions or on counts
being bounded by constructor capacity. Equipment may have genuinely fixed
slots, whereas an inventory may be dynamic; those are different requirements
and should not be forced into one collection policy.

### Safe next investigation

Before changing storage, audit constructors and calls to `push*`, `return*`,
`pop*`, and `get*Count` across all relevant model packages. Establish whether
each structure represents named slots, an ordered container, a stack, or a
capacity-limited list. Then propose the smallest API-compatible change and add
tests for full capacity, null input, invalid indexes, ordering, count changes,
and pop behavior.

### Collection audit update

A follow-up reference search found that the `Entity` collection mutators and
accessors are mostly surfaced by concrete entity wrappers; the only additional
forwarders found for equipment, inventory items, and materials are in
[`Player`](../models/entity/Player.java). No gameplay call sites were found
directly using those `Entity` APIs in the searched source tree. The existing
[`ModelErrorRegressionTest`](../../test/ModelErrorRegressionTest.java) checks
behavior forwarding and family behavior copying, but does not exercise entity
collection capacity, null input, invalid indexes, or ordering.

This evidence does not establish that dynamic storage is needed. Retain the
fixed arrays for now: replacing them with growing lists would change the
existing bounded-capacity behavior, while named equipment slots and the
intended growth rules for inventory, materials, skills, and behaviors have not
been established. Before proposing a storage migration, clarify those rules
and add focused tests for the existing behavior. The `Bandittos` capacity
constructor currently allocates skill and behavior slots only; its combat
statistics constructor inherits `Entity`'s zero-capacity storage defaults.
This is documented behavior, not a defect to change without requirements.

### Repository-wide collection review

A source-wide field search found bounded object arrays in 13 shared model
classes: `Entity`, `Location`, `Continent`, `World`, `Equipment`, `Item`,
`Material`, `Skill`, `Family`, `Enchantment`, `Weather`, `Stability`, and
`Environment`. These fields represent constructor-capacity-limited, ordered
collections with indexed access and tail removal; they are not unbounded
registries or lookup tables. `Entity` and model wrappers mostly expose counts
and controlled push/read/pop operations rather than the backing arrays.

The source also contains fixed-size `int[]` return values for equipment
attributes (two- or three-value tuples), plus fresh arrays returned by
equipment enchantment accessors. Those arrays have a different role from
mutable model storage and should not be converted to collection types merely
for consistency.

**Recommendation:** retain these arrays for now. They match the established
capacity and indexing contracts, and the repository has no call sites showing
that these sequences must grow, be searched by key, or enforce uniqueness.
Replacing them with `ArrayList` would add mutable storage machinery without
addressing a demonstrated requirement; replacing them with maps or sets would
change ordering or duplicate semantics. Revisit individual collections when a
caller establishes different requirements. No collection storage migration
was made.

For example, a future growing ordered container might use a private
`List<Item>` while exposing only the existing controlled operations:

```java
private final List<Item> inventory = new ArrayList<>();

public void pushObj(Item item) {
    if (item != null) {
        inventory.add(item);
    }
}
```

This is illustrative only: it changes the current fixed-capacity behavior and
must not be applied until that gameplay/API change is approved.

## Behaviors

### Current implementation

[`Behavior`](../blueprints/models/family/Behavior.java) is an empty marker
interface. The category classes, including
[`EntityBehavior`](../behavior/types/EntityBehavior.java), are also marker
types. Concrete entity actions such as
[`Attack`](../behavior/runnables/entity/Attack.java) extend a category type and
implement Java's `Runnable`; the example's `run()` body is empty. The shared
models store behavior objects, but the reviewed code does not define a
category-wide execution context or result type.

### Options and trade-offs

A common execution contract could make invocation and outcomes more explicit,
but a contract is useful only if behavior categories share meaningful input
and output. Entity actions may need actors, targets, and combat state, while
weather, item, and equipment behavior may require different data. Forcing all
of these into one generic interface can create empty parameters, unsafe casts,
or a broad context object that couples otherwise separate systems.

If a later audit finds a real shared contract, a narrowly typed design could
look like:

```java
interface Behavior<C, R> {
    R execute(C context);
}
```

Do not introduce this interface simply to replace `Runnable`. First inspect
how behaviors are invoked, scheduled, tested, and expected to report failure.
Potentially retain separate category types and define execution contracts only
for categories with genuinely shared semantics.

### Behavior execution audit update

The behavior categories in
[`behavior/types/`](../behavior/types/) are marker classes implementing the
empty [`Behavior`](../blueprints/models/family/Behavior.java) interface.
Concrete runnable classes extend those category classes and implement
`Runnable`; for example, [`Attack`](../behavior/runnables/entity/Attack.java)
has an empty `run()` body. The source tree contains runnable implementations
across entity, item, material, skill, equipment, and enchantment categories.

The source search found no general dispatch path invoking stored entity, item,
skill, or equipment behaviors. The `run()` call sites found are the optional
callbacks accepted by equipment lifecycle methods: break, fix, and obtain in
the four equipment base classes, including
[`WeaponEquipment`](../models/equip/weapon/WeaponEquipment.java). Those
callbacks are separate from the `EquipmentBehavior` objects stored by
[`Equipment`](../common/models/Equipment.java).

**Recommendation:** do not add `Behavior<C, R>` or replace `Runnable` yet.
There is no established invocation owner, execution context, result handling,
or error policy to preserve, and the behavior categories may need different
inputs. Before introducing a contract, define one concrete use case and its
calling path; then add a narrowly typed contract only for categories that
share that use case. Keep equipment lifecycle callbacks distinct unless their
semantics are deliberately redesigned.

## Entity attack delegation

### Before the refactor

All 111 in-repository entity classes implementing `CanAttack` repeat the same
`attack()` implementation, forwarding directly to `Entity.getAttack()`.
`Entity` is the only in-repository implementation of `getAttack()`. Damage
handling is not uniform: some entity classes clamp negative damage to zero,
while others pass the raw value to `setHp`.

### Implemented change

`CanAttack` now requires `getAttack()` and provides `attack()` as a default
method delegating to that stat. The identical overrides were removed from all
111 entity classes. All `getDamaged()` implementations remain unchanged.

This keeps each model's existing `CanAttack` classification and preserves the
current attack result while removing repeated forwarding code. The trade-off
is a public interface contract change: implementers must expose an attack stat.
All current implementers inherit `getAttack()` from `Entity`; the
repository-wide compile and regression test pass. This does not claim that
attack and damage need a shared execution model.

The same entity audit found that all 111 concrete entity classes also repeated
five public behavior-forwarding methods already exposed by `Entity`: push a
behavior, copy familial behaviors, return a behavior by slot, pop and return,
and pop. Those identical wrappers and their now-unused imports were removed.
The methods remain available through inheritance with the same signatures.
The existing regression test exercises behavior push, indexed return, familial
copy, and both pop forms on a concrete NPC.

## Equipment behavior forwarding

### Before the refactor

All 154 equipment model classes repeated four methods that only forwarded
equipment behavior operations to the inherited `Equipment` implementation:
push, indexed return, pop-and-return, and pop.

### Implemented change

Removed those 616 overrides and now-unused `EquipmentBehavior` imports. The
methods remain available with the same public signatures through `Equipment`.
Equipment-specific aliases, enchantment operations, durability, and individual
stat tuples were left in each model class.

The regression test stores, reads, and removes an equipment behavior through a
concrete `Dog` instance. Full compilation and the regression test pass.

Damage handling also had exactly two repeated implementations across those
111 entities. Seventy-five clamp negative amounts to zero before reducing HP;
36 subtract the raw amount, so a negative value can increase HP. `Entity` now
owns one protected helper for each existing rule, and each concrete
`getDamaged()` method delegates to its original rule. This deliberately
preserves the inconsistent gameplay semantics instead of silently choosing
one. The regression test covers negative input for one entity of each group.

## Definitions, instances, identifiers, and registries

### Current evidence

The reviewed `Entity` and `Skill` models each hold an `Identity`. Its ID is an
integer, the first `setId` call locks later ID assignments, and its name
remains mutable. `Identity` implements `Serializable`, but that alone does not
provide a persistence format or guarantee that the rest of a model graph can
be safely saved and restored.

The model tree contains many concrete game-content classes, while shared model
state lives in `common/models`. No registry abstraction was identified in the
repository-wide Java search. No `modelcreationhandler` package or registration
API was found. The in-repository `Main.main` method is empty, and the
`application`, `core`, `repository`, and `services` source directories contain
no Java implementation classes. No in-repository calls to the identity
generation/accessor methods or model-ID lookup were found outside their
declarations and forwarding wrappers.

### Model creation and lookup audit update

The current codebase defines many concrete content classes but does not show
an application bootstrap, model construction pipeline, or identifier-based
retrieval path. `Identity` has an integer ID that locks on its first setter
call and a mutable name, but no repository code currently demonstrates ID
uniqueness, lookup, or registration semantics.

**Recommendation:** do not add a generic registry yet. Without an existing
creation or lookup flow, a registry would introduce registration order,
duplicate-key, missing-key, and object-lifecycle policies without callers to
validate them. First establish how the game bootstraps and chooses content;
then, if repeated identifier lookup is required, propose a registry for one
specific content category with explicit key scope and duplicate behavior.
Keep definitions and mutable runtime instances separate only after their
lifecycle is demonstrated.

### Recommendations to investigate, not decisions

- **Definitions versus instances:** Inspect item, equipment, and entity
  construction and mutation before introducing `ItemDefinition` or similar.
  A definition/instance split can avoid copying reusable static properties and
  clarify per-player state such as durability or quantity. It can also add
  indirection and migration work to inventory, equipment, crafting, combat,
  and save code. Begin only where repeated evidence shows static and runtime
  state are mixed.
- **Registries:** If the game needs lookup by stable identifier, consider a
  small typed registry with registration, lookup, existence checks, and
  explicit duplicate handling. Keep mutable runtime instances out of a
  definition registry unless the intended lifecycle is clear. A shared
  generic registry can reduce repetition, but category-specific validation
  and lifecycle rules may justify separate wrappers.
- **IDs and relationships:** Retain direct object references where they
  express active in-memory relationships well. Use stable IDs at persistence
  or network boundaries when object identity must survive reload or process
  boundaries. Before relying on IDs, define uniqueness scope, assignment
  timing, and duplicate behavior; an integer field alone does not guarantee
  stable global identifiers.
- **Enums:** Use enums for a category only after confirming its values are
  closed and code-defined. Do not encode expandable authored content (such as
  player-created items or skills) as enum constants. A fixed equipment slot
  may be an enum candidate only if the existing equipment model actually has
  named, closed slot categories.

These are separate investigations. None requires replacing the current model
hierarchy or adding a database/network layer.

## Persistence and networking readiness

The mutable state in common models, integer IDs, and `Serializable` identity
provide some useful starting points, but the review did not verify object-graph
serialization, versioning, schema evolution, deterministic identity
assignment, or re-linking relationships after loading. Do not infer persistence
readiness from `Serializable`.

Before implementing persistence or networking, identify which fields are
definition data versus runtime state, specify stable identifiers and
relationship ownership, and decide how model versions and invalid references
are handled. Keep those concerns outside gameplay behavior until explicitly
requested.

## Incremental work and verification plan

Treat each row as a separate review and approval point. Do not begin the next
row until the current change has been reviewed and its validation results are
known.

| Stage | Current implementation / proposed work | Main impact and risk | Verification before proceeding |
| --- | --- | --- | --- |
| 1. Architecture baseline (this document) | Record observed model, identity, storage, and behavior contracts; keep proposals non-binding. | Documentation only; no Java API or gameplay changes. | Check links and statements against source. |
| 2. Collection semantics | Repository-wide stateful-array audit complete; retain explicitly bounded indexed collections and fixed-size value tuples until a caller demonstrates a need for growth, key lookup, or uniqueness. | Public method behavior, constructor capacities, ordering, and silent full-capacity behavior may be depended on widely. | For any future collection change, compile; run focused model tests; add edge cases for capacity, null, ordering, invalid indexes, and removal; search references. |
| 2a. Entity forwarding duplication | Completed: `CanAttack` supplies shared stat-to-attack delegation; 111 attack overrides and 555 identical inherited behavior wrappers were removed. | Public interface now requires `getAttack()`; inherited behavior APIs keep their existing signatures. | Full `javac` compile and `ModelErrorRegressionTest` pass; no duplicate forwarding overrides remain. |
| 2b. Entity damage duplication | Completed: 111 damage implementations delegate to two explicit `Entity` helpers, retaining 75 clamped and 36 raw-damage contracts. | Subclasses still expose `getDamaged()` and preserve their current gameplay semantics. | Regression test checks negative damage in each group; full compile and test pass. |
| 2c. Equipment forwarding duplication | Completed: removed four redundant inherited behavior wrappers from each of 154 equipment models. | Existing public APIs are inherited from `Equipment`; content aliases and stat values remain local. | Concrete equipment behavior forwarding regression plus full compile and test pass. |
| 3. Behavior execution | First-pass audit found marker categories and no general dispatch path; defer a shared execution contract until a concrete context, result, and invocation owner are established. | Could affect scheduling, action implementations, and category boundaries; equipment `Runnable` callbacks are a separate existing API. | Before any code change, compile affected categories; test invocation and outcome handling; inspect implementations and callers. |
| 4. Model creation and lookup | Repository-wide first-pass audit found no model creation pipeline, registry, or ID-based lookup path; defer registry work until bootstrap and lookup requirements exist. | Registration order, duplicate IDs, initialization, and mutable-instance lifecycle would otherwise be invented without callers. | Revisit once a concrete creation flow exists; test registration, lookup, duplicates, missing IDs, initialization, and caller migration. |
| 5. Definitions and runtime state | Trace item/entity/skill lifecycles across inventory, equipment, crafting, and combat; split only a demonstrated responsibility. | Broad constructor and type changes can affect many concrete content classes and gameplay systems. | Test affected lifecycle flows and compatibility; compile all content models; inspect persistence assumptions. |
| 6. IDs and fixed classifications | Define identity scope and closed category sets before considering ID or enum changes. | Existing IDs and serialized/model references may be externally relied upon. | Test assignment, uniqueness rules, lookup, conversion, and legacy compatibility. |
| 7. Persistence readiness | Document state ownership, stable references, and versioning requirements without adding infrastructure unless requested. | Incorrect assumptions can make future save/load or multiplayer migrations costly. | Review round-trip requirements and relationship reconstruction before any implementation. |

## Repository verification notes

The repository includes a standalone regression test at
[`ModelErrorRegressionTest.java`](../../test/ModelErrorRegressionTest.java),
which exercises selected model behavior, including entity behavior forwarding.
It also checks that item, material, skill, enchantment, and location models
inherit the common behavior-storage API.
No Maven or Gradle build descriptor was found at the repository root in the
initial scan. Before a code change, confirm the project's current compile/test
command and use the smallest applicable validation; do not introduce a new
build system as part of this refactoring.

## Change log

- Initial review: documented the observed `Entity`/`Family`/`Skill` storage
  contracts, marker/runnable behavior structure, model identity limitations,
  and a staged plan for future approved work. No Java behavior was changed.
- Collection follow-up: searched `Entity` collection API references and the
  regression test; documented the limited caller evidence and retained the
  current fixed-capacity behavior pending clarified requirements. No Java
  behavior was changed.
- Behavior follow-up: traced category types, runnable implementations, and
  `run()` call sites; documented the distinction between stored behaviors and
  equipment lifecycle callbacks. No shared execution contract or Java
  behavior change was introduced.
- Model creation follow-up: searched the Java tree for registries, model
  creation handlers, ID use, and bootstrap code; documented that no in-repo
  creation/lookup flow currently justifies a registry. No Java behavior was
  changed.
- Entity attack delegation: moved the common stat forwarding into `CanAttack`
  and removed 111 identical overrides. Removed 555 redundant entity behavior
  wrappers whose signatures are inherited from `Entity`. Centralized the two
  existing damage rules in `Entity` without changing which entities use each.
  Added focused regression assertions; full compilation and the standalone
  regression test pass.
- Equipment model cleanup: removed 616 exact behavior forwarders from 154
  equipment classes, retaining inherited APIs and authored equipment-specific
  values. A concrete equipment regression test and full compilation pass.
- Item, material, skill, enchantment, and location model cleanup: removed 1,048
  exact behavior forwarders from 262 classes. These classes retain behavior
  access through their shared parent models; regression checks cover each
  category, and full-source compilation and the standalone test pass.
- Currency model cleanup: moved the 13 repeated compatibility methods from five
  currency classes to their shared `GameCurrency` base. Existing concrete
  currency method names remain available through inheritance, with a regression
  test for identity, ratio, and amount operations.
- Repository-wide collection review: inventoried the stateful object-array
  fields and fixed-width equipment value arrays. Retained them because their
  current bounded/indexed semantics fit the available requirements; no storage
  behavior or public collection API was changed.