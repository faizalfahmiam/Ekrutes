package p0.a.a.a.u0.l;

import com.karumi.dexter.BuildConfig;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import p0.a.a.a.u0.o.n;
import p0.t;

public class b implements j {
    public static final String d;
    public static final j e = new a("NO_LOCKS", f.a, f.f);
    public final Lock a;
    public final f b;
    public final String c;

    public static class a extends b {
        public a(String str, f fVar, Lock lock) {
            super(str, fVar, lock);
        }

        @Override // p0.a.a.a.u0.l.b
        public <T> o<T> k() {
            return new o<>(null, true);
        }
    }

    /* renamed from: p0.a.a.a.u0.l.b$b  reason: collision with other inner class name */
    public class C0197b extends j<T> {
        public final /* synthetic */ Object i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0197b(b bVar, b bVar2, p0.z.b.a aVar, Object obj) {
            super(bVar2, aVar);
            this.i = obj;
        }

        @Override // p0.a.a.a.u0.l.b.h
        public o<T> d(boolean z) {
            return new o<>(this.i, false);
        }
    }

    public class c extends k<T> {
        public final /* synthetic */ p0.z.b.l j;
        public final /* synthetic */ p0.z.b.l k;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(b bVar, b bVar2, p0.z.b.a aVar, p0.z.b.l lVar, p0.z.b.l lVar2) {
            super(bVar2, aVar);
            this.j = lVar;
            this.k = lVar2;
        }

        public static /* synthetic */ void a(int i) {
            String str = i != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i != 2 ? 2 : 3)];
            if (i != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4";
            } else {
                objArr[0] = "value";
            }
            if (i != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4";
            }
            if (i == 2) {
                objArr[2] = "doPostCompute";
            }
            String format = String.format(str, objArr);
            if (i != 2) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        @Override // p0.a.a.a.u0.l.b.h
        public o<T> d(boolean z) {
            p0.z.b.l lVar = this.j;
            if (lVar != null) {
                return new o<>(lVar.i(Boolean.valueOf(z)), false);
            }
            o<T> d = super.d(z);
            if (d != null) {
                return d;
            }
            a(0);
            throw null;
        }
    }

    public static class d<K, V> extends e<K, V> implements a<K, V> {
        public d(b bVar, ConcurrentMap concurrentMap, a aVar) {
            super(bVar, concurrentMap, null);
        }

        public static /* synthetic */ void a(int i) {
            String str = i != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i != 3 ? 3 : 2)];
            if (i == 1) {
                objArr[0] = "map";
            } else if (i == 2) {
                objArr[0] = "computation";
            } else if (i != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i != 3) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            if (i != 3) {
                throw new IllegalArgumentException(format);
            }
            throw new IllegalStateException(format);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: p0.a.a.a.u0.l.b$d<K, V> */
        /* JADX WARN: Multi-variable type inference failed */
        public V d(K k, p0.z.b.a<? extends V> aVar) {
            V v = (V) i(new g(k, aVar));
            if (v != null) {
                return v;
            }
            a(3);
            throw null;
        }
    }

    public static class e<K, V> extends l<g<K, V>, V> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(b bVar, ConcurrentMap concurrentMap, a aVar) {
            super(bVar, concurrentMap, new c());
            if (bVar == null) {
                a(0);
                throw null;
            } else if (concurrentMap != null) {
            } else {
                a(1);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i) {
            Object[] objArr = new Object[3];
            if (i == 1) {
                objArr[0] = "map";
            } else if (i != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    public interface f {
        public static final f a = new a();

        public static class a implements f {
            public RuntimeException a(Throwable th) {
                throw th;
            }
        }
    }

    public static class g<K, V> {
        public final K a;
        public final p0.z.b.a<? extends V> b;

        public g(K k, p0.z.b.a<? extends V> aVar) {
            this.a = k;
            this.b = aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && g.class == obj.getClass() && this.a.equals(((g) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static class h<T> implements h<T> {
        public final b f;
        public final p0.z.b.a<? extends T> g;
        public volatile Object h;

        public h(b bVar, p0.z.b.a<? extends T> aVar) {
            if (bVar == null) {
                a(0);
                throw null;
            } else if (aVar != null) {
                this.h = n.NOT_COMPUTED;
                this.f = bVar;
                this.g = aVar;
            } else {
                a(1);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i) {
            String str = (i == 2 || i == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 2 || i == 3) ? 2 : 3)];
            if (i == 1) {
                objArr[0] = "computable";
            } else if (i == 2 || i == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i == 2) {
                objArr[1] = "recursionDetected";
            } else if (i != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (!(i == 2 || i == 3)) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            if (i == 2 || i == 3) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        public void c(T t) {
        }

        public o<T> d(boolean z) {
            o<T> k = this.f.k();
            if (k != null) {
                return k;
            }
            a(2);
            throw null;
        }

        @Override // p0.z.b.a
        public T invoke() {
            T t;
            n nVar = n.RECURSION_WAS_DETECTED;
            n nVar2 = n.COMPUTING;
            T t2 = (T) this.h;
            if (!(t2 instanceof n)) {
                p0.a.a.a.u0.o.n.b(t2);
                return t2;
            }
            this.f.a.lock();
            try {
                T t3 = (T) this.h;
                if (!(t3 instanceof n)) {
                    p0.a.a.a.u0.o.n.b(t3);
                    return t3;
                }
                if (t3 == nVar2) {
                    this.h = nVar;
                    o<T> d = d(true);
                    if (!d.b) {
                        t = d.a;
                        this.f.a.unlock();
                        return t;
                    }
                }
                if (t3 == nVar) {
                    o<T> d2 = d(false);
                    if (!d2.b) {
                        t = d2.a;
                        this.f.a.unlock();
                        return t;
                    }
                }
                this.h = nVar2;
                try {
                    t = (T) this.g.invoke();
                    c(t);
                    this.h = t;
                    this.f.a.unlock();
                    return t;
                } catch (Throwable th) {
                    if (!p0.a.a.a.u0.m.o1.c.S(th)) {
                        if (this.h == nVar2) {
                            this.h = new n.b(th, null);
                        }
                        ((f.a) this.f.b).a(th);
                        throw null;
                    }
                    this.h = n.NOT_COMPUTED;
                    throw th;
                }
            } finally {
                this.f.a.unlock();
            }
        }
    }

    public static abstract class i<T> extends h<T> {
        public volatile i<T> i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(b bVar, p0.z.b.a<? extends T> aVar) {
            super(bVar, aVar);
            if (bVar == null) {
                a(0);
                throw null;
            } else if (aVar != null) {
                this.i = null;
            } else {
                a(1);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i2) {
            Object[] objArr = new Object[3];
            if (i2 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p0.a.a.a.u0.l.b.h
        public final void c(T t) {
            this.i = new i<>(t);
            try {
                c cVar = (c) this;
                if (t != null) {
                    cVar.k.i(t);
                } else {
                    c.a(2);
                    throw null;
                }
            } finally {
                this.i = null;
            }
        }

        @Override // p0.z.b.a, p0.a.a.a.u0.l.b.h
        public T invoke() {
            i<T> iVar = this.i;
            if (iVar != null) {
                boolean z = false;
                if (iVar.b == Thread.currentThread()) {
                    if (iVar.b == Thread.currentThread()) {
                        z = true;
                    }
                    if (z) {
                        return iVar.a;
                    }
                    throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
                }
            }
            return (T) super.invoke();
        }
    }

    public static class j<T> extends h<T> implements g<T> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public j(b bVar, p0.z.b.a<? extends T> aVar) {
            super(bVar, aVar);
            if (bVar == null) {
                a(0);
                throw null;
            } else if (aVar != null) {
            } else {
                a(1);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i) {
            String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i != 2 ? 3 : 2)];
            if (i == 1) {
                objArr[0] = "computable";
            } else if (i != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i != 2) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            if (i != 2) {
                throw new IllegalArgumentException(format);
            }
            throw new IllegalStateException(format);
        }

        @Override // p0.z.b.a, p0.a.a.a.u0.l.b.h
        public T invoke() {
            T t = (T) super.invoke();
            if (t != null) {
                return t;
            }
            a(2);
            throw null;
        }
    }

    public static abstract class k<T> extends i<T> implements g<T> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public k(b bVar, p0.z.b.a<? extends T> aVar) {
            super(bVar, aVar);
            if (bVar == null) {
                a(0);
                throw null;
            } else if (aVar != null) {
            } else {
                a(1);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i) {
            String str = i != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i != 2 ? 3 : 2)];
            if (i == 1) {
                objArr[0] = "computable";
            } else if (i != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i != 2) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            if (i != 2) {
                throw new IllegalArgumentException(format);
            }
            throw new IllegalStateException(format);
        }

        @Override // p0.a.a.a.u0.l.b.i, p0.z.b.a, p0.a.a.a.u0.l.b.h
        public T invoke() {
            T t = (T) super.invoke();
            if (t != null) {
                return t;
            }
            a(2);
            throw null;
        }
    }

    public static class l<K, V> implements e<K, V> {
        public final b f;
        public final ConcurrentMap<K, Object> g;
        public final p0.z.b.l<? super K, ? extends V> h;

        public l(b bVar, ConcurrentMap<K, Object> concurrentMap, p0.z.b.l<? super K, ? extends V> lVar) {
            if (bVar == null) {
                a(0);
                throw null;
            } else if (concurrentMap == null) {
                a(1);
                throw null;
            } else if (lVar != null) {
                this.f = bVar;
                this.g = concurrentMap;
                this.h = lVar;
            } else {
                a(2);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i) {
            String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[((i == 3 || i == 4) ? 2 : 3)];
            if (i == 1) {
                objArr[0] = "map";
            } else if (i == 2) {
                objArr[0] = "compute";
            } else if (i == 3 || i == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i == 3) {
                objArr[1] = "recursionDetected";
            } else if (i != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (!(i == 3 || i == 4)) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            if (i == 3 || i == 4) {
                throw new IllegalStateException(format);
            }
            throw new IllegalArgumentException(format);
        }

        public final AssertionError c(K k, Object obj) {
            AssertionError assertionError = new AssertionError("Race condition detected on input " + ((Object) k) + ". Old value is " + obj + " under " + this.f);
            b.l(assertionError);
            return assertionError;
        }

        @Override // p0.z.b.l
        public V i(K k) {
            AssertionError th;
            AssertionError assertionError;
            n nVar = n.COMPUTING;
            Object obj = this.g.get(k);
            if (obj != null && obj != nVar) {
                return (V) p0.a.a.a.u0.o.n.a(obj);
            }
            this.f.a.lock();
            try {
                Object obj2 = this.g.get(k);
                if (obj2 == nVar) {
                    AssertionError assertionError2 = new AssertionError("Recursion detected on input: " + ((Object) k) + " under " + this.f);
                    b.l(assertionError2);
                    throw assertionError2;
                } else if (obj2 != null) {
                    return (V) p0.a.a.a.u0.o.n.a(obj2);
                } else {
                    try {
                        this.g.put(k, nVar);
                        V v = (V) this.h.i(k);
                        Object put = this.g.put(k, v == null ? p0.a.a.a.u0.o.n.a : v);
                        if (put == nVar) {
                            this.f.a.unlock();
                            return v;
                        }
                        assertionError = c(k, put);
                        try {
                            throw assertionError;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        assertionError = null;
                        if (p0.a.a.a.u0.m.o1.c.S(th)) {
                            this.g.remove(k);
                            throw ((RuntimeException) th);
                        } else if (th != assertionError) {
                            Object put2 = this.g.put(k, new n.b(th, null));
                            if (put2 != nVar) {
                                throw c(k, put2);
                            }
                            ((f.a) this.f.b).a(th);
                            throw null;
                        } else {
                            ((f.a) this.f.b).a(th);
                            throw null;
                        }
                    }
                }
            } finally {
                this.f.a.unlock();
            }
        }
    }

    public static class m<K, V> extends l<K, V> implements d<K, V> {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public m(b bVar, ConcurrentMap<K, Object> concurrentMap, p0.z.b.l<? super K, ? extends V> lVar) {
            super(bVar, concurrentMap, lVar);
            if (concurrentMap == null) {
                a(1);
                throw null;
            } else if (lVar != null) {
            } else {
                a(2);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i) {
            String str = i != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i != 3 ? 3 : 2)];
            if (i == 1) {
                objArr[0] = "map";
            } else if (i == 2) {
                objArr[0] = "compute";
            } else if (i != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i != 3) {
                objArr[2] = "<init>";
            }
            String format = String.format(str, objArr);
            if (i != 3) {
                throw new IllegalArgumentException(format);
            }
            throw new IllegalStateException(format);
        }

        @Override // p0.a.a.a.u0.l.b.l, p0.z.b.l
        public V i(K k) {
            V v = (V) super.i(k);
            if (v != null) {
                return v;
            }
            a(3);
            throw null;
        }
    }

    public enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    public static class o<T> {
        public final T a;
        public final boolean b;

        public o(T t, boolean z) {
            this.a = t;
            this.b = z;
        }

        public String toString() {
            if (this.b) {
                return "FALL_THROUGH";
            }
            return String.valueOf(this.a);
        }
    }

    static {
        String str;
        String canonicalName = b.class.getCanonicalName();
        if (canonicalName != null) {
            int p = p0.d0.g.p(canonicalName, ".", 0, false, 6);
            if (p == -1) {
                str = BuildConfig.FLAVOR;
            } else {
                str = canonicalName.substring(0, p);
                p0.z.c.i.b(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            d = str;
            return;
        }
        p0.z.c.i.f("$this$substringBeforeLast");
        throw null;
    }

    public b(String str) {
        this(str, f.a, new ReentrantLock());
    }

    public b(String str, f fVar, Lock lock) {
        if (str == null) {
            i(2);
            throw null;
        } else if (fVar == null) {
            i(3);
            throw null;
        } else if (lock != null) {
            this.a = lock;
            this.b = fVar;
            this.c = str;
        } else {
            i(4);
            throw null;
        }
    }

    public static /* synthetic */ void i(int i2) {
        String str = (i2 == 8 || i2 == 12 || i2 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[((i2 == 8 || i2 == 12 || i2 == 28) ? 2 : 3)];
        switch (i2) {
            case 1:
            case 3:
            case 6:
                objArr[0] = "exceptionHandlingStrategy";
                break;
            case 2:
            case 5:
            default:
                objArr[0] = "debugText";
                break;
            case 4:
                objArr[0] = "lock";
                break;
            case 7:
            case 9:
            case 11:
            case 13:
                objArr[0] = "compute";
                break;
            case 8:
            case 12:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                break;
            case 10:
            case 14:
                objArr[0] = "map";
                break;
            case 15:
            case 16:
            case 18:
            case 20:
            case 22:
            case 23:
            case 24:
            case 26:
                objArr[0] = "computable";
                break;
            case 17:
            case 19:
                objArr[0] = "onRecursiveCall";
                break;
            case 21:
            case 25:
                objArr[0] = "postCompute";
                break;
            case 27:
                objArr[0] = "throwable";
                break;
        }
        if (i2 == 8) {
            objArr[1] = "createMemoizedFunction";
        } else if (i2 == 12) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i2 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i2) {
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 7:
            case 9:
            case 10:
                objArr[2] = "createMemoizedFunction";
                break;
            case 8:
            case 12:
            case 28:
                break;
            case 11:
            case 13:
            case 14:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case 15:
            case 16:
            case 17:
                objArr[2] = "createLazyValue";
                break;
            case 18:
            case 19:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 20:
            case 21:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 22:
                objArr[2] = "createNullableLazyValue";
                break;
            case 23:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 24:
            case 25:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 26:
                objArr[2] = "compute";
                break;
            case 27:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String format = String.format(str, objArr);
        if (i2 == 8 || i2 == 12 || i2 == 28) {
            throw new IllegalStateException(format);
        }
        throw new IllegalArgumentException(format);
    }

    public static <K> ConcurrentMap<K, Object> j() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    public static <T extends Throwable> T l(T t) {
        if (t != null) {
            StackTraceElement[] stackTrace = t.getStackTrace();
            int length = stackTrace.length;
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                } else if (!stackTrace[i3].getClassName().startsWith(d)) {
                    i2 = i3;
                    break;
                } else {
                    i3++;
                }
            }
            List subList = Arrays.asList(stackTrace).subList(i2, length);
            t.setStackTrace((StackTraceElement[]) subList.toArray(new StackTraceElement[subList.size()]));
            return t;
        }
        i(27);
        throw null;
    }

    @Override // p0.a.a.a.u0.l.j
    public <T> g<T> a(p0.z.b.a<? extends T> aVar) {
        return new j(this, aVar);
    }

    @Override // p0.a.a.a.u0.l.j
    public <T> T b(p0.z.b.a<? extends T> aVar) {
        this.a.lock();
        try {
            ((p0.a.a.a.u0.a.h) aVar).invoke();
            this.a.unlock();
            return null;
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    @Override // p0.a.a.a.u0.l.j
    public <T> h<T> c(p0.z.b.a<? extends T> aVar) {
        return new h(this, aVar);
    }

    @Override // p0.a.a.a.u0.l.j
    public <T> g<T> d(p0.z.b.a<? extends T> aVar, p0.z.b.l<? super Boolean, ? extends T> lVar, p0.z.b.l<? super T, t> lVar2) {
        return new c(this, this, aVar, lVar, lVar2);
    }

    @Override // p0.a.a.a.u0.l.j
    public <K, V> a<K, V> e() {
        return new d(this, j(), null);
    }

    @Override // p0.a.a.a.u0.l.j
    public <T> g<T> f(p0.z.b.a<? extends T> aVar, T t) {
        return new C0197b(this, this, aVar, t);
    }

    @Override // p0.a.a.a.u0.l.j
    public <K, V> d<K, V> g(p0.z.b.l<? super K, ? extends V> lVar) {
        return new m(this, j(), lVar);
    }

    @Override // p0.a.a.a.u0.l.j
    public <K, V> e<K, V> h(p0.z.b.l<? super K, ? extends V> lVar) {
        return new l(this, j(), lVar);
    }

    public <T> o<T> k() {
        IllegalStateException illegalStateException = new IllegalStateException("Recursive call in a lazy value under " + this);
        l(illegalStateException);
        throw illegalStateException;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(" (");
        return o0.b.a.a.a.l(sb, this.c, ")");
    }
}
