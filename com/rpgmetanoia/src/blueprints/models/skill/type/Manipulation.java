package com.rpgmetanoia.src.blueprints.models.skill.type;

import com.rpgmetanoia.src.common.models.Item;
import com.rpgmetanoia.src.models.Identity;

public interface Manipulation {
    void manipulate(Identity anyID);
    Item manipulate(Identity anyID, Identity methodID);
}
