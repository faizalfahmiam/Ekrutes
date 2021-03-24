package com.csdev.ekrutes.data.model;

import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class PendidikanProfile {
    @b("id_user_pendidikan")
    private final String idUserPendidikan;
    @b("ipk_diperoleh")
    private final String ipkDiperoleh;
    @b("jenjang_pendidikan")
    private final String jenjangPendidikan;
    @b("nama_institusi")
    private final String namaInstitusi;
    @b("nama_program_studi")
    private final String namaProgramStudi;
    @b("tahun_kelulusan")
    private final String tahunKelulusan;

    public PendidikanProfile(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null) {
            i.f("idUserPendidikan");
            throw null;
        } else if (str2 == null) {
            i.f("namaInstitusi");
            throw null;
        } else if (str3 == null) {
            i.f("jenjangPendidikan");
            throw null;
        } else if (str4 == null) {
            i.f("tahunKelulusan");
            throw null;
        } else if (str5 == null) {
            i.f("ipkDiperoleh");
            throw null;
        } else if (str6 != null) {
            this.idUserPendidikan = str;
            this.namaInstitusi = str2;
            this.jenjangPendidikan = str3;
            this.tahunKelulusan = str4;
            this.ipkDiperoleh = str5;
            this.namaProgramStudi = str6;
        } else {
            i.f("namaProgramStudi");
            throw null;
        }
    }

    public static /* synthetic */ PendidikanProfile copy$default(PendidikanProfile pendidikanProfile, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pendidikanProfile.idUserPendidikan;
        }
        if ((i & 2) != 0) {
            str2 = pendidikanProfile.namaInstitusi;
        }
        if ((i & 4) != 0) {
            str3 = pendidikanProfile.jenjangPendidikan;
        }
        if ((i & 8) != 0) {
            str4 = pendidikanProfile.tahunKelulusan;
        }
        if ((i & 16) != 0) {
            str5 = pendidikanProfile.ipkDiperoleh;
        }
        if ((i & 32) != 0) {
            str6 = pendidikanProfile.namaProgramStudi;
        }
        return pendidikanProfile.copy(str, str2, str3, str4, str5, str6);
    }

    public final String component1() {
        return this.idUserPendidikan;
    }

    public final String component2() {
        return this.namaInstitusi;
    }

    public final String component3() {
        return this.jenjangPendidikan;
    }

    public final String component4() {
        return this.tahunKelulusan;
    }

    public final String component5() {
        return this.ipkDiperoleh;
    }

    public final String component6() {
        return this.namaProgramStudi;
    }

    public final PendidikanProfile copy(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str == null) {
            i.f("idUserPendidikan");
            throw null;
        } else if (str2 == null) {
            i.f("namaInstitusi");
            throw null;
        } else if (str3 == null) {
            i.f("jenjangPendidikan");
            throw null;
        } else if (str4 == null) {
            i.f("tahunKelulusan");
            throw null;
        } else if (str5 == null) {
            i.f("ipkDiperoleh");
            throw null;
        } else if (str6 != null) {
            return new PendidikanProfile(str, str2, str3, str4, str5, str6);
        } else {
            i.f("namaProgramStudi");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PendidikanProfile)) {
            return false;
        }
        PendidikanProfile pendidikanProfile = (PendidikanProfile) obj;
        return i.a(this.idUserPendidikan, pendidikanProfile.idUserPendidikan) && i.a(this.namaInstitusi, pendidikanProfile.namaInstitusi) && i.a(this.jenjangPendidikan, pendidikanProfile.jenjangPendidikan) && i.a(this.tahunKelulusan, pendidikanProfile.tahunKelulusan) && i.a(this.ipkDiperoleh, pendidikanProfile.ipkDiperoleh) && i.a(this.namaProgramStudi, pendidikanProfile.namaProgramStudi);
    }

    public final String getIdUserPendidikan() {
        return this.idUserPendidikan;
    }

    public final String getIpkDiperoleh() {
        return this.ipkDiperoleh;
    }

    public final String getJenjangPendidikan() {
        return this.jenjangPendidikan;
    }

    public final String getNamaInstitusi() {
        return this.namaInstitusi;
    }

    public final String getNamaProgramStudi() {
        return this.namaProgramStudi;
    }

    public final String getTahunKelulusan() {
        return this.tahunKelulusan;
    }

    public int hashCode() {
        String str = this.idUserPendidikan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.namaInstitusi;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.jenjangPendidikan;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.tahunKelulusan;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.ipkDiperoleh;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.namaProgramStudi;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode5 + i;
    }

    public String toString() {
        StringBuilder s = a.s("PendidikanProfile(idUserPendidikan=");
        s.append(this.idUserPendidikan);
        s.append(", namaInstitusi=");
        s.append(this.namaInstitusi);
        s.append(", jenjangPendidikan=");
        s.append(this.jenjangPendidikan);
        s.append(", tahunKelulusan=");
        s.append(this.tahunKelulusan);
        s.append(", ipkDiperoleh=");
        s.append(this.ipkDiperoleh);
        s.append(", namaProgramStudi=");
        return a.l(s, this.namaProgramStudi, ")");
    }
}
