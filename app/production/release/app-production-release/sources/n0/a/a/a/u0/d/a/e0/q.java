package n0.a.a.a.u0.d.a.e0;

import n0.a.a.a.u0.b.b;
import n0.a.a.a.u0.b.i0;
import n0.a.a.a.u0.m.d0;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class q extends j implements l<b, d0> {
    public static final q g = new q();

    public q() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public d0 i(b bVar) {
        b bVar2 = bVar;
        if (bVar2 != null) {
            i0 S = bVar2.S();
            if (S != null) {
                i.b(S, "it.extensionReceiverParameter!!");
                d0 b = S.b();
                i.b(b, "it.extensionReceiverParameter!!.type");
                return b;
            }
            i.e();
            throw null;
        }
        i.f("it");
        throw null;
    }
}
