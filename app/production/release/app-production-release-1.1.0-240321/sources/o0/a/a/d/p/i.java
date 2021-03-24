package o0.a.a.d.p;

import com.csdev.ekrutes.data.model.ProfileTalent;
import com.csdev.ekrutes.industriui.profiletalent.ProfileTalentViewModel;
import o0.a.a.e.g;
import o0.a.a.e.h.a;
import p0.t;
import p0.z.b.l;
import p0.z.c.j;

public final class i extends j implements l<a<ProfileTalent>, t> {
    public final /* synthetic */ ProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(ProfileTalentViewModel profileTalentViewModel) {
        super(1);
        this.g = profileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(a<ProfileTalent> aVar) {
        g<o0.a.a.b.c.a> gVar;
        o0.a.a.b.c.a aVar2;
        a<ProfileTalent> aVar3 = aVar;
        if (aVar3 != null) {
            if (aVar3.a) {
                this.g.d.i(aVar3.c);
                gVar = this.g.e;
                aVar2 = o0.a.a.b.c.a.g;
            } else {
                this.g.f.i(aVar3.b);
                gVar = this.g.e;
                aVar2 = o0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        p0.z.c.i.f("it");
        throw null;
    }
}
