package m0.i.a;

import android.net.NetworkInfo;
import android.os.Handler;
import java.io.IOException;
import m0.i.a.t;
import m0.i.a.y;
import y0.d0;
import y0.e;
import y0.g0;
import y0.h0;

public class r extends y {
    public final j a;
    public final a0 b;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends IOException {
        public final int f;
        public final int g;

        public b(int i, int i2) {
            super(m0.b.a.a.a.c("HTTP ", i));
            this.f = i;
            this.g = i2;
        }
    }

    public r(j jVar, a0 a0Var) {
        this.a = jVar;
        this.b = a0Var;
    }

    @Override // m0.i.a.y
    public boolean c(w wVar) {
        String scheme = wVar.c.getScheme();
        return "http".equals(scheme) || "https".equals(scheme);
    }

    @Override // m0.i.a.y
    public int e() {
        return 2;
    }

    @Override // m0.i.a.y
    public y.a f(w wVar, int i) {
        e eVar;
        t.d dVar = t.d.NETWORK;
        t.d dVar2 = t.d.DISK;
        if (i != 0) {
            if ((i & 4) != 0) {
                eVar = e.n;
            } else {
                eVar = new e(!((i & 1) == 0), !((i & 2) == 0), -1, -1, false, false, false, -1, -1, false, false, false, null, null);
            }
        } else {
            eVar = null;
        }
        d0.a aVar = new d0.a();
        aVar.h(wVar.c.toString());
        if (eVar != null) {
            aVar.b(eVar);
        }
        g0 f = ((s) this.a).a.b(aVar.a()).f();
        h0 h0Var = f.m;
        if (f.g()) {
            t.d dVar3 = f.o == null ? dVar : dVar2;
            if (dVar3 == dVar2 && h0Var.a() == 0) {
                h0Var.close();
                throw new a("Received response with 0 content-length header.");
            }
            if (dVar3 == dVar && h0Var.a() > 0) {
                a0 a0Var = this.b;
                long a2 = h0Var.a();
                Handler handler = a0Var.c;
                handler.sendMessage(handler.obtainMessage(4, Long.valueOf(a2)));
            }
            return new y.a(h0Var.g(), dVar3);
        }
        h0Var.close();
        throw new b(f.j, 0);
    }

    @Override // m0.i.a.y
    public boolean g(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // m0.i.a.y
    public boolean h() {
        return true;
    }
}
