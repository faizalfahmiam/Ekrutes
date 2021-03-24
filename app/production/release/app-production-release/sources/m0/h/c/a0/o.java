package m0.h.c.a0;

import java.util.Collections;
import java.util.List;
import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.x;
import m0.h.c.y;

public final class o implements y, Cloneable {
    public static final o h = new o();
    public List<m0.h.c.a> f = Collections.emptyList();
    public List<m0.h.c.a> g = Collections.emptyList();

    public class a extends x<T> {
        public x<T> a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ i d;
        public final /* synthetic */ m0.h.c.b0.a e;

        public a(boolean z, boolean z2, i iVar, m0.h.c.b0.a aVar) {
            this.b = z;
            this.c = z2;
            this.d = iVar;
            this.e = aVar;
        }

        @Override // m0.h.c.x
        public T a(m0.h.c.c0.a aVar) {
            if (this.b) {
                aVar.l0();
                return null;
            }
            x<T> xVar = this.a;
            if (xVar == null) {
                xVar = this.d.c(o.this, this.e);
                this.a = xVar;
            }
            return xVar.a(aVar);
        }

        @Override // m0.h.c.x
        public void b(c cVar, T t) {
            if (this.c) {
                cVar.N();
                return;
            }
            x<T> xVar = this.a;
            if (xVar == null) {
                xVar = this.d.c(o.this, this.e);
                this.a = xVar;
            }
            xVar.b(cVar, t);
        }
    }

    @Override // m0.h.c.y
    public <T> x<T> b(i iVar, m0.h.c.b0.a<T> aVar) {
        Class<? super T> cls = aVar.a;
        boolean d = d(cls);
        boolean z = d || c(cls, true);
        boolean z2 = d || c(cls, false);
        if (z || z2) {
            return new a(z2, z, iVar, aVar);
        }
        return null;
    }

    public final boolean c(Class<?> cls, boolean z) {
        for (m0.h.c.a aVar : z ? this.f : this.g) {
            if (aVar.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Object
    public Object clone() {
        try {
            return (o) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean d(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }
}
