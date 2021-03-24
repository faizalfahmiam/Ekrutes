package com.csdev.ekrutes.data.model;

import java.util.List;
import o0.b.a.a.a;
import o0.h.c.z.b;
import p0.z.c.f;
import p0.z.c.i;

public final class Ekspektasi {
    @b("gaji")
    private Integer gaji;
    @b("lokasi_harapan")
    private List<lokasiHarapan> lokasiHarapan;

    public Ekspektasi() {
        this(null, null, 3, null);
    }

    public Ekspektasi(Integer num, List<lokasiHarapan> list) {
        this.gaji = num;
        this.lokasiHarapan = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Ekspektasi(Integer num, List list, int i, f fVar) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : list);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.csdev.ekrutes.data.model.Ekspektasi */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Ekspektasi copy$default(Ekspektasi ekspektasi, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = ekspektasi.gaji;
        }
        if ((i & 2) != 0) {
            list = ekspektasi.lokasiHarapan;
        }
        return ekspektasi.copy(num, list);
    }

    public final Integer component1() {
        return this.gaji;
    }

    public final List<lokasiHarapan> component2() {
        return this.lokasiHarapan;
    }

    public final Ekspektasi copy(Integer num, List<lokasiHarapan> list) {
        return new Ekspektasi(num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ekspektasi)) {
            return false;
        }
        Ekspektasi ekspektasi = (Ekspektasi) obj;
        return i.a(this.gaji, ekspektasi.gaji) && i.a(this.lokasiHarapan, ekspektasi.lokasiHarapan);
    }

    public final Integer getGaji() {
        return this.gaji;
    }

    public final List<lokasiHarapan> getLokasiHarapan() {
        return this.lokasiHarapan;
    }

    public int hashCode() {
        Integer num = this.gaji;
        int i = 0;
        int hashCode = (num != null ? num.hashCode() : 0) * 31;
        List<lokasiHarapan> list = this.lokasiHarapan;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public final void setGaji(Integer num) {
        this.gaji = num;
    }

    public final void setLokasiHarapan(List<lokasiHarapan> list) {
        this.lokasiHarapan = list;
    }

    public String toString() {
        StringBuilder s = a.s("Ekspektasi(gaji=");
        s.append(this.gaji);
        s.append(", lokasiHarapan=");
        s.append(this.lokasiHarapan);
        s.append(")");
        return s.toString();
    }
}
