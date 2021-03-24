package o0.h.a.b.f.b;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.Objects;
import o0.h.a.b.b.p.c;
import o0.h.a.b.e.e.e9;
import o0.h.a.b.e.e.l9;
import o0.h.a.b.e.e.p9;
import o0.h.a.b.e.e.q9;

public final class d9 {
    public long a;
    public long b;
    public final g c;
    public final /* synthetic */ w8 d;

    public d9(w8 w8Var) {
        this.d = w8Var;
        this.c = new c9(this, w8Var.a);
        Objects.requireNonNull((c) w8Var.a.n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.a = elapsedRealtime;
        this.b = elapsedRealtime;
    }

    public final boolean a(boolean z, boolean z2, long j) {
        this.d.b();
        this.d.u();
        if (!e9.b() || !this.d.a.g.o(p.A0)) {
            Objects.requireNonNull((c) this.d.a.n);
            j = SystemClock.elapsedRealtime();
        }
        if (!l9.b() || !this.d.a.g.o(p.f23w0) || this.d.a.d()) {
            n4 n4Var = this.d.l().u;
            Objects.requireNonNull((c) this.d.a.n);
            n4Var.b(System.currentTimeMillis());
        }
        long j2 = j - this.a;
        if (z || j2 >= 1000) {
            if (this.d.a.g.o(p.U) && !z2) {
                if (!((p9) q9.g.a()).a() || !this.d.a.g.o(p.W) || !e9.b() || !this.d.a.g.o(p.A0)) {
                    j2 = b();
                } else {
                    j2 = j - this.b;
                    this.b = j;
                }
            }
            this.d.j().n.b("Recording user engagement, ms", Long.valueOf(j2));
            Bundle bundle = new Bundle();
            bundle.putLong("_et", j2);
            j7.B(this.d.r().x(!this.d.a.g.A().booleanValue()), bundle, true);
            if (this.d.a.g.o(p.U) && !this.d.a.g.o(p.V) && z2) {
                bundle.putLong("_fr", 1);
            }
            if (!this.d.a.g.o(p.V) || !z2) {
                this.d.o().B("auto", "_e", bundle);
            }
            this.a = j;
            this.c.c();
            this.c.b(3600000);
            return true;
        }
        this.d.j().n.b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
        return false;
    }

    public final long b() {
        Objects.requireNonNull((c) this.d.a.n);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        this.b = elapsedRealtime;
        return j;
    }
}
