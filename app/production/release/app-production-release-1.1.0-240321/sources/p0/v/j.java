package p0.v;

import java.util.Iterator;
import p0.z.b.a;

public final class j extends p0.z.c.j implements a<Iterator<? extends T>> {
    public final /* synthetic */ Iterable g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(Iterable iterable) {
        super(0);
        this.g = iterable;
    }

    @Override // p0.z.b.a
    public Object invoke() {
        return this.g.iterator();
    }
}
