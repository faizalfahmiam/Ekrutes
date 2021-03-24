package o0.a.a.d.f;

import com.csdev.ekrutes.data.model.Ekspektasi;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import o0.a.a.e.g;
import o0.a.a.e.h.a;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class s extends j implements l<a<Ekspektasi>, t> {
    public final /* synthetic */ EditProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(EditProfileTalentViewModel editProfileTalentViewModel) {
        super(1);
        this.g = editProfileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(a<Ekspektasi> aVar) {
        g<o0.a.a.b.c.a> gVar;
        o0.a.a.b.c.a aVar2;
        a<Ekspektasi> aVar3 = aVar;
        if (aVar3 != null) {
            if (aVar3.a) {
                this.g.e.i(aVar3.c);
                gVar = this.g.m;
                aVar2 = o0.a.a.b.c.a.g;
            } else {
                this.g.q.i(aVar3.b);
                gVar = this.g.m;
                aVar2 = o0.a.a.b.c.a.h;
            }
            gVar.i(aVar2);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
