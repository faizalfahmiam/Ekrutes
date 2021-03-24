package m0.a.a.d.e;

import com.csdev.ekrutes.data.model.Pengalaman;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import m0.a.a.b.c.a;
import m0.a.a.e.g;
import m0.a.a.e.h.b;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class a0 extends j implements l<b<Pengalaman>, t> {
    public final /* synthetic */ EditProfileTalentViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a0(EditProfileTalentViewModel editProfileTalentViewModel) {
        super(1);
        this.g = editProfileTalentViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public t i(b<Pengalaman> bVar) {
        g<a> gVar;
        a aVar;
        b<Pengalaman> bVar2 = bVar;
        if (bVar2 != null) {
            if (bVar2.a) {
                this.g.d.i(bVar2.d);
                gVar = this.g.m;
                aVar = a.g;
            } else {
                this.g.q.i(bVar2.c);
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
