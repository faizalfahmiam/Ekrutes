package o0.a.a.d.f;

import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.e;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class g0 extends j implements l<e, t> {
    public final /* synthetic */ EditProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g0(EditProfileTalentViewModel editProfileTalentViewModel) {
        super(1);
        this.g = editProfileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(e eVar) {
        g<a> gVar;
        a aVar;
        e eVar2 = eVar;
        if (eVar2 != null) {
            if (eVar2.a) {
                this.g.q.i(eVar2.b);
                gVar = this.g.n;
                aVar = a.g;
            } else {
                this.g.q.i(eVar2.b);
                gVar = this.g.n;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
