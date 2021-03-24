package com.csdev.ekrutes.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.i;
import n0.z.c.f;

public final class Pendidikan implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    @b("id_program_studi_ref")
    private final String idProgramStudiRef;
    @b("id_user")
    private final String idUser;
    @b("id_user_pendidikan")
    private final String idUserPendidikan;
    @b("ipk_diperoleh")
    private final String ipkDiperoleh;
    @b("jenjang_pendidikan")
    private final JenjangPendidikanProfile jenjangPendidikan;
    @b("nama_institusi")
    private final String namaInstitusi;
    @b("nama_program_studi")
    private final String namaProgramstudi;
    @b("tahun_kelulusan")
    private final String tahunKelulusan;

    @i(d1 = {}, d2 = {}, mv = {1, 4, 0})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            if (parcel != null) {
                return new Pendidikan(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), (JenjangPendidikanProfile) JenjangPendidikanProfile.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString());
            }
            n0.z.c.i.f("in");
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Pendidikan[i];
        }
    }

    public Pendidikan(String str, String str2, String str3, String str4, JenjangPendidikanProfile jenjangPendidikanProfile, String str5, String str6, String str7) {
        if (str == null) {
            n0.z.c.i.f("idUserPendidikan");
            throw null;
        } else if (str2 == null) {
            n0.z.c.i.f("idUser");
            throw null;
        } else if (str3 == null) {
            n0.z.c.i.f("idProgramStudiRef");
            throw null;
        } else if (str4 == null) {
            n0.z.c.i.f("namaInstitusi");
            throw null;
        } else if (jenjangPendidikanProfile == null) {
            n0.z.c.i.f("jenjangPendidikan");
            throw null;
        } else if (str5 != null) {
            this.idUserPendidikan = str;
            this.idUser = str2;
            this.idProgramStudiRef = str3;
            this.namaInstitusi = str4;
            this.jenjangPendidikan = jenjangPendidikanProfile;
            this.tahunKelulusan = str5;
            this.ipkDiperoleh = str6;
            this.namaProgramstudi = str7;
        } else {
            n0.z.c.i.f("tahunKelulusan");
            throw null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Pendidikan(String str, String str2, String str3, String str4, JenjangPendidikanProfile jenjangPendidikanProfile, String str5, String str6, String str7, int i, f fVar) {
        this(str, str2, str3, str4, jenjangPendidikanProfile, str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : str7);
    }

    public static /* synthetic */ Pendidikan copy$default(Pendidikan pendidikan, String str, String str2, String str3, String str4, JenjangPendidikanProfile jenjangPendidikanProfile, String str5, String str6, String str7, int i, Object obj) {
        return pendidikan.copy((i & 1) != 0 ? pendidikan.idUserPendidikan : str, (i & 2) != 0 ? pendidikan.idUser : str2, (i & 4) != 0 ? pendidikan.idProgramStudiRef : str3, (i & 8) != 0 ? pendidikan.namaInstitusi : str4, (i & 16) != 0 ? pendidikan.jenjangPendidikan : jenjangPendidikanProfile, (i & 32) != 0 ? pendidikan.tahunKelulusan : str5, (i & 64) != 0 ? pendidikan.ipkDiperoleh : str6, (i & 128) != 0 ? pendidikan.namaProgramstudi : str7);
    }

    public final String component1() {
        return this.idUserPendidikan;
    }

    public final String component2() {
        return this.idUser;
    }

    public final String component3() {
        return this.idProgramStudiRef;
    }

    public final String component4() {
        return this.namaInstitusi;
    }

    public final JenjangPendidikanProfile component5() {
        return this.jenjangPendidikan;
    }

    public final String component6() {
        return this.tahunKelulusan;
    }

    public final String component7() {
        return this.ipkDiperoleh;
    }

    public final String component8() {
        return this.namaProgramstudi;
    }

    public final Pendidikan copy(String str, String str2, String str3, String str4, JenjangPendidikanProfile jenjangPendidikanProfile, String str5, String str6, String str7) {
        if (str == null) {
            n0.z.c.i.f("idUserPendidikan");
            throw null;
        } else if (str2 == null) {
            n0.z.c.i.f("idUser");
            throw null;
        } else if (str3 == null) {
            n0.z.c.i.f("idProgramStudiRef");
            throw null;
        } else if (str4 == null) {
            n0.z.c.i.f("namaInstitusi");
            throw null;
        } else if (jenjangPendidikanProfile == null) {
            n0.z.c.i.f("jenjangPendidikan");
            throw null;
        } else if (str5 != null) {
            return new Pendidikan(str, str2, str3, str4, jenjangPendidikanProfile, str5, str6, str7);
        } else {
            n0.z.c.i.f("tahunKelulusan");
            throw null;
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pendidikan)) {
            return false;
        }
        Pendidikan pendidikan = (Pendidikan) obj;
        return n0.z.c.i.a(this.idUserPendidikan, pendidikan.idUserPendidikan) && n0.z.c.i.a(this.idUser, pendidikan.idUser) && n0.z.c.i.a(this.idProgramStudiRef, pendidikan.idProgramStudiRef) && n0.z.c.i.a(this.namaInstitusi, pendidikan.namaInstitusi) && n0.z.c.i.a(this.jenjangPendidikan, pendidikan.jenjangPendidikan) && n0.z.c.i.a(this.tahunKelulusan, pendidikan.tahunKelulusan) && n0.z.c.i.a(this.ipkDiperoleh, pendidikan.ipkDiperoleh) && n0.z.c.i.a(this.namaProgramstudi, pendidikan.namaProgramstudi);
    }

    public final String getIdProgramStudiRef() {
        return this.idProgramStudiRef;
    }

    public final String getIdUser() {
        return this.idUser;
    }

    public final String getIdUserPendidikan() {
        return this.idUserPendidikan;
    }

    public final String getIpkDiperoleh() {
        return this.ipkDiperoleh;
    }

    public final JenjangPendidikanProfile getJenjangPendidikan() {
        return this.jenjangPendidikan;
    }

    public final String getNamaInstitusi() {
        return this.namaInstitusi;
    }

    public final String getNamaProgramstudi() {
        return this.namaProgramstudi;
    }

    public final String getTahunKelulusan() {
        return this.tahunKelulusan;
    }

    public int hashCode() {
        String str = this.idUserPendidikan;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.idUser;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.idProgramStudiRef;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.namaInstitusi;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        JenjangPendidikanProfile jenjangPendidikanProfile = this.jenjangPendidikan;
        int hashCode5 = (hashCode4 + (jenjangPendidikanProfile != null ? jenjangPendidikanProfile.hashCode() : 0)) * 31;
        String str5 = this.tahunKelulusan;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.ipkDiperoleh;
        int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.namaProgramstudi;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode7 + i;
    }

    public String toString() {
        StringBuilder s = a.s("Pendidikan(idUserPendidikan=");
        s.append(this.idUserPendidikan);
        s.append(", idUser=");
        s.append(this.idUser);
        s.append(", idProgramStudiRef=");
        s.append(this.idProgramStudiRef);
        s.append(", namaInstitusi=");
        s.append(this.namaInstitusi);
        s.append(", jenjangPendidikan=");
        s.append(this.jenjangPendidikan);
        s.append(", tahunKelulusan=");
        s.append(this.tahunKelulusan);
        s.append(", ipkDiperoleh=");
        s.append(this.ipkDiperoleh);
        s.append(", namaProgramstudi=");
        return a.l(s, this.namaProgramstudi, ")");
    }

    public void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeString(this.idUserPendidikan);
            parcel.writeString(this.idUser);
            parcel.writeString(this.idProgramStudiRef);
            parcel.writeString(this.namaInstitusi);
            this.jenjangPendidikan.writeToParcel(parcel, 0);
            parcel.writeString(this.tahunKelulusan);
            parcel.writeString(this.ipkDiperoleh);
            parcel.writeString(this.namaProgramstudi);
            return;
        }
        n0.z.c.i.f("parcel");
        throw null;
    }
}
