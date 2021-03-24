package m0.a.a.d.m;

import com.csdev.ekrutes.data.model.ProfileTalent;
import com.csdev.ekrutes.industriui.profiletalent.ProfileTalentViewModel;
import m0.a.a.e.g;
import m0.a.a.e.h.a;
import n0.t;
import n0.z.b.l;
import n0.z.c.j;

public final class i extends j implements l<a<ProfileTalent>, t> {
    public final /* synthetic */ ProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(ProfileTalentViewModel profileTalentViewModel) {
        super(1);
        this.g = profileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(a<ProfileTalent> aVar) {
        g<m0.a.a.b.c.a> gVar;
        m0.a.a.b.c.a aVar2;
        a<ProfileTalent> aVar3 = aVar;
        if (aVar3 != null) {
            if (aVar3.a) {
                this.g.d.i(aVar3.c);
                gVar = this.g.e;
                aVar2 = m0.a.a.b.c.a.g;
            } else {
                this.g.f.i(aVar3.b);
                gVar = this.g.e;
                aVar2 = m0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        n0.z.c.i.f("it");
        throw null;
    }
}
