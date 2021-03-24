package o0.d.a.r.k;

import android.util.Log;
import o0.d.a.r.k.d;

public final class a {
    public static final e<Object> a = new C0062a();

    /* renamed from: o0.d.a.r.k.a$a  reason: collision with other inner class name */
    public class C0062a implements e<Object> {
        @Override // o0.d.a.r.k.a.e
        public void a(Object obj) {
        }
    }

    public interface b<T> {
        T a();
    }

    public static final class c<T> implements u0.h.i.c<T> {
        public final b<T> a;
        public final e<T> b;
        public final u0.h.i.c<T> c;

        public c(u0.h.i.c<T> cVar, b<T> bVar, e<T> eVar) {
            this.c = cVar;
            this.a = bVar;
            this.b = eVar;
        }

        @Override // u0.h.i.c
        public boolean a(T t) {
            if (t instanceof d) {
                ((d.b) t.m()).a = true;
            }
            this.b.a(t);
            return this.c.a(t);
        }

        @Override // u0.h.i.c
        public T b() {
            T b2 = this.c.b();
            if (b2 == null) {
                b2 = this.a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    StringBuilder s = o0.b.a.a.a.s("Created new ");
                    s.append(b2.getClass());
                    Log.v("FactoryPools", s.toString());
                }
            }
            if (b2 instanceof d) {
                ((d.b) b2.m()).a = false;
            }
            return b2;
        }
    }

    public interface d {
        d m();
    }

    public interface e<T> {
        void a(T t);
    }

    public static <T extends d> u0.h.i.c<T> a(int i, b<T> bVar) {
        return new c(new u0.h.i.e(i), bVar, a);
    }
}
