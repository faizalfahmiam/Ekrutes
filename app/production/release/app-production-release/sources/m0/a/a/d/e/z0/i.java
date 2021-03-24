package m0.a.a.d.e.z0;

import com.csdev.ekrutes.data.model.Pendidikan;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.pendidikan.ProfilePendidikanActivity;
import m0.a.a.d.e.m;
import m0.a.a.d.e.n;
import m0.a.a.e.f;
import n0.t;
import n0.z.b.p;
import n0.z.c.j;
import v0.a.j.a;

public final class i extends j implements p<Pendidikan, Integer, t> {
    public final /* synthetic */ ProfilePendidikanActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(ProfilePendidikanActivity profilePendidikanActivity) {
        super(2);
        this.g = profilePendidikanActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(Pendidikan pendidikan, Integer num) {
        Pendidikan pendidikan2 = pendidikan;
        int intValue = num.intValue();
        if (pendidikan2 != null) {
            ProfilePendidikanActivity profilePendidikanActivity = this.g;
            String idUserPendidikan = pendidikan2.getIdUserPendidikan();
            int i = ProfilePendidikanActivity.x;
            EditProfileTalentViewModel z = profilePendidikanActivity.z();
            if (idUserPendidikan != null) {
                a i2 = z.i();
                m0.a.a.b.d.a aVar = z.t;
                String str = z.s;
                if (str != null) {
                    f.e(i2, aVar.a.a.F(str, idUserPendidikan), new m(z), null, new n(z), 4);
                    d dVar = profilePendidikanActivity.v;
                    if (dVar != null) {
                        dVar.c.remove(intValue);
                        dVar.a.d(intValue, 1);
                        dVar.a.c(intValue, dVar.c.size());
                        return t.a;
                    }
                    n0.z.c.i.g("pendidikanAdapter");
                    throw null;
                }
                n0.z.c.i.f("token");
                throw null;
            }
            n0.z.c.i.f("idPendidikanUser");
            throw null;
        }
        n0.z.c.i.f("pendidikan");
        throw null;
    }
}
