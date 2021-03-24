package com.csdev.ekrutes.data.model;

import o0.b.a.a.a;
import p0.z.c.f;
import p0.z.c.i;

public final class ListData {
    private final String id;
    private boolean ischecked;
    private final String text;

    public ListData(String str, String str2, boolean z) {
        if (str != null) {
            this.id = str;
            this.text = str2;
            this.ischecked = z;
            return;
        }
        i.f("id");
        throw null;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ListData(String str, String str2, boolean z, int i, f fVar) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? false : z);
    }

    public static /* synthetic */ ListData copy$default(ListData listData, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = listData.id;
        }
        if ((i & 2) != 0) {
            str2 = listData.text;
        }
        if ((i & 4) != 0) {
            z = listData.ischecked;
        }
        return listData.copy(str, str2, z);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.text;
    }

    public final boolean component3() {
        return this.ischecked;
    }

    public final ListData copy(String str, String str2, boolean z) {
        if (str != null) {
            return new ListData(str, str2, z);
        }
        i.f("id");
        throw null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListData)) {
            return false;
        }
        ListData listData = (ListData) obj;
        return i.a(this.id, listData.id) && i.a(this.text, listData.text) && this.ischecked == listData.ischecked;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getIschecked() {
        return this.ischecked;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.id;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.text;
        if (str2 != null) {
            i = str2.hashCode();
        }
        int i2 = (hashCode + i) * 31;
        boolean z = this.ischecked;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        return i2 + i3;
    }

    public final void setIschecked(boolean z) {
        this.ischecked = z;
    }

    public String toString() {
        StringBuilder s = a.s("ListData(id=");
        s.append(this.id);
        s.append(", text=");
        s.append(this.text);
        s.append(", ischecked=");
        s.append(this.ischecked);
        s.append(")");
        return s.toString();
    }
}
