package o0.h.c.a0.z;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o0.h.c.a0.g;
import o0.h.c.a0.o;
import o0.h.c.a0.t;
import o0.h.c.c0.c;
import o0.h.c.d;
import o0.h.c.v;
import o0.h.c.x;
import o0.h.c.y;

public final class j implements y {
    public final g f;
    public final d g;
    public final o h;
    public final d i;
    public final o0.h.c.a0.a0.b j = o0.h.c.a0.a0.b.a;

    public static final class a<T> extends x<T> {
        public final t<T> a;
        public final Map<String, b> b;

        public a(t<T> tVar, Map<String, b> map) {
            this.a = tVar;
            this.b = map;
        }

        @Override // o0.h.c.x
        public T a(o0.h.c.c0.a aVar) {
            if (aVar.g0() == o0.h.c.c0.b.NULL) {
                aVar.c0();
                return null;
            }
            T a2 = this.a.a();
            try {
                aVar.f();
                while (aVar.N()) {
                    b bVar = this.b.get(aVar.a0());
                    if (bVar != null) {
                        if (bVar.c) {
                            bVar.a(aVar, a2);
                        }
                    }
                    aVar.l0();
                }
                aVar.l();
                return a2;
            } catch (IllegalStateException e) {
                throw new v(e);
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // o0.h.c.x
        public void b(c cVar, T t) {
            if (t == null) {
                cVar.N();
                return;
            }
            cVar.g();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.c(t)) {
                        cVar.u(bVar.a);
                        bVar.b(cVar, t);
                    }
                }
                cVar.l();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public static abstract class b {
        public final String a;
        public final boolean b;
        public final boolean c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.b = z;
            this.c = z2;
        }

        public abstract void a(o0.h.c.c0.a aVar, Object obj);

        public abstract void b(c cVar, Object obj);

        public abstract boolean c(Object obj);
    }

    public j(g gVar, d dVar, o oVar, d dVar2) {
        this.f = gVar;
        this.g = dVar;
        this.h = oVar;
        this.i = dVar2;
    }

    public boolean a(Field field, boolean z) {
        boolean z2;
        o oVar = this.h;
        Class<?> type = field.getType();
        if (!(oVar.d(type) || oVar.c(type, z))) {
            if ((field.getModifiers() & 136) == 0 && !field.isSynthetic() && !oVar.d(field.getType())) {
                List<o0.h.c.a> list = z ? oVar.f : oVar.g;
                if (!list.isEmpty()) {
                    o0.h.c.b bVar = new o0.h.c.b(field);
                    Iterator<o0.h.c.a> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().b(bVar)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x019e A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0184 A[SYNTHETIC] */
    @Override // o0.h.c.y
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T> o0.h.c.x<T> b(o0.h.c.i r35, o0.h.c.b0.a<T> r36) {
        /*
        // Method dump skipped, instructions count: 489
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.c.a0.z.j.b(o0.h.c.i, o0.h.c.b0.a):o0.h.c.x");
    }
}
