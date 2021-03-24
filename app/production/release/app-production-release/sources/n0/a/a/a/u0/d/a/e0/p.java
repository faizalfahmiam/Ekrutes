package n0.a.a.a.u0.d.a.e0;

import java.util.ArrayList;
import m0.k.a.a;
import n0.a.a.a.u0.d.a.a;
import n0.a.a.a.u0.d.a.b0.e;
import n0.a.a.a.u0.d.a.b0.h;
import n0.a.a.a.u0.m.d0;
import n0.a.a.a.u0.m.y0;
import n0.t;
import n0.z.c.i;
import n0.z.c.j;

public final class p extends j implements n0.z.b.p<d0, h, t> {
    public final /* synthetic */ ArrayList g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(ArrayList arrayList) {
        super(2);
        this.g = arrayList;
    }

    public final void a(d0 d0Var, h hVar) {
        if (d0Var == null) {
            i.f("type");
            throw null;
        } else if (hVar != null) {
            h N = a.N(hVar, d0Var.r());
            ArrayList arrayList = this.g;
            e a = N.a();
            arrayList.add(new v(d0Var, a != null ? a.a(a.EnumC0131a.TYPE_USE) : null));
            for (y0 y0Var : d0Var.V0()) {
                if (y0Var.d()) {
                    ArrayList arrayList2 = this.g;
                    d0 b = y0Var.b();
                    i.b(b, "arg.type");
                    arrayList2.add(new v(b, null));
                } else {
                    d0 b2 = y0Var.b();
                    i.b(b2, "arg.type");
                    a(b2, N);
                }
            }
        } else {
            i.f("ownerContext");
            throw null;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // n0.z.b.p
    public /* bridge */ /* synthetic */ t h(d0 d0Var, h hVar) {
        a(d0Var, hVar);
        return t.a;
    }
}
