package o0.d.a.l.u.c0;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

public final class i implements b {
    public final g<a, Object> a = new g<>();
    public final b b = new b();
    public final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();
    public final Map<Class<?>, a<?>> d = new HashMap();
    public final int e;
    public int f;

    public static final class a implements l {
        public final b a;
        public int b;
        public Class<?> c;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // o0.d.a.l.u.c0.l
        public void a() {
            this.a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            int i = this.b * 31;
            Class<?> cls = this.c;
            return i + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            StringBuilder s = o0.b.a.a.a.s("Key{size=");
            s.append(this.b);
            s.append("array=");
            s.append(this.c);
            s.append('}');
            return s.toString();
        }
    }

    public static final class b extends c<a> {
        /* Return type fixed from 'o0.d.a.l.u.c0.l' to match base method */
        @Override // o0.d.a.l.u.c0.c
        public a a() {
            return new a(this);
        }

        public a d(int i, Class<?> cls) {
            a aVar = (a) b();
            aVar.b = i;
            aVar.c = cls;
            return aVar;
        }
    }

    public i(int i) {
        this.e = i;
    }

    @Override // o0.d.a.l.u.c0.b
    public synchronized void a(int i) {
        if (i >= 40) {
            synchronized (this) {
                g(0);
            }
        } else if (i >= 20 || i == 15) {
            g(this.e / 2);
        }
    }

    @Override // o0.d.a.l.u.c0.b
    public synchronized void b() {
        g(0);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // o0.d.a.l.u.c0.b
    public synchronized <T> T c(int i, Class<T> cls) {
        a aVar;
        aVar = (a) this.b.b();
        aVar.b = i;
        aVar.c = cls;
        return (T) i(aVar, cls);
    }

    @Override // o0.d.a.l.u.c0.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        a<T> h = h(cls);
        int b2 = h.b(t);
        int c2 = h.c() * b2;
        int i = 1;
        if (c2 <= this.e / 2) {
            a d2 = this.b.d(b2, cls);
            this.a.b(d2, t);
            NavigableMap<Integer, Integer> j = j(cls);
            Integer num = (Integer) j.get(Integer.valueOf(d2.b));
            Integer valueOf = Integer.valueOf(d2.b);
            if (num != null) {
                i = 1 + num.intValue();
            }
            j.put(valueOf, Integer.valueOf(i));
            this.f += c2;
            g(this.e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.lang.Class<T> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003a  */
    @Override // o0.d.a.l.u.c0.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized <T> T e(int r6, java.lang.Class<T> r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.NavigableMap r0 = r5.j(r7)     // Catch:{ all -> 0x004d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x004d }
            java.lang.Object r0 = r0.ceilingKey(r1)     // Catch:{ all -> 0x004d }
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch:{ all -> 0x004d }
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x002c
            int r3 = r5.f     // Catch:{ all -> 0x004d }
            if (r3 == 0) goto L_0x0020
            int r4 = r5.e     // Catch:{ all -> 0x004d }
            int r4 = r4 / r3
            r3 = 2
            if (r4 < r3) goto L_0x001e
            goto L_0x0020
        L_0x001e:
            r3 = 0
            goto L_0x0021
        L_0x0020:
            r3 = 1
        L_0x0021:
            if (r3 != 0) goto L_0x002d
            int r3 = r0.intValue()     // Catch:{ all -> 0x004d }
            int r4 = r6 * 8
            if (r3 > r4) goto L_0x002c
            goto L_0x002d
        L_0x002c:
            r1 = 0
        L_0x002d:
            if (r1 == 0) goto L_0x003a
            o0.d.a.l.u.c0.i$b r6 = r5.b     // Catch:{ all -> 0x004d }
            int r0 = r0.intValue()     // Catch:{ all -> 0x004d }
            o0.d.a.l.u.c0.i$a r6 = r6.d(r0, r7)     // Catch:{ all -> 0x004d }
            goto L_0x0047
        L_0x003a:
            o0.d.a.l.u.c0.i$b r0 = r5.b     // Catch:{ all -> 0x004d }
            o0.d.a.l.u.c0.l r0 = r0.b()     // Catch:{ all -> 0x004d }
            o0.d.a.l.u.c0.i$a r0 = (o0.d.a.l.u.c0.i.a) r0     // Catch:{ all -> 0x004d }
            r0.b = r6     // Catch:{ all -> 0x004d }
            r0.c = r7     // Catch:{ all -> 0x004d }
            r6 = r0
        L_0x0047:
            java.lang.Object r6 = r5.i(r6, r7)     // Catch:{ all -> 0x004d }
            monitor-exit(r5)
            return r6
        L_0x004d:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.d.a.l.u.c0.i.e(int, java.lang.Class):java.lang.Object");
    }

    public final void f(int i, Class<?> cls) {
        NavigableMap<Integer, Integer> j = j(cls);
        Integer num = (Integer) j.get(Integer.valueOf(i));
        if (num != null) {
            int intValue = num.intValue();
            Integer valueOf = Integer.valueOf(i);
            if (intValue == 1) {
                j.remove(valueOf);
            } else {
                j.put(valueOf, Integer.valueOf(num.intValue() - 1));
            }
        } else {
            throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
        }
    }

    public final void g(int i) {
        while (this.f > i) {
            Object c2 = this.a.c();
            Objects.requireNonNull(c2, "Argument must not be null");
            a h = h(c2.getClass());
            this.f -= h.c() * h.b(c2);
            f(h.b(c2), c2.getClass());
            if (Log.isLoggable(h.a(), 2)) {
                String a2 = h.a();
                StringBuilder s = o0.b.a.a.a.s("evicted: ");
                s.append(h.b(c2));
                Log.v(a2, s.toString());
            }
        }
    }

    public final <T> a<T> h(Class<T> cls) {
        f fVar = (a<T>) this.d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new h();
            } else if (cls.equals(byte[].class)) {
                fVar = new f();
            } else {
                StringBuilder s = o0.b.a.a.a.s("No array pool found for: ");
                s.append(cls.getSimpleName());
                throw new IllegalArgumentException(s.toString());
            }
            this.d.put(cls, fVar);
        }
        return fVar;
    }

    public final <T> T i(a aVar, Class<T> cls) {
        a<T> h = h(cls);
        T t = (T) this.a.a(aVar);
        if (t != null) {
            this.f -= h.c() * h.b(t);
            f(h.b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(h.a(), 2)) {
            String a2 = h.a();
            StringBuilder s = o0.b.a.a.a.s("Allocated ");
            s.append(aVar.b);
            s.append(" bytes");
            Log.v(a2, s.toString());
        }
        return h.newArray(aVar.b);
    }

    public final NavigableMap<Integer, Integer> j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }
}
