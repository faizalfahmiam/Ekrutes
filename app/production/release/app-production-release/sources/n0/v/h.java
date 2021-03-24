package n0.v;

import java.util.Iterator;
import n0.z.b.a;
import n0.z.c.j;

public final class h extends j implements a<Iterator<? extends T>> {
    public final /* synthetic */ Object[] g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(Object[] objArr) {
        super(0);
        this.g = objArr;
    }

    @Override // n0.z.b.a
    public Object invoke() {
        return m0.k.a.a.U1(this.g);
    }
}
