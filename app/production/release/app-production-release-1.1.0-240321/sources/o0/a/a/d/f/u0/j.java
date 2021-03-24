package o0.a.a.d.f.u0;

import com.csdev.ekrutes.data.model.BahasaUser;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.ProfileBahasaActivity;
import o0.a.a.b.c.a;
import o0.a.a.d.f.g;
import o0.a.a.d.f.h;
import o0.a.a.e.f;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;

public final class j extends p0.z.c.j implements p<BahasaUser, Integer, t> {
    public final /* synthetic */ ProfileBahasaActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(ProfileBahasaActivity profileBahasaActivity) {
        super(2);
        this.g = profileBahasaActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(BahasaUser bahasaUser, Integer num) {
        BahasaUser bahasaUser2 = bahasaUser;
        int intValue = num.intValue();
        if (bahasaUser2 != null) {
            ProfileBahasaActivity profileBahasaActivity = this.g;
            int i = ProfileBahasaActivity.x;
            EditProfileTalentViewModel z = profileBahasaActivity.z();
            Integer idUserBahasa = bahasaUser2.getIdUserBahasa();
            z.m.i(a.f);
            x0.a.j.a i2 = z.i();
            o0.a.a.b.d.a aVar = z.t;
            String str = z.s;
            if (idUserBahasa != null) {
                int intValue2 = idUserBahasa.intValue();
                if (str != null) {
                    f.e(i2, aVar.a.a.i(str, intValue2), new g(z), null, new h(z), 4);
                    a aVar2 = this.g.v;
                    if (aVar2 != null) {
                        aVar2.c.remove(intValue);
                        aVar2.a.d(intValue, 1);
                        aVar2.a.c(intValue, aVar2.c.size());
                        return t.a;
                    }
                    i.g("adapter");
                    throw null;
                }
                i.f("token");
                throw null;
            }
            i.e();
            throw null;
        }
        i.f("data");
        throw null;
    }
}
