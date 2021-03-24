package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.f;
import n0.z.c.i;

public final class gallery {
    @b("deskripsi")
    private String deskripsi;
    @b("url_img")
    private String urlImg;

    public gallery() {
        this(null, null, 3, null);
    }

    public gallery(String str, String str2) {
        this.urlImg = str;
        this.deskripsi = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gallery(String str, String str2, int i, f fVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ gallery copy$default(gallery gallery, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gallery.urlImg;
        }
        if ((i & 2) != 0) {
            str2 = gallery.deskripsi;
        }
        return gallery.copy(str, str2);
    }

    public final String component1() {
        return this.urlImg;
    }

    public final String component2() {
        return this.deskripsi;
    }

    public final gallery copy(String str, String str2) {
        return new gallery(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gallery)) {
            return false;
        }
        gallery gallery = (gallery) obj;
        return i.a(this.urlImg, gallery.urlImg) && i.a(this.deskripsi, gallery.deskripsi);
    }

    public final String getDeskripsi() {
        return this.deskripsi;
    }

    public final String getUrlImg() {
        return this.urlImg;
    }

    public int hashCode() {
        String str = this.urlImg;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.deskripsi;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public final void setDeskripsi(String str) {
        this.deskripsi = str;
    }

    public final void setUrlImg(String str) {
        this.urlImg = str;
    }

    public String toString() {
        StringBuilder s = a.s("gallery(urlImg=");
        s.append(this.urlImg);
        s.append(", deskripsi=");
        return a.l(s, this.deskripsi, ")");
    }
}
