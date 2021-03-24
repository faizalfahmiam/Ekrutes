package p0.a.a.a.u0.b.a1;

import java.util.Iterator;
import java.util.List;
import p0.a.a.a.u0.f.b;
import p0.v.k;
import p0.z.c.i;

public interface h extends Iterable<c>, p0.z.c.y.a {
    public static final a c = a.b;

    public static final class a {
        public static final h a = new C0138a();
        public static final /* synthetic */ a b = new a();

        /* renamed from: p0.a.a.a.u0.b.a1.h$a$a  reason: collision with other inner class name */
        public static final class C0138a implements h {
            @Override // p0.a.a.a.u0.b.a1.h
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator<c> iterator() {
                return k.f;
            }

            @Override // p0.a.a.a.u0.b.a1.h
            public c k(b bVar) {
                if (bVar != null) {
                    return null;
                }
                i.f("fqName");
                throw null;
            }

            @Override // p0.a.a.a.u0.b.a1.h
            public boolean q(b bVar) {
                if (bVar != null) {
                    return o0.k.a.a.f1(this, bVar);
                }
                i.f("fqName");
                throw null;
            }

            public String toString() {
                return "EMPTY";
            }
        }

        public final h a(List<? extends c> list) {
            return list.isEmpty() ? a : new i(list);
        }
    }

    boolean isEmpty();

    c k(b bVar);

    boolean q(b bVar);
}
