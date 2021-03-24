package n0.d0;

import n0.b0.c;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class k extends j implements l<c, String> {
    public final /* synthetic */ CharSequence g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(CharSequence charSequence) {
        super(1);
        this.g = charSequence;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public String i(c cVar) {
        c cVar2 = cVar;
        if (cVar2 != null) {
            return g.D(this.g, cVar2);
        }
        i.f("it");
        throw null;
    }
}
