package cprototype.com.rpgmetanoia.src;

/**
 * Repository-wide implementation requirements discovered during the source audit.
 *
 * This file is a planning contract only. It declares no game behavior and contains
 * no implementation methods.
 */
public interface RepositoryRequirements
{
    String PRIORITY_CRITICAL = "CRITICAL";
    String PRIORITY_HIGH = "HIGH";
    String PRIORITY_MEDIUM = "MEDIUM";
    String PRIORITY_LOW = "LOW";

    String STATUS_NOT_STARTED = "NOT_STARTED";
    String STATUS_IN_PROGRESS = "IN_PROGRESS";
    String STATUS_COMPLETE = "COMPLETE";

    /*
     * Build and validation
     *
     * CRITICAL - add a build manifest (Maven or Gradle) at the repository root.
     *            It must compile both cprototype and proto with explicit source roots.
     * CRITICAL - add a focused test command and make the existing regression test
     *            runnable by the build.
     * HIGH     - add a CI workflow that compiles, tests, and checks formatting.
     * HIGH     - remove /tmp and IDE output assumptions and document all required
     *            Java and build-tool versions.
     */

    /*
     * Phase 2 model and presentation work
     *
     * CRITICAL - implement the cprototype common model before extending feature
     *            classes: identity, component, entity, item, location, token,
     *            ability, skill, and interaction contracts are incomplete.
     * CRITICAL - add sprite and animated-sprite resource loading, rendering, and
     *            frame/update contracts.
     * HIGH     - define a renderer API for background, object, player, skill, and
     *            UI assets; resource README directories currently contain no assets.
     * HIGH     - define animation state, frame timing, looping, interpolation, and
     *            lifecycle behavior for animated sprites.
     */

    /*
     * Game runtime
     *
     * CRITICAL - complete Game start/stop lifecycle, thread safety, frame timing,
     *            shutdown, and exception handling.
     * HIGH     - implement Render and Updater behavior and connect them to a game
     *            loop, scene graph, and asset manager.
     * HIGH     - implement or remove Noder; it is currently empty.
     * HIGH     - replace the empty Main implementations with a real application
     *            bootstrap or remove unused entry points.
     * MEDIUM   - review the empty and marker-only blueprint interfaces and turn
     *            them into explicit contracts only where they are domain-required.
     */

    /*
     * Naming and package consistency
     *
     * CRITICAL - reconcile MergableComponent with MergeableComponent.
     *            Do not ship both spellings as separate public types.
     * CRITICAL - choose one package layout (cprototype-composed or proto-composed)
     *            and remove or clearly isolate the competing duplicate implementation.
     * HIGH     - reconcile duplicate cprototype marker classes and package
     *            coverage/marker taxonomies.
     * MEDIUM   - add package and naming conventions for similarly named domain
     *            types across the proto tree.
     * MEDIUM   - compile the proto tree as part of normal build validation.
     */

    /*
     * Persistence and data
     *
     * HIGH - define Serializable compatibility and schema/version policy for
     *        Serializer, including safe deserialization and validation.
     * HIGH - define and test persistence boundaries for player data, game data,
     *        caches, registries, repositories, and external/internal paths.
     * MEDIUM - decide whether Java object serialization is the supported format;
     *        otherwise add an explicit structured format and migration policy.
     */

    /*
     * Domain completeness
     *
     * CRITICAL - inventory the empty interfaces and stub classes in each blueprint
     *            family before implementation; the proto and cprototype domains
     *            overlap but are not semantically aligned.
     * HIGH     - define merge, craft, enchant, equip, trade, consume, discard,
     *            persist, transfer, and limited-resource semantics.
     * HIGH     - define interaction participants and outcomes for NPC, player,
     *            item, system, and free interactions.
     * HIGH     - define entity, location, family, behavior, and effect lifecycles
     *            and establish ownership rules for nested components.
     * MEDIUM   - expand the regression test into a full JUnit test suite.
     */

    /*
     * Documentation
     *
     * MEDIUM - replace README placeholders with architecture, build, test, run,
     *          and contribution instructions.
     * MEDIUM - document the relationship and migration status of proto versus
     *          cprototype.
     * LOW    - add license headers only after confirming the project license policy.
     */
}
