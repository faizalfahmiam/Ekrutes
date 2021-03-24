package m0.a.a.d.e;

import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class e extends j implements l<m0.a.a.e.h.e, t> {
    public final /* synthetic */ EditProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(EditProfileTalentViewModel editProfileTalentViewModel) {
        super(1);
        this.g = editProfileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(m0.a.a.e.h.e eVar) {
        g<a> gVar;
        a aVar;
        m0.a.a.e.h.e eVar2 = eVar;
        if (eVar2 != null) {
            if (eVar2.a) {
                this.g.p.i(Boolean.TRUE);
                this.g.q.i(eVar2.b);
                gVar = this.g.m;
                aVar = a.g;
            } else {
                this.g.q.i(eVar2.b);
                gVar = this.g.m;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
