package m0.h.b.g;

import java.util.Set;

public abstract class a implements e {
    @Override // m0.h.b.g.e
    public <T> T a(Class<T> cls) {
        m0.h.b.n.a<T> c = c(cls);
        if (c == null) {
            return null;
        }
        return c.get();
    }

    @Override // m0.h.b.g.e
    public <T> Set<T> b(Class<T> cls) {
        return d(cls).get();
    }
}
