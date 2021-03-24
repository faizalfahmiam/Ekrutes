package o0.a.a.d.f.y0;

import com.csdev.ekrutes.data.model.KeahlianUser;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.ProfileKeahlianActivity;
import o0.a.a.b.c.a;
import o0.a.a.d.f.k;
import o0.a.a.d.f.l;
import o0.a.a.e.f;
import p0.t;
import p0.z.b.p;
import p0.z.c.j;

public final class i extends j implements p<KeahlianUser, Integer, t> {
    public final /* synthetic */ ProfileKeahlianActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(ProfileKeahlianActivity profileKeahlianActivity) {
        super(2);
        this.g = profileKeahlianActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(KeahlianUser keahlianUser, Integer num) {
        KeahlianUser keahlianUser2 = keahlianUser;
        int intValue = num.intValue();
        if (keahlianUser2 != null) {
            ProfileKeahlianActivity profileKeahlianActivity = this.g;
            int i = ProfileKeahlianActivity.x;
            EditProfileTalentViewModel z = profileKeahlianActivity.z();
            Integer idUserKeahlian = keahlianUser2.getIdUserKeahlian();
            z.m.i(a.f);
            x0.a.j.a i2 = z.i();
            o0.a.a.b.d.a aVar = z.t;
            String str = z.s;
            if (idUserKeahlian != null) {
                int intValue2 = idUserKeahlian.intValue();
                if (str != null) {
                    f.e(i2, aVar.a.a.E(str, intValue2), new k(z), null, new l(z), 4);
                    a aVar2 = this.g.v;
                    if (aVar2 != null) {
                        aVar2.c.remove(intValue);
                        aVar2.a.d(intValue, 1);
                        aVar2.a.c(intValue, aVar2.c.size());
                        return t.a;
                    }
                    p0.z.c.i.g("adapter");
                    throw null;
                }
                p0.z.c.i.f("token");
                throw null;
            }
            p0.z.c.i.e();
            throw null;
        }
        p0.z.c.i.f("data");
        throw null;
    }
}
