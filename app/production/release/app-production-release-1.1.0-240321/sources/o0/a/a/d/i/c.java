package o0.a.a.d.i;

import com.csdev.ekrutes.industriui.kirimlamaran.KirimLamaranViewModel;
import o0.a.a.b.c.a;
import o0.a.a.e.g;
import o0.a.a.e.h.e;
import p0.t;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class c extends j implements l<e, t> {
    public final /* synthetic */ KirimLamaranViewModel g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(KirimLamaranViewModel kirimLamaranViewModel) {
        super(1);
        this.g = kirimLamaranViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public t i(e eVar) {
        g<a> gVar;
        a aVar;
        e eVar2 = eVar;
        if (eVar2 != null) {
            boolean z = eVar2.a;
            if (z) {
                this.g.d.i(Boolean.valueOf(z));
                g<String> gVar2 = this.g.g;
                String str = eVar2.b;
                if (str != null) {
                    gVar2.i(str);
                    gVar = this.g.f;
                    aVar = a.g;
                } else {
                    i.e();
                    throw null;
                }
            } else {
                this.g.d.i(Boolean.FALSE);
                this.g.g.i(eVar2.b);
                gVar = this.g.f;
                aVar = a.h;
            }
            gVar.i(aVar);
            return t.a;
        }
        i.f("it");
        throw null;
    }
}
