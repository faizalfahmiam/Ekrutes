package n0.a.a.a;

import java.lang.reflect.Field;
import n0.a.o.b;
import n0.z.b.a;
import n0.z.c.j;

public final class y extends j implements a<Object> {
    public final /* synthetic */ w g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public y(w wVar) {
        super(0);
        this.g = wVar;
    }

    @Override // n0.z.b.a
    public final Object invoke() {
        w wVar = this.g;
        Field l = wVar.l();
        w wVar2 = this.g;
        Object z = m0.k.a.a.z(wVar2.l, wVar2.f());
        try {
            if (z == b0.m) {
                if (wVar.f().S() == null) {
                    throw new RuntimeException('\'' + wVar + "' is not an extension property and thus getExtensionDelegate() " + "is not going to work, use getDelegate() instead");
                }
            }
            if (l != null) {
                return l.get(z);
            }
            return null;
        } catch (IllegalAccessException e) {
            throw new b(e);
        }
    }
}
