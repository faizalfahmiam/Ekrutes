package m0.h.a.b.e.e;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import m0.h.a.b.e.e.g4;
import m0.h.a.b.e.e.g4.a;

public abstract class g4<MessageType extends g4<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends x2<MessageType, BuilderType> {
    private static Map<Object, g4<?, ?>> zzd = new ConcurrentHashMap();
    public s6 zzb = s6.f;
    private int zzc = -1;

    public static abstract class a<MessageType extends g4<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends w2<MessageType, BuilderType> {
        public final MessageType f;
        public MessageType g;
        public boolean h = false;

        public a(MessageType messagetype) {
            this.f = messagetype;
            this.g = (MessageType) ((g4) messagetype.p(4, null, null));
        }

        @Override // m0.h.a.b.e.e.q5
        public final /* synthetic */ o5 c() {
            return this.f;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: m0.h.a.b.e.e.g4$a */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Object
        public /* synthetic */ Object clone() {
            a aVar = (a) this.f.p(5, null, null);
            aVar.n((g4) q());
            return aVar;
        }

        public final BuilderType n(MessageType messagetype) {
            if (this.h) {
                p();
                this.h = false;
            }
            MessageType messagetype2 = this.g;
            c6.c.b(messagetype2).g(messagetype2, messagetype);
            return this;
        }

        /* JADX WARN: Incorrect args count in method signature: ([BIILm0/h/a/b/e/e/t3;)TBuilderType; */
        public final a o(byte[] bArr, int i, t3 t3Var) {
            if (this.h) {
                p();
                this.h = false;
            }
            try {
                c6.c.b(this.g).i(this.g, bArr, 0, i + 0, new c3(t3Var));
                return this;
            } catch (n4 e) {
                throw e;
            } catch (IndexOutOfBoundsException unused) {
                throw n4.a();
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            }
        }

        public void p() {
            MessageType messagetype = (MessageType) ((g4) this.g.p(4, null, null));
            c6.c.b(messagetype).g(messagetype, this.g);
            this.g = messagetype;
        }

        public o5 q() {
            if (!this.h) {
                MessageType messagetype = this.g;
                c6.c.b(messagetype).e(messagetype);
                this.h = true;
            }
            return this.g;
        }

        public o5 r() {
            g4 g4Var = (g4) q();
            if (g4Var.b()) {
                return g4Var;
            }
            throw new r6();
        }
    }

    public static abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType> extends g4<MessageType, BuilderType> implements q5 {
        public w3<e> zzc = w3.d;

        public final w3<e> u() {
            w3<e> w3Var = this.zzc;
            if (w3Var.b) {
                this.zzc = (w3) w3Var.clone();
            }
            return this.zzc;
        }
    }

    public static class c<T extends g4<T, ?>> extends y2<T> {
        public c(T t) {
        }
    }

    public static class d<ContainingType extends o5, Type> extends q3<ContainingType, Type> {
    }

    public static final class e implements y3<e> {
        @Override // m0.h.a.b.e.e.y3
        public final int a() {
            throw new NoSuchMethodError();
        }

        @Override // m0.h.a.b.e.e.y3
        public final f7 b() {
            throw new NoSuchMethodError();
        }

        @Override // m0.h.a.b.e.e.y3
        public final m7 c() {
            throw new NoSuchMethodError();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // m0.h.a.b.e.e.y3
        public final boolean d() {
            throw new NoSuchMethodError();
        }

        @Override // m0.h.a.b.e.e.y3
        public final boolean e() {
            throw new NoSuchMethodError();
        }

        @Override // m0.h.a.b.e.e.y3
        public final w5 o(w5 w5Var, w5 w5Var2) {
            throw new NoSuchMethodError();
        }

        @Override // m0.h.a.b.e.e.y3
        public final r5 s(r5 r5Var, o5 o5Var) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    public static final class f {
        public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7};

        public static int[] a() {
            return (int[]) a.clone();
        }
    }

    public static <T extends g4<?, ?>> T l(Class<T> cls) {
        g4<?, ?> g4Var = zzd.get(cls);
        if (g4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                g4Var = (T) zzd.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (g4Var == null) {
            g4Var = (T) ((g4) ((g4) z6.c(cls)).p(6, null, null));
            if (g4Var != null) {
                zzd.put(cls, g4Var);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) g4Var;
    }

    public static l4 n(l4 l4Var) {
        int i = ((c5) l4Var).h;
        return ((c5) l4Var).c(i == 0 ? 10 : i << 1);
    }

    public static <E> o4<E> o(o4<E> o4Var) {
        int size = o4Var.size();
        return o4Var.c(size == 0 ? 10 : size << 1);
    }

    public static Object q(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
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

    public static <T extends g4<?, ?>> void r(Class<T> cls, T t) {
        zzd.put(cls, t);
    }

    @Override // m0.h.a.b.e.e.q5
    public final boolean b() {
        byte byteValue = ((Byte) p(1, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean c2 = c6.c.b(this).c(this);
        p(2, c2 ? this : null, null);
        return c2;
    }

    @Override // m0.h.a.b.e.e.q5
    public final /* synthetic */ o5 c() {
        return (g4) p(6, null, null);
    }

    @Override // m0.h.a.b.e.e.o5
    public final void d(n3 n3Var) {
        f6 b2 = c6.c.b(this);
        p3 p3Var = n3Var.a;
        if (p3Var == null) {
            p3Var = new p3(n3Var);
        }
        b2.h(this, p3Var);
    }

    @Override // m0.h.a.b.e.e.o5
    public final int e() {
        if (this.zzc == -1) {
            this.zzc = c6.c.b(this).f(this);
        }
        return this.zzc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return c6.c.b(this).d(this, (g4) obj);
        }
        return false;
    }

    @Override // m0.h.a.b.e.e.x2
    public final int h() {
        return this.zzc;
    }

    public int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int b2 = c6.c.b(this).b(this);
        this.zza = b2;
        return b2;
    }

    @Override // m0.h.a.b.e.e.x2
    public final void i(int i) {
        this.zzc = i;
    }

    @Override // m0.h.a.b.e.e.o5
    public final /* synthetic */ r5 j() {
        a aVar = (a) p(5, null, null);
        aVar.n(this);
        return aVar;
    }

    @Override // m0.h.a.b.e.e.o5
    public final /* synthetic */ r5 m() {
        return (a) p(5, null, null);
    }

    public abstract Object p(int i, Object obj, Object obj2);

    public final <MessageType extends g4<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType s() {
        return (BuilderType) ((a) p(5, null, null));
    }

    public final BuilderType t() {
        BuilderType buildertype = (BuilderType) ((a) p(5, null, null));
        buildertype.n(this);
        return buildertype;
    }

    public String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        m0.h.a.b.b.p.d.G(this, sb, 0);
        return sb.toString();
    }
}
