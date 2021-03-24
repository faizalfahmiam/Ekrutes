package m0.h.b.o;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import m0.b.a.a.a;
import m0.h.a.b.h.i;
import m0.h.b.o.o.c;
import m0.h.b.o.o.d;

public class j implements m {
    public final n a;
    public final i<k> b;

    public j(n nVar, i<k> iVar) {
        this.a = nVar;
        this.b = iVar;
    }

    @Override // m0.h.b.o.m
    public boolean a(d dVar, Exception exc) {
        if (!dVar.h() && !dVar.i()) {
            if (!(dVar.f() == c.a.UNREGISTERED)) {
                return false;
            }
        }
        this.b.a(exc);
        return true;
    }

    @Override // m0.h.b.o.m
    public boolean b(d dVar) {
        if (!(dVar.f() == c.a.REGISTERED) || this.a.b(dVar)) {
            return false;
        }
        i<k> iVar = this.b;
        String a2 = dVar.a();
        Objects.requireNonNull(a2, "Null token");
        Long valueOf = Long.valueOf(dVar.b());
        Long valueOf2 = Long.valueOf(dVar.g());
        String str = valueOf == null ? " tokenExpirationTimestamp" : BuildConfig.FLAVOR;
        if (valueOf2 == null) {
            str = a.h(str, " tokenCreationTimestamp");
        }
        if (str.isEmpty()) {
            iVar.a.p(new a(a2, valueOf.longValue(), valueOf2.longValue(), null));
            return true;
        }
        throw new IllegalStateException(a.h("Missing required properties:", str));
    }
}
