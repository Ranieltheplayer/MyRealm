ppackage com.rpgmetanoia.src.blueprints.models.enchantment;

import com.rpgmetanoia.src.models.Identity;

public interface Obtainable {
    void obtain();
    void obtainWith(Identity anyID);
    void obtainBy(Identity obtainMethodID);
    void obtainThroughRequired();
}
