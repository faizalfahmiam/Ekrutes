package u0.h.j;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Objects;

public class u {
    public static final u b = (Build.VERSION.SDK_INT >= 29 ? new b() : new a()).a().a.a().a.b().a.c();
    public final h a;

    public static class a extends c {
        public static Field c = null;
        public static boolean d = false;
        public static Constructor<WindowInsets> e = null;
        public static boolean f = false;
        public WindowInsets b;

        public a() {
            if (!d) {
                try {
                    c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e2) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
                }
                d = true;
            }
            Field field = c;
            WindowInsets windowInsets = null;
            if (field != null) {
                try {
                    WindowInsets windowInsets2 = (WindowInsets) field.get(null);
                    if (windowInsets2 != null) {
                        windowInsets = new WindowInsets(windowInsets2);
                        this.b = windowInsets;
                    }
                } catch (ReflectiveOperationException e3) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
                }
            }
            if (!f) {
                try {
                    e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e4) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
                }
                f = true;
            }
            Constructor<WindowInsets> constructor = e;
            if (constructor != null) {
                try {
                    windowInsets = constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
                }
            }
            this.b = windowInsets;
        }

        public a(u uVar) {
            this.b = uVar.i();
        }

        @Override // u0.h.j.u.c
        public u a() {
            return u.j(this.b);
        }

        @Override // u0.h.j.u.c
        public void c(u0.h.d.b bVar) {
            WindowInsets windowInsets = this.b;
            if (windowInsets != null) {
                this.b = windowInsets.replaceSystemWindowInsets(bVar.a, bVar.b, bVar.c, bVar.d);
            }
        }
    }

    public static class b extends c {
        public final WindowInsets.Builder b;

        public b() {
            this.b = new WindowInsets.Builder();
        }

        public b(u uVar) {
            WindowInsets.Builder builder;
            if (uVar.i() == null) {
                builder = new WindowInsets.Builder();
            }
            this.b = builder;
        }

        @Override // u0.h.j.u.c
        public u a() {
            return u.j(this.b.build());
        }

        @Override // u0.h.j.u.c
        public void b(u0.h.d.b bVar) {
            this.b.setStableInsets(Insets.of(bVar.a, bVar.b, bVar.c, bVar.d));
        }

        @Override // u0.h.j.u.c
        public void c(u0.h.d.b bVar) {
            this.b.setSystemWindowInsets(Insets.of(bVar.a, bVar.b, bVar.c, bVar.d));
        }
    }

    public static class c {
        public final u a = new u((u) null);

        public u a() {
            throw null;
        }

        public void b(u0.h.d.b bVar) {
        }

        public void c(u0.h.d.b bVar) {
            throw null;
        }
    }

    public static class d extends h {
        public final WindowInsets b;
        public u0.h.d.b c = null;

        public d(u uVar, WindowInsets windowInsets) {
            super(uVar);
            this.b = windowInsets;
        }

        @Override // u0.h.j.u.h
        public final u0.h.d.b f() {
            if (this.c == null) {
                this.c = u0.h.d.b.a(this.b.getSystemWindowInsetLeft(), this.b.getSystemWindowInsetTop(), this.b.getSystemWindowInsetRight(), this.b.getSystemWindowInsetBottom());
            }
            return this.c;
        }

        @Override // u0.h.j.u.h
        public u g(int i, int i2, int i3, int i4) {
            u j = u.j(this.b);
            c bVar = Build.VERSION.SDK_INT >= 29 ? new b(j) : new a(j);
            bVar.c(u.f(f(), i, i2, i3, i4));
            bVar.b(u.f(e(), i, i2, i3, i4));
            return bVar.a();
        }

        @Override // u0.h.j.u.h
        public boolean i() {
            return this.b.isRound();
        }
    }

    public static class e extends d {
        public u0.h.d.b d = null;

        public e(u uVar, WindowInsets windowInsets) {
            super(uVar, windowInsets);
        }

        @Override // u0.h.j.u.h
        public u b() {
            return u.j(this.b.consumeStableInsets());
        }

        @Override // u0.h.j.u.h
        public u c() {
            return u.j(this.b.consumeSystemWindowInsets());
        }

        @Override // u0.h.j.u.h
        public final u0.h.d.b e() {
            if (this.d == null) {
                this.d = u0.h.d.b.a(this.b.getStableInsetLeft(), this.b.getStableInsetTop(), this.b.getStableInsetRight(), this.b.getStableInsetBottom());
            }
            return this.d;
        }

        @Override // u0.h.j.u.h
        public boolean h() {
            return this.b.isConsumed();
        }
    }

    public static class f extends e {
        public f(u uVar, WindowInsets windowInsets) {
            super(uVar, windowInsets);
        }

        @Override // u0.h.j.u.h
        public u a() {
            return u.j(this.b.consumeDisplayCutout());
        }

        @Override // u0.h.j.u.h
        public c d() {
            DisplayCutout displayCutout = this.b.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new c(displayCutout);
        }

        @Override // u0.h.j.u.h
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            return Objects.equals(this.b, ((f) obj).b);
        }

        @Override // u0.h.j.u.h
        public int hashCode() {
            return this.b.hashCode();
        }
    }

    public static class g extends f {
        public g(u uVar, WindowInsets windowInsets) {
            super(uVar, windowInsets);
        }

        @Override // u0.h.j.u.h, u0.h.j.u.d
        public u g(int i, int i2, int i3, int i4) {
            return u.j(this.b.inset(i, i2, i3, i4));
        }
    }

    public static class h {
        public final u a;

        public h(u uVar) {
            this.a = uVar;
        }

        public u a() {
            return this.a;
        }

        public u b() {
            return this.a;
        }

        public u c() {
            return this.a;
        }

        public c d() {
            return null;
        }

        public u0.h.d.b e() {
            return u0.h.d.b.e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (i() != hVar.i() || h() != hVar.h() || !Objects.equals(f(), hVar.f()) || !Objects.equals(e(), hVar.e()) || !Objects.equals(d(), hVar.d())) {
                return false;
            }
            return true;
        }

        public u0.h.d.b f() {
            return u0.h.d.b.e;
        }

        public u g(int i, int i2, int i3, int i4) {
            return u.b;
        }

        public boolean h() {
            return false;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(i()), Boolean.valueOf(h()), f(), e(), d());
        }

        public boolean i() {
            return false;
        }
    }

    public u(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        this.a = i >= 29 ? new g(this, windowInsets) : i >= 28 ? new f(this, windowInsets) : new e(this, windowInsets);
    }

    public u(u uVar) {
        this.a = new h(this);
    }

    public static u0.h.d.b f(u0.h.d.b bVar, int i, int i2, int i3, int i4) {
        int max = Math.max(0, bVar.a - i);
        int max2 = Math.max(0, bVar.b - i2);
        int max3 = Math.max(0, bVar.c - i3);
        int max4 = Math.max(0, bVar.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? bVar : u0.h.d.b.a(max, max2, max3, max4);
    }

    public static u j(WindowInsets windowInsets) {
        Objects.requireNonNull(windowInsets);
        return new u(windowInsets);
    }

    public int a() {
        return e().d;
    }

    public int b() {
        return e().a;
    }

    public int c() {
        return e().c;
    }

    public int d() {
        return e().b;
    }

    public u0.h.d.b e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        return Objects.equals(this.a, ((u) obj).a);
    }

    public boolean g() {
        return this.a.h();
    }

    @Deprecated
    public u h(int i, int i2, int i3, int i4) {
        c bVar = Build.VERSION.SDK_INT >= 29 ? new b(this) : new a(this);
        bVar.c(u0.h.d.b.a(i, i2, i3, i4));
        return bVar.a();
    }

    public int hashCode() {
        h hVar = this.a;
        if (hVar == null) {
            return 0;
        }
        return hVar.hashCode();
    }

    public WindowInsets i() {
        h hVar = this.a;
        if (hVar instanceof d) {
            return ((d) hVar).b;
        }
        return null;
    }
}
