package n0.c0;

import n0.z.b.a;
import n0.z.c.j;

public final class n extends j implements a<T> {
    public final /* synthetic */ Object g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public n(Object obj) {
        super(0);
        this.g = obj;
    }

    @Override // n0.z.b.a
    public final T invoke() {
        return (T) this.g;
    }
}
