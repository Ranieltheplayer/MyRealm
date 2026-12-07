package com.rpgmetanoia.src.models;

import java.io.Serializable;

public class Identity implements Serializable {
    private static final long serialVersionUID = 1L;

    private int ID;
    private String name;
    private boolean lockID = false;

    public int getNumeralID() {
        return ID;
    }

    public String getIDName() {
        return name;
    }

    public void setID(int id) {
        if (lockID) return;
        this.ID = id;
        this.lockID = true;
    }

    public void setName(String name) {
        this.name = name;
    }
}