package com.ap.entity;

import lombok.Getter;

@Getter
public class Service {
    private String name;

    public Service(String name) {
        this.name = name;
    }
}
