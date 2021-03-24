package com.karumi.dexter.listener;

import o0.b.a.a.a;

public final class PermissionRequest {
    private final String name;

    public PermissionRequest(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String toString() {
        StringBuilder s = a.s("Permission name: ");
        s.append(this.name);
        return s.toString();
    }
}
