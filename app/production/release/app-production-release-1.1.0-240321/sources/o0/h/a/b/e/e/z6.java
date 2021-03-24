package o0.h.a.b.e.e;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Logger;
import sun.misc.Unsafe;

public final class z6 {
    public static final Logger a = Logger.getLogger(z6.class.getName());
    public static final Unsafe b;
    public static final Class<?> c = a3.a;
    public static final boolean d;
    public static final boolean e;
    public static final c f;
    public static final boolean g;
    public static final boolean h;
    public static final long i = ((long) h(byte[].class));
    public static final boolean j = (ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN);

    public static final class a extends c {
        public a(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final byte a(Object obj, long j) {
            if (z6.j) {
                return z6.t(obj, j);
            }
            return z6.u(obj, j);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void b(Object obj, long j, byte b) {
            if (z6.j) {
                z6.l(obj, j, b);
            } else {
                z6.o(obj, j, b);
            }
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void c(Object obj, long j, double d) {
            f(obj, j, Double.doubleToLongBits(d));
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void d(Object obj, long j, float f) {
            e(obj, j, Float.floatToIntBits(f));
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: boolean */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // o0.h.a.b.e.e.z6.c
        public final void g(Object obj, long j, boolean z) {
            if (z6.j) {
                z6.l(obj, j, z ? (byte) 1 : 0);
            } else {
                z6.o(obj, j, z ? (byte) 1 : 0);
            }
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final boolean h(Object obj, long j) {
            if (z6.j) {
                return z6.t(obj, j) != 0;
            }
            if (z6.u(obj, j) != 0) {
                return true;
            }
            return false;
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final float i(Object obj, long j) {
            return Float.intBitsToFloat(k(obj, j));
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final double j(Object obj, long j) {
            return Double.longBitsToDouble(l(obj, j));
        }
    }

    public static final class b extends c {
        public b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final byte a(Object obj, long j) {
            if (z6.j) {
                return z6.t(obj, j);
            }
            return z6.u(obj, j);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void b(Object obj, long j, byte b) {
            if (z6.j) {
                z6.l(obj, j, b);
            } else {
                z6.o(obj, j, b);
            }
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void c(Object obj, long j, double d) {
            f(obj, j, Double.doubleToLongBits(d));
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void d(Object obj, long j, float f) {
            e(obj, j, Float.floatToIntBits(f));
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: boolean */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // o0.h.a.b.e.e.z6.c
        public final void g(Object obj, long j, boolean z) {
            if (z6.j) {
                z6.l(obj, j, z ? (byte) 1 : 0);
            } else {
                z6.o(obj, j, z ? (byte) 1 : 0);
            }
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final boolean h(Object obj, long j) {
            if (z6.j) {
                return z6.t(obj, j) != 0;
            }
            if (z6.u(obj, j) != 0) {
                return true;
            }
            return false;
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final float i(Object obj, long j) {
            return Float.intBitsToFloat(k(obj, j));
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final double j(Object obj, long j) {
            return Double.longBitsToDouble(l(obj, j));
        }
    }

    public static abstract class c {
        public Unsafe a;

        public c(Unsafe unsafe) {
            this.a = unsafe;
        }

        public abstract byte a(Object obj, long j);

        public abstract void b(Object obj, long j, byte b);

        public abstract void c(Object obj, long j, double d);

        public abstract void d(Object obj, long j, float f);

        public final void e(Object obj, long j, int i) {
            this.a.putInt(obj, j, i);
        }

        public final void f(Object obj, long j, long j2) {
            this.a.putLong(obj, j, j2);
        }

        public abstract void g(Object obj, long j, boolean z);

        public abstract boolean h(Object obj, long j);

        public abstract float i(Object obj, long j);

        public abstract double j(Object obj, long j);

        public final int k(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public final long l(Object obj, long j) {
            return this.a.getLong(obj, j);
        }
    }

    public static final class d extends c {
        public d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final byte a(Object obj, long j) {
            return this.a.getByte(obj, j);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void b(Object obj, long j, byte b) {
            this.a.putByte(obj, j, b);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void c(Object obj, long j, double d) {
            this.a.putDouble(obj, j, d);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void d(Object obj, long j, float f) {
            this.a.putFloat(obj, j, f);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final void g(Object obj, long j, boolean z) {
            this.a.putBoolean(obj, j, z);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final boolean h(Object obj, long j) {
            return this.a.getBoolean(obj, j);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final float i(Object obj, long j) {
            return this.a.getFloat(obj, j);
        }

        @Override // o0.h.a.b.e.e.z6.c
        public final double j(Object obj, long j) {
            return this.a.getDouble(obj, j);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0140 A[SYNTHETIC, Splitter:B:39:0x0140] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x029f  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x02a1  */
    static {
        /*
        // Method dump skipped, instructions count: 677
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.e.e.z6.<clinit>():void");
    }

    public static byte a(byte[] bArr, long j2) {
        return f.a(bArr, i + j2);
    }

    public static int b(Object obj, long j2) {
        return f.k(obj, j2);
    }

    public static <T> T c(Class<T> cls) {
        try {
            return (T) b.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static void d(Object obj, long j2, double d2) {
        f.c(obj, j2, d2);
    }

    public static void e(Object obj, long j2, long j3) {
        f.f(obj, j2, j3);
    }

    public static void f(Object obj, long j2, Object obj2) {
        f.a.putObject(obj, j2, obj2);
    }

    public static void g(byte[] bArr, long j2, byte b2) {
        f.b(bArr, i + j2, b2);
    }

    public static int h(Class<?> cls) {
        if (h) {
            return f.a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static long i(Object obj, long j2) {
        return f.l(obj, j2);
    }

    public static int j(Class<?> cls) {
        if (h) {
            return f.a.arrayIndexScale(cls);
        }
        return -1;
    }

    public static Unsafe k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new y6());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void l(Object obj, long j2, byte b2) {
        long j3 = -4 & j2;
        int b3 = b(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        c cVar = f;
        cVar.e(obj, j3, ((255 & b2) << i2) | (b3 & (~(255 << i2))));
    }

    public static boolean m(Object obj, long j2) {
        return f.h(obj, j2);
    }

    public static float n(Object obj, long j2) {
        return f.i(obj, j2);
    }

    public static void o(Object obj, long j2, byte b2) {
        long j3 = -4 & j2;
        int i2 = (((int) j2) & 3) << 3;
        c cVar = f;
        cVar.e(obj, j3, ((255 & b2) << i2) | (b(obj, j3) & (~(255 << i2))));
    }

    public static boolean p(Class<?> cls) {
        if (!a3.a()) {
            return false;
        }
        try {
            Class<?> cls2 = c;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static double q(Object obj, long j2) {
        return f.j(obj, j2);
    }

    public static Object r(Object obj, long j2) {
        return f.a.getObject(obj, j2);
    }

    public static Field s() {
        Field field;
        Field field2;
        if (a3.a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    public static byte t(Object obj, long j2) {
        return (byte) (b(obj, -4 & j2) >>> ((int) (((~j2) & 3) << 3)));
    }

    public static byte u(Object obj, long j2) {
        return (byte) (b(obj, -4 & j2) >>> ((int) ((j2 & 3) << 3)));
    }
}
