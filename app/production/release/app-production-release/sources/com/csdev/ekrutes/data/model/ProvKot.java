package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class ProvKot {
    @b("id")
    private Integer id;
    @b("value")
    private String value;

    public ProvKot() {
        this(null, null, 3, null);
    }

    public ProvKot(Integer num, String str) {
        this.id = num;
        this.value = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProvKot(Integer num, String str, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ProvKot copy$default(ProvKot provKot, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = provKot.id;
        }
        if ((i & 2) != 0) {
            str = provKot.value;
        }
        return provKot.copy(num, str);
    }

    public final Integer component1() {
        return this.id;
    }

    public final String component2() {
        return this.value;
    }

    public final ProvKot copy(Integer num, String str) {
        return new ProvKot(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProvKot)) {
            return false;
        }
        ProvKot provKot = (ProvKot) obj;
        return i.a(this.id, provKot.id) && i.a(this.value, provKot.value);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        Integer num = this.id;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.value;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setValue(String str) {
        this.value = str;
    }

    public String toString() {
        StringBuilder s = a.s("ProvKot(id=");
        s.append(this.id);
        s.append(", value=");
        return a.l(s, this.value, ")");
    }
}
