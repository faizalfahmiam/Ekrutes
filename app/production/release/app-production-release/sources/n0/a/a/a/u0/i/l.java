package n0.a.a.a.u0.i;

import n0.a.j;
import n0.a0.a;

public final class l extends a<T> {
    public final /* synthetic */ Object b;
    public final /* synthetic */ k c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(Object obj, Object obj2, k kVar) {
        super(obj2);
        this.b = obj;
        this.c = kVar;
    }

    @Override // n0.a0.a
    public boolean c(j<?> jVar, T t, T t2) {
        if (!this.c.a) {
            return true;
        }
        throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
    }
}
