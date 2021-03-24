package m0.h.b.h.e.n;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import n0.d0.a;
import n0.z.c.i;
import y0.a0;
import y0.c0;
import y0.d0;
import y0.e;
import y0.e0;
import y0.g0;
import y0.h0;
import y0.l0.c;
import y0.w;
import y0.y;
import y0.z;

public class b {
    public static final a0 f;
    public final a a;
    public final String b;
    public final Map<String, String> c;
    public final Map<String, String> d;
    public z.a e = null;

    static {
        a0.a c2 = new a0().c();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (timeUnit != null) {
            c2.x = c.b("timeout", 10000, timeUnit);
            f = new a0(c2);
            return;
        }
        i.f("unit");
        throw null;
    }

    public b(a aVar, String str, Map<String, String> map) {
        this.a = aVar;
        this.b = str;
        this.c = map;
        this.d = new HashMap();
    }

    public d a() {
        w wVar;
        d0.a b2 = new d0.a().b(new e(true, false, -1, -1, false, false, false, -1, -1, false, false, false, null, null));
        String str = this.b;
        String str2 = null;
        if (str != null) {
            try {
                w.a aVar = new w.a();
                aVar.e(null, str);
                wVar = aVar.b();
            } catch (IllegalArgumentException unused) {
                wVar = null;
            }
            w.a f2 = wVar.f();
            for (Map.Entry<String, String> entry : this.c.entrySet()) {
                f2.a(entry.getKey(), entry.getValue());
            }
            b2.a = f2.b();
            for (Map.Entry<String, String> entry2 : this.d.entrySet()) {
                b2.c(entry2.getKey(), entry2.getValue());
            }
            z.a aVar2 = this.e;
            b2.e(this.a.name(), aVar2 == null ? null : aVar2.b());
            g0 f3 = ((c0) f.b(b2.a())).f();
            h0 h0Var = f3.m;
            if (h0Var != null) {
                str2 = h0Var.h();
            }
            return new d(f3.j, str2, f3.l);
        }
        i.f("$this$toHttpUrlOrNull");
        throw null;
    }

    public b b(String str, String str2) {
        if (this.e == null) {
            z.a aVar = new z.a();
            aVar.c(z.h);
            this.e = aVar;
        }
        z.a aVar2 = this.e;
        Objects.requireNonNull(aVar2);
        if (str2 != null) {
            byte[] bytes = str2.getBytes(a.a);
            i.b(bytes, "(this as java.lang.String).getBytes(charset)");
            int length = bytes.length;
            c.c((long) bytes.length, (long) 0, (long) length);
            aVar2.a(z.c.b(str, null, new e0.a.b(bytes, null, length, 0)));
            this.e = aVar2;
            return this;
        }
        i.f("value");
        throw null;
    }

    public b c(String str, String str2, String str3, File file) {
        y.a aVar = y.f;
        y b2 = y.a.b(str3);
        if (file != null) {
            e0.a.C0254a aVar2 = new e0.a.C0254a(file, b2);
            if (this.e == null) {
                z.a aVar3 = new z.a();
                aVar3.c(z.h);
                this.e = aVar3;
            }
            z.a aVar4 = this.e;
            Objects.requireNonNull(aVar4);
            if (str != null) {
                aVar4.a(z.c.b(str, str2, aVar2));
                this.e = aVar4;
                return this;
            }
            i.f("name");
            throw null;
        }
        i.f("file");
        throw null;
    }
}
