package com.csdev.ekrutes.data.model;

import java.util.List;
import m0.b.a.a.a;
import m0.h.c.z.b;
import n0.z.c.i;

public final class ProfileTalent {
    @b("bahasa")
    private final List<BahasaProfile> bahasaProfile;
    @b("informasi_pribadi")
    private final InfoPribadiProfile infoPribadiProfile;
    @b("kahlian")
    private final List<KeahlianProfile> keahlianProfile;
    @b("pendidikan")
    private final List<PendidikanProfile> pendidikanProfile;
    @b("pengalaman")
    private final List<PengalamanProfile> pengalamanProfile;

    public ProfileTalent(InfoPribadiProfile infoPribadiProfile2, List<PendidikanProfile> list, List<KeahlianProfile> list2, List<BahasaProfile> list3, List<PengalamanProfile> list4) {
        if (infoPribadiProfile2 == null) {
            i.f("infoPribadiProfile");
            throw null;
        } else if (list == null) {
            i.f("pendidikanProfile");
            throw null;
        } else if (list2 == null) {
            i.f("keahlianProfile");
            throw null;
        } else if (list3 == null) {
            i.f("bahasaProfile");
            throw null;
        } else if (list4 != null) {
            this.infoPribadiProfile = infoPribadiProfile2;
            this.pendidikanProfile = list;
            this.keahlianProfile = list2;
            this.bahasaProfile = list3;
            this.pengalamanProfile = list4;
        } else {
            i.f("pengalamanProfile");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.csdev.ekrutes.data.model.ProfileTalent */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileTalent copy$default(ProfileTalent profileTalent, InfoPribadiProfile infoPribadiProfile2, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            infoPribadiProfile2 = profileTalent.infoPribadiProfile;
        }
        if ((i & 2) != 0) {
            list = profileTalent.pendidikanProfile;
        }
        if ((i & 4) != 0) {
            list2 = profileTalent.keahlianProfile;
        }
        if ((i & 8) != 0) {
            list3 = profileTalent.bahasaProfile;
        }
        if ((i & 16) != 0) {
            list4 = profileTalent.pengalamanProfile;
        }
        return profileTalent.copy(infoPribadiProfile2, list, list2, list3, list4);
    }

    public final InfoPribadiProfile component1() {
        return this.infoPribadiProfile;
    }

    public final List<PendidikanProfile> component2() {
        return this.pendidikanProfile;
    }

    public final List<KeahlianProfile> component3() {
        return this.keahlianProfile;
    }

    public final List<BahasaProfile> component4() {
        return this.bahasaProfile;
    }

    public final List<PengalamanProfile> component5() {
        return this.pengalamanProfile;
    }

    public final ProfileTalent copy(InfoPribadiProfile infoPribadiProfile2, List<PendidikanProfile> list, List<KeahlianProfile> list2, List<BahasaProfile> list3, List<PengalamanProfile> list4) {
        if (infoPribadiProfile2 == null) {
            i.f("infoPribadiProfile");
            throw null;
        } else if (list == null) {
            i.f("pendidikanProfile");
            throw null;
        } else if (list2 == null) {
            i.f("keahlianProfile");
            throw null;
        } else if (list3 == null) {
            i.f("bahasaProfile");
            throw null;
        } else if (list4 != null) {
            return new ProfileTalent(infoPribadiProfile2, list, list2, list3, list4);
        } else {
            i.f("pengalamanProfile");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileTalent)) {
            return false;
        }
        ProfileTalent profileTalent = (ProfileTalent) obj;
        return i.a(this.infoPribadiProfile, profileTalent.infoPribadiProfile) && i.a(this.pendidikanProfile, profileTalent.pendidikanProfile) && i.a(this.keahlianProfile, profileTalent.keahlianProfile) && i.a(this.bahasaProfile, profileTalent.bahasaProfile) && i.a(this.pengalamanProfile, profileTalent.pengalamanProfile);
    }

    public final List<BahasaProfile> getBahasaProfile() {
        return this.bahasaProfile;
    }

    public final InfoPribadiProfile getInfoPribadiProfile() {
        return this.infoPribadiProfile;
    }

    public final List<KeahlianProfile> getKeahlianProfile() {
        return this.keahlianProfile;
    }

    public final List<PendidikanProfile> getPendidikanProfile() {
        return this.pendidikanProfile;
    }

    public final List<PengalamanProfile> getPengalamanProfile() {
        return this.pengalamanProfile;
    }

    public int hashCode() {
        InfoPribadiProfile infoPribadiProfile2 = this.infoPribadiProfile;
        int i = 0;
        int hashCode = (infoPribadiProfile2 != null ? infoPribadiProfile2.hashCode() : 0) * 31;
        List<PendidikanProfile> list = this.pendidikanProfile;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<KeahlianProfile> list2 = this.keahlianProfile;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<BahasaProfile> list3 = this.bahasaProfile;
        int hashCode4 = (hashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<PengalamanProfile> list4 = this.pengalamanProfile;
        if (list4 != null) {
            i = list4.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        StringBuilder s = a.s("ProfileTalent(infoPribadiProfile=");
        s.append(this.infoPribadiProfile);
        s.append(", pendidikanProfile=");
        s.append(this.pendidikanProfile);
        s.append(", keahlianProfile=");
        s.append(this.keahlianProfile);
        s.append(", bahasaProfile=");
        s.append(this.bahasaProfile);
        s.append(", pengalamanProfile=");
        s.append(this.pengalamanProfile);
        s.append(")");
        return s.toString();
    }
}
