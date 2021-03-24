package o0.a.a.b.d;

import com.csdev.ekrutes.App;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import o0.a.a.b.c.c;
import o0.a.a.e.h.e;
import p0.z.c.i;
import x0.a.d;

public final class a {
    public final c a;
    public final o0.a.a.b.b.a b;

    public a(c cVar, o0.a.a.b.b.a aVar, o0.a.a.b.a.c cVar2) {
        if (cVar == null) {
            i.f("remote");
            throw null;
        } else if (aVar == null) {
            i.f("pref");
            throw null;
        } else if (cVar2 != null) {
            this.a = cVar;
            this.b = aVar;
        } else {
            i.f("local");
            throw null;
        }
    }

    public d<e> a(String str, String str2) {
        if (str != null) {
            return this.a.a.u(str, str2);
        }
        i.f("token");
        throw null;
    }

    public d<e> b(String str, String str2) {
        if (str != null) {
            return this.a.a.c(str, str2);
        }
        i.f("token");
        throw null;
    }

    public String c() {
        Objects.requireNonNull(this.b);
        return App.a().getString("Pref.keyToken", BuildConfig.FLAVOR);
    }

    public d<e> d(String str, String str2) {
        if (str != null) {
            return this.a.a.h0(str, str2);
        }
        i.f("token");
        throw null;
    }

    public void e(String str) {
        Objects.requireNonNull(this.b);
        App.a().edit().putString("Pref.keyImg", str).apply();
    }

    public void f(String str) {
        if (str != null) {
            Objects.requireNonNull(this.b);
            App.a().edit().putString("Pref.keyName", str).apply();
            return;
        }
        i.f("name");
        throw null;
    }
}
