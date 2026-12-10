package com.rpgmetanoia.src.models;

import java.io.Serializable;

public class Identity implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private boolean lockId = false;

    public int getNumeralId() {
        return id;
    }

    public String getIdName() {
        return name;
    }

    public void setId(int id) {
        if (lockId) return;
        this.id = id;
        this.lockId = true;
    }

    public void setName(String name) {
        this.name = name;
    }
}