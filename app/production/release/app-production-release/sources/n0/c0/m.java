package n0.c0;

import n0.z.b.a;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class m extends j implements l<T, T> {
    public final /* synthetic */ a g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(a aVar) {
        super(1);
        this.g = aVar;
    }

    @Override // n0.z.b.l
    public final T i(T t) {
        if (t != null) {
            return (T) this.g.invoke();
        }
        i.f("it");
        throw null;
    }
}
