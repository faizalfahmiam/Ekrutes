package p0.a.a.a.u0.a.p;

import p0.a.a.a.u0.b.b;
import p0.a.a.a.u0.b.e;
import p0.a.a.a.u0.b.k;
import p0.q;
import p0.z.b.l;
import p0.z.c.i;
import p0.z.c.j;

public final class r extends j implements l<b, Boolean> {
    public final /* synthetic */ k g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(k kVar) {
        super(1);
        this.g = kVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // p0.z.b.l
    public Boolean i(b bVar) {
        boolean z;
        b bVar2 = bVar;
        i.b(bVar2, "overridden");
        if (bVar2.o() == b.a.DECLARATION) {
            c cVar = this.g.a;
            k c = bVar2.c();
            if (c == null) {
                throw new q("null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            } else if (cVar.h((e) c)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
