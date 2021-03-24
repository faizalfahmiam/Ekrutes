package n0.a.a.a.u0.h;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import n0.a.a.a.u0.h.a;
import n0.a.a.a.u0.h.g;
import n0.a.a.a.u0.h.i;
import n0.a.a.a.u0.h.k;
import n0.a.a.a.u0.h.p;
import n0.a.a.a.u0.h.u;

public abstract class h extends a implements Serializable {

    public static abstract class b<MessageType extends h, BuilderType extends b> extends a.AbstractC0166a<BuilderType> {
        public c f = c.f;

        /* renamed from: n */
        public BuilderType clone() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        public abstract BuilderType o(MessageType messagetype);
    }

    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements Object<MessageType> {
        public g<e> g = g.d;
        public boolean h;

        public final void p(MessageType messagetype) {
            if (!this.h) {
                this.g = this.g.clone();
                this.h = true;
            }
            g<e> gVar = this.g;
            g<e> gVar2 = messagetype.f;
            Objects.requireNonNull(gVar);
            for (int i = 0; i < gVar2.a.d(); i++) {
                gVar.j(gVar2.a.c(i));
            }
            for (Object obj : gVar2.a.e()) {
                gVar.j((Map.Entry) obj);
            }
        }
    }

    public static final class e implements g.a<e> {
        public final i.b<?> f;
        public final int g;
        public final y h;
        public final boolean i;
        public final boolean j;

        public e(i.b<?> bVar, int i2, y yVar, boolean z, boolean z2) {
            this.f = bVar;
            this.g = i2;
            this.h = yVar;
            this.i = z;
            this.j = z2;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.g - ((e) obj).g;
        }

        @Override // n0.a.a.a.u0.h.g.a
        public int g() {
            return this.g;
        }

        @Override // n0.a.a.a.u0.h.g.a
        public p.a h(p.a aVar, p pVar) {
            return ((b) aVar).o((h) pVar);
        }

        @Override // n0.a.a.a.u0.h.g.a
        public boolean i() {
            return this.i;
        }

        @Override // n0.a.a.a.u0.h.g.a
        public y k() {
            return this.h;
        }

        @Override // n0.a.a.a.u0.h.g.a
        public z q() {
            return this.h.f;
        }

        @Override // n0.a.a.a.u0.h.g.a
        public boolean r() {
            return this.j;
        }
    }

    public static class f<ContainingType extends p, Type> {
        public final ContainingType a;
        public final Type b;
        public final p c;
        public final e d;
        public final Method e;

        public f(ContainingType containingtype, Type type, p pVar, e eVar, Class cls) {
            Method method;
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            } else if (eVar.h == y.MESSAGE && pVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            } else {
                this.a = containingtype;
                this.b = type;
                this.c = pVar;
                this.d = eVar;
                if (i.a.class.isAssignableFrom(cls)) {
                    try {
                        method = cls.getMethod("valueOf", Integer.TYPE);
                    } catch (NoSuchMethodException e2) {
                        String name = cls.getName();
                        StringBuilder sb = new StringBuilder(7 + name.length() + 45);
                        sb.append("Generated message class \"");
                        sb.append(name);
                        sb.append("\" missing method \"");
                        sb.append("valueOf");
                        sb.append("\".");
                        throw new RuntimeException(sb.toString(), e2);
                    }
                } else {
                    method = null;
                }
                this.e = method;
            }
        }

        public Object a(Object obj) {
            if (this.d.h.f != z.ENUM) {
                return obj;
            }
            try {
                return this.e.invoke(null, (Integer) obj);
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
            } catch (InvocationTargetException e3) {
                Throwable cause = e3.getCause();
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                } else if (cause instanceof Error) {
                    throw ((Error) cause);
                } else {
                    throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
                }
            }
        }

        public Object b(Object obj) {
            return this.d.h.f == z.ENUM ? Integer.valueOf(((i.a) obj).g()) : obj;
        }
    }

    public h() {
    }

    public h(b bVar) {
    }

    public static <ContainingType extends p, Type> f<ContainingType, Type> a(ContainingType containingtype, p pVar, i.b<?> bVar, int i, y yVar, boolean z, Class cls) {
        return new f<>(containingtype, Collections.emptyList(), pVar, new e(null, i, yVar, true, z), cls);
    }

    public static <ContainingType extends p, Type> f<ContainingType, Type> f(ContainingType containingtype, Type type, p pVar, i.b<?> bVar, int i, y yVar, Class cls) {
        return new f<>(containingtype, type, pVar, new e(null, i, yVar, false, false), cls);
    }

    public static abstract class d<MessageType extends d<MessageType>> extends h implements Object<MessageType> {
        public final g<e> f;

        public class a {
            public final Iterator<Map.Entry<e, Object>> a;
            public Map.Entry<e, Object> b;
            public final boolean c;

            public a(boolean z, a aVar) {
                g<e> gVar = d.this.f;
                Iterator<Map.Entry<e, Object>> cVar = gVar.c ? new k.c<>(((u.d) gVar.a.entrySet()).iterator()) : ((u.d) gVar.a.entrySet()).iterator();
                this.a = cVar;
                if (cVar.hasNext()) {
                    this.b = cVar.next();
                }
                this.c = z;
            }

            public void a(int i, e eVar) {
                while (true) {
                    Map.Entry<e, Object> entry = this.b;
                    if (entry != null && entry.getKey().g < i) {
                        e key = this.b.getKey();
                        if (!this.c || key.h.f != z.MESSAGE || key.i) {
                            Object value = this.b.getValue();
                            g gVar = g.d;
                            y k = key.k();
                            int g = key.g();
                            if (key.i()) {
                                List<Object> list = (List) value;
                                if (key.r()) {
                                    eVar.A(g, 2);
                                    int i2 = 0;
                                    for (Object obj : list) {
                                        i2 += g.d(k, obj);
                                    }
                                    eVar.y(i2);
                                    for (Object obj2 : list) {
                                        g.o(eVar, k, obj2);
                                    }
                                } else {
                                    for (Object obj3 : list) {
                                        g.n(eVar, k, g, obj3);
                                    }
                                }
                            } else if (value instanceof k) {
                                g.n(eVar, k, g, ((k) value).a());
                            } else {
                                g.n(eVar, k, g, value);
                            }
                        } else {
                            int i3 = key.g;
                            eVar.A(1, 3);
                            eVar.y(16);
                            eVar.y(i3);
                            eVar.r(3, (p) this.b.getValue());
                            eVar.A(1, 4);
                        }
                        this.b = this.a.hasNext() ? this.a.next() : null;
                    } else {
                        return;
                    }
                }
            }
        }

        public d() {
            this.f = new g<>();
        }

        public boolean h() {
            g<e> gVar = this.f;
            for (int i = 0; i < gVar.a.d(); i++) {
                if (!gVar.h(gVar.a.c(i))) {
                    return false;
                }
            }
            for (Object obj : gVar.a.e()) {
                if (!gVar.h((Map.Entry) obj)) {
                    return false;
                }
            }
            return true;
        }

        public int i() {
            g<e> gVar = this.f;
            int i = 0;
            for (int i2 = 0; i2 < gVar.a.d(); i2++) {
                Map.Entry<FieldDescriptorType, Object> c = gVar.a.c(i2);
                i += g.e(c.getKey(), c.getValue());
            }
            for (Map.Entry<FieldDescriptorType, Object> entry : gVar.a.e()) {
                i += g.e(entry.getKey(), entry.getValue());
            }
            return i;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: n0.a.a.a.u0.h.h$f<MessageType extends n0.a.a.a.u0.h.h$d<MessageType>, Type> */
        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> Type l(f<MessageType, Type> fVar) {
            q(fVar);
            Type<Object> type = (Type) this.f.f(fVar.d);
            if (type == null) {
                return fVar.b;
            }
            e eVar = fVar.d;
            if (!eVar.i) {
                return (Type) fVar.a(type);
            }
            if (eVar.h.f != z.ENUM) {
                return type;
            }
            Type type2 = (Type) new ArrayList();
            for (Object obj : type) {
                type2.add(fVar.a(obj));
            }
            return type2;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: n0.a.a.a.u0.h.h$f<MessageType extends n0.a.a.a.u0.h.h$d<MessageType>, Type> */
        /* JADX WARN: Multi-variable type inference failed */
        public final <Type> boolean m(f<MessageType, Type> fVar) {
            q(fVar);
            g<e> gVar = this.f;
            e eVar = fVar.d;
            Objects.requireNonNull(gVar);
            if (!eVar.i()) {
                return gVar.a.get(eVar) != null;
            }
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }

        public void n() {
            this.f.i();
        }

        public d<MessageType>.a o() {
            return new a(false, null);
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0047  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x004d  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(n0.a.a.a.u0.h.d r8, n0.a.a.a.u0.h.e r9, n0.a.a.a.u0.h.f r10, int r11) {
            /*
            // Method dump skipped, instructions count: 333
            */
            throw new UnsupportedOperationException("Method not decompiled: n0.a.a.a.u0.h.h.d.p(n0.a.a.a.u0.h.d, n0.a.a.a.u0.h.e, n0.a.a.a.u0.h.f, int):boolean");
        }

        public final void q(f<MessageType, ?> fVar) {
            if (fVar.a != c()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public d(c<MessageType, ?> cVar) {
            cVar.g.i();
            cVar.h = false;
            this.f = cVar.g;
        }
    }
}
