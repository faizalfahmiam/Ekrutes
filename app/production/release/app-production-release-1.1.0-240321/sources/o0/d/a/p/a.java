package o0.d.a.p;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.Map;
import java.util.Objects;
import o0.d.a.e;
import o0.d.a.l.m;
import o0.d.a.l.n;
import o0.d.a.l.o;
import o0.d.a.l.s;
import o0.d.a.l.u.k;
import o0.d.a.l.w.c.l;
import o0.d.a.l.w.g.f;
import o0.d.a.p.a;
import o0.d.a.q.c;
import o0.d.a.r.b;
import o0.d.a.r.j;

public abstract class a<T extends a<T>> implements Cloneable {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int f;
    public float g = 1.0f;
    public k h = k.c;
    public e i = e.NORMAL;
    public Drawable j;
    public int k;
    public Drawable l;
    public int m;
    public boolean n = true;
    public int o = -1;
    public int p = -1;
    public m q;
    public boolean r;
    public boolean s;
    public Drawable t;
    public int u;
    public o v;
    public Map<Class<?>, s<?>> w;
    public Class<?> x;
    public boolean y;
    public Resources.Theme z;

    public a() {
        c cVar = c.b;
        this.q = c.b;
        this.s = true;
        this.v = new o();
        this.w = new b();
        this.x = Object.class;
        this.D = true;
    }

    public static boolean k(int i2, int i3) {
        return (i2 & i3) != 0;
    }

    public T b(a<?> aVar) {
        if (this.A) {
            return (T) clone().b(aVar);
        }
        if (k(aVar.f, 2)) {
            this.g = aVar.g;
        }
        if (k(aVar.f, 262144)) {
            this.B = aVar.B;
        }
        if (k(aVar.f, 1048576)) {
            this.E = aVar.E;
        }
        if (k(aVar.f, 4)) {
            this.h = aVar.h;
        }
        if (k(aVar.f, 8)) {
            this.i = aVar.i;
        }
        if (k(aVar.f, 16)) {
            this.j = aVar.j;
            this.k = 0;
            this.f &= -33;
        }
        if (k(aVar.f, 32)) {
            this.k = aVar.k;
            this.j = null;
            this.f &= -17;
        }
        if (k(aVar.f, 64)) {
            this.l = aVar.l;
            this.m = 0;
            this.f &= -129;
        }
        if (k(aVar.f, 128)) {
            this.m = aVar.m;
            this.l = null;
            this.f &= -65;
        }
        if (k(aVar.f, 256)) {
            this.n = aVar.n;
        }
        if (k(aVar.f, 512)) {
            this.p = aVar.p;
            this.o = aVar.o;
        }
        if (k(aVar.f, 1024)) {
            this.q = aVar.q;
        }
        if (k(aVar.f, 4096)) {
            this.x = aVar.x;
        }
        if (k(aVar.f, 8192)) {
            this.t = aVar.t;
            this.u = 0;
            this.f &= -16385;
        }
        if (k(aVar.f, 16384)) {
            this.u = aVar.u;
            this.t = null;
            this.f &= -8193;
        }
        if (k(aVar.f, 32768)) {
            this.z = aVar.z;
        }
        if (k(aVar.f, 65536)) {
            this.s = aVar.s;
        }
        if (k(aVar.f, 131072)) {
            this.r = aVar.r;
        }
        if (k(aVar.f, 2048)) {
            this.w.putAll(aVar.w);
            this.D = aVar.D;
        }
        if (k(aVar.f, 524288)) {
            this.C = aVar.C;
        }
        if (!this.s) {
            this.w.clear();
            int i2 = this.f & -2049;
            this.f = i2;
            this.r = false;
            this.f = i2 & -131073;
            this.D = true;
        }
        this.f |= aVar.f;
        this.v.d(aVar.v);
        q();
        return this;
    }

    /* renamed from: c */
    public T clone() {
        try {
            T t2 = (T) ((a) super.clone());
            o oVar = new o();
            t2.v = oVar;
            oVar.d(this.v);
            b bVar = new b();
            t2.w = bVar;
            bVar.putAll(this.w);
            t2.y = false;
            t2.A = false;
            return t2;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public T d(Class<?> cls) {
        if (this.A) {
            return (T) clone().d(cls);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        this.x = cls;
        this.f |= 4096;
        q();
        return this;
    }

    public T e(k kVar) {
        if (this.A) {
            return (T) clone().e(kVar);
        }
        Objects.requireNonNull(kVar, "Argument must not be null");
        this.h = kVar;
        this.f |= 4;
        q();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.g, this.g) == 0 && this.k == aVar.k && j.b(this.j, aVar.j) && this.m == aVar.m && j.b(this.l, aVar.l) && this.u == aVar.u && j.b(this.t, aVar.t) && this.n == aVar.n && this.o == aVar.o && this.p == aVar.p && this.r == aVar.r && this.s == aVar.s && this.B == aVar.B && this.C == aVar.C && this.h.equals(aVar.h) && this.i == aVar.i && this.v.equals(aVar.v) && this.w.equals(aVar.w) && this.x.equals(aVar.x) && j.b(this.q, aVar.q) && j.b(this.z, aVar.z);
    }

    public int hashCode() {
        float f2 = this.g;
        char[] cArr = j.a;
        return j.f(this.z, j.f(this.q, j.f(this.x, j.f(this.w, j.f(this.v, j.f(this.i, j.f(this.h, (((((((((((((j.f(this.t, (j.f(this.l, (j.f(this.j, ((Float.floatToIntBits(f2) + 527) * 31) + this.k) * 31) + this.m) * 31) + this.u) * 31) + (this.n ? 1 : 0)) * 31) + this.o) * 31) + this.p) * 31) + (this.r ? 1 : 0)) * 31) + (this.s ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0))))))));
    }

    public T j(int i2) {
        if (this.A) {
            return (T) clone().j(i2);
        }
        this.k = i2;
        int i3 = this.f | 32;
        this.f = i3;
        this.j = null;
        this.f = i3 & -17;
        q();
        return this;
    }

    public final T m(l lVar, s<Bitmap> sVar) {
        if (this.A) {
            return (T) clone().m(lVar, sVar);
        }
        Objects.requireNonNull(lVar, "Argument must not be null");
        r((n<Y>) l.f, lVar);
        return v(sVar, false);
    }

    public T n(int i2, int i3) {
        if (this.A) {
            return (T) clone().n(i2, i3);
        }
        this.p = i2;
        this.o = i3;
        this.f |= 512;
        q();
        return this;
    }

    public T o(int i2) {
        if (this.A) {
            return (T) clone().o(i2);
        }
        this.m = i2;
        int i3 = this.f | 128;
        this.f = i3;
        this.l = null;
        this.f = i3 & -65;
        q();
        return this;
    }

    public T p(e eVar) {
        if (this.A) {
            return (T) clone().p(eVar);
        }
        Objects.requireNonNull(eVar, "Argument must not be null");
        this.i = eVar;
        this.f |= 8;
        q();
        return this;
    }

    public final T q() {
        if (!this.y) {
            return this;
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    public <Y> T r(n<Y> nVar, Y y2) {
        if (this.A) {
            return (T) clone().r(nVar, y2);
        }
        Objects.requireNonNull(nVar, "Argument must not be null");
        Objects.requireNonNull(y2, "Argument must not be null");
        this.v.b.put(nVar, y2);
        q();
        return this;
    }

    public T s(m mVar) {
        if (this.A) {
            return (T) clone().s(mVar);
        }
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.q = mVar;
        this.f |= 1024;
        q();
        return this;
    }

    public T t(boolean z2) {
        if (this.A) {
            return (T) clone().t(true);
        }
        this.n = !z2;
        this.f |= 256;
        q();
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: o0.d.a.l.s<android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    public T v(s<Bitmap> sVar, boolean z2) {
        if (this.A) {
            return (T) clone().v(sVar, z2);
        }
        o0.d.a.l.w.c.o oVar = new o0.d.a.l.w.c.o(sVar, z2);
        w(Bitmap.class, sVar, z2);
        w(Drawable.class, oVar, z2);
        w(BitmapDrawable.class, oVar, z2);
        w(o0.d.a.l.w.g.c.class, new f(sVar), z2);
        q();
        return this;
    }

    public <Y> T w(Class<Y> cls, s<Y> sVar, boolean z2) {
        if (this.A) {
            return (T) clone().w(cls, sVar, z2);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        Objects.requireNonNull(sVar, "Argument must not be null");
        this.w.put(cls, sVar);
        int i2 = this.f | 2048;
        this.f = i2;
        this.s = true;
        int i3 = i2 | 65536;
        this.f = i3;
        this.D = false;
        if (z2) {
            this.f = i3 | 131072;
            this.r = true;
        }
        q();
        return this;
    }

    public T x(boolean z2) {
        if (this.A) {
            return (T) clone().x(z2);
        }
        this.E = z2;
        this.f |= 1048576;
        q();
        return this;
    }
}
