package m0.a.a.d.e.a1;

import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.pengalaman.ProfilePengalamanActivity;
import m0.a.a.d.e.o;
import m0.a.a.e.f;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;
import n0.z.c.j;
import v0.a.j.a;

public final class k extends j implements p<Pengalaman, Integer, t> {
    public final /* synthetic */ ProfilePengalamanActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(ProfilePengalamanActivity profilePengalamanActivity) {
        super(2);
        this.g = profilePengalamanActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public t h(Pengalaman pengalaman, Integer num) {
        Pengalaman pengalaman2 = pengalaman;
        int intValue = num.intValue();
        if (pengalaman2 != null) {
            ProfilePengalamanActivity profilePengalamanActivity = this.g;
            int i = ProfilePengalamanActivity.x;
            EditProfileTalentViewModel z = profilePengalamanActivity.z();
            String valueOf = String.valueOf(pengalaman2.getIdUserPengalaman());
            a i2 = z.i();
            m0.a.a.b.d.a aVar = z.t;
            String str = z.s;
            if (str != null) {
                f.e(i2, aVar.a.a.t(str, valueOf), new o(z), null, new m0.a.a.d.e.p(z), 4);
                f fVar = this.g.v;
                if (fVar != null) {
                    fVar.c.remove(intValue);
                    fVar.a.d(intValue, 1);
                    fVar.a.c(intValue, fVar.c.size());
                    return t.a;
                }
                i.g("adapter");
                throw null;
            }
            i.f("token");
            throw null;
        }
        i.f("data");
        throw null;
    }
}
