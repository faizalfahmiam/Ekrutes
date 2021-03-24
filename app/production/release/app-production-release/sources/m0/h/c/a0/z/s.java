package m0.h.c.a0.z;

import m0.h.c.c0.c;
import m0.h.c.i;
import m0.h.c.v;
import m0.h.c.x;
import m0.h.c.y;

public class s implements y {
    public final /* synthetic */ Class f;
    public final /* synthetic */ x g;

    public class a extends x<T1> {
        public final /* synthetic */ Class a;

        public a(Class cls) {
            this.a = cls;
        }

        @Override // m0.h.c.x
        public T1 a(m0.h.c.c0.a aVar) {
            T1 t1 = (T1) s.this.g.a(aVar);
            if (t1 == null || this.a.isInstance(t1)) {
                return t1;
            }
            StringBuilder s = m0.b.a.a.a.s("Expected a ");
            s.append(this.a.getName());
            s.append(" but was ");
            s.append(t1.getClass().getName());
            throw new v(s.toString());
        }

        @Override // m0.h.c.x
        public void b(c cVar, T1 t1) {
            s.this.g.b(cVar, t1);
        }
    }

    public s(Class cls, x xVar) {
        this.f = cls;
        this.g = xVar;
    }

    @Override // m0.h.c.y
    public <T2> x<T2> b(i iVar, m0.h.c.b0.a<T2> aVar) {
        Class<? super T> cls = aVar.a;
        if (!this.f.isAssignableFrom(cls)) {
            return null;
        }
        return new a(cls);
    }

    public String toString() {
        StringBuilder s = m0.b.a.a.a.s("Factory[typeHierarchy=");
        s.append(this.f.getName());
        s.append(",adapter=");
        s.append(this.g);
        s.append("]");
        return s.toString();
    }
}
