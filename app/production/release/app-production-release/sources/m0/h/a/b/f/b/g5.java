package m0.h.a.b.f.b;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m0.g.a.a.c;
import m0.h.a.b.b.i;
import m0.h.a.b.b.j;
import m0.h.a.b.b.p.d;
import m0.h.a.b.e.e.ca;

public final class g5 extends r3 {
    public final k9 a;
    public Boolean b;
    public String c = null;

    public g5(k9 k9Var) {
        Objects.requireNonNull(k9Var, "null reference");
        this.a = k9Var;
    }

    @Override // m0.h.a.b.f.b.o3
    public final void A(long j, String str, String str2, String str3) {
        H(new t5(this, str2, str3, str, j));
    }

    @Override // m0.h.a.b.f.b.o3
    public final void B(w9 w9Var) {
        I(w9Var.f, false);
        H(new o5(this, w9Var));
    }

    @Override // m0.h.a.b.f.b.o3
    public final List<fa> C(String str, String str2, String str3) {
        I(str, true);
        try {
            return (List) ((FutureTask) this.a.h().t(new l5(this, str, str2, str3))).get();
        } catch (InterruptedException | ExecutionException e) {
            this.a.j().f.b("Failed to get conditional user properties as", e);
            return Collections.emptyList();
        }
    }

    @Override // m0.h.a.b.f.b.o3
    public final List<fa> D(String str, String str2, w9 w9Var) {
        J(w9Var);
        try {
            return (List) ((FutureTask) this.a.h().t(new m5(this, w9Var, str, str2))).get();
        } catch (InterruptedException | ExecutionException e) {
            this.a.j().f.b("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // m0.h.a.b.f.b.o3
    public final void E(r9 r9Var, w9 w9Var) {
        Objects.requireNonNull(r9Var, "null reference");
        J(w9Var);
        H(new s5(this, r9Var, w9Var));
    }

    public final void G(fa faVar) {
        Objects.requireNonNull(faVar, "null reference");
        Objects.requireNonNull(faVar.h, "null reference");
        I(faVar.f, true);
        H(new h5(this, new fa(faVar)));
    }

    public final void H(Runnable runnable) {
        if (this.a.h().x()) {
            runnable.run();
        } else {
            this.a.h().v(runnable);
        }
    }

    public final void I(String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                try {
                    if (this.b == null) {
                        if (!"com.google.android.gms".equals(this.c) && !d.f(this.a.i.a, Binder.getCallingUid())) {
                            if (!j.a(this.a.i.a).b(Binder.getCallingUid())) {
                                z2 = false;
                                this.b = Boolean.valueOf(z2);
                            }
                        }
                        z2 = true;
                        this.b = Boolean.valueOf(z2);
                    }
                    if (this.b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.a.j().f.b("Measurement Service called with invalid calling package. appId", w3.s(str));
                    throw e;
                }
            }
            if (this.c == null) {
                Context context = this.a.i.a;
                int callingUid = Binder.getCallingUid();
                boolean z3 = i.a;
                if (d.j(context, callingUid, str)) {
                    this.c = str;
                }
            }
            if (!str.equals(this.c)) {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
            return;
        }
        this.a.j().f.a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    public final void J(w9 w9Var) {
        Objects.requireNonNull(w9Var, "null reference");
        I(w9Var.f, false);
        this.a.i.t().Z(w9Var.g, w9Var.w, w9Var.A);
    }

    @Override // m0.h.a.b.f.b.o3
    public final List<r9> g(String str, String str2, boolean z, w9 w9Var) {
        J(w9Var);
        try {
            List<t9> list = (List) ((FutureTask) this.a.h().t(new k5(this, w9Var, str, str2))).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (t9 t9Var : list) {
                if (z || !s9.s0(t9Var.c)) {
                    arrayList.add(new r9(t9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.a.j().f.c("Failed to query user properties. appId", w3.s(w9Var.f), e);
            return Collections.emptyList();
        }
    }

    @Override // m0.h.a.b.f.b.o3
    public final void h(fa faVar, w9 w9Var) {
        Objects.requireNonNull(faVar, "null reference");
        Objects.requireNonNull(faVar.h, "null reference");
        J(w9Var);
        fa faVar2 = new fa(faVar);
        faVar2.f = w9Var.f;
        H(new w5(this, faVar2, w9Var));
    }

    @Override // m0.h.a.b.f.b.o3
    public final void i(w9 w9Var) {
        J(w9Var);
        H(new u5(this, w9Var));
    }

    @Override // m0.h.a.b.f.b.o3
    public final void l(n nVar, w9 w9Var) {
        Objects.requireNonNull(nVar, "null reference");
        J(w9Var);
        H(new n5(this, nVar, w9Var));
    }

    @Override // m0.h.a.b.f.b.o3
    public final void p(w9 w9Var) {
        J(w9Var);
        H(new i5(this, w9Var));
    }

    @Override // m0.h.a.b.f.b.o3
    public final List<r9> q(String str, String str2, String str3, boolean z) {
        I(str, true);
        try {
            List<t9> list = (List) ((FutureTask) this.a.h().t(new j5(this, str, str2, str3))).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (t9 t9Var : list) {
                if (z || !s9.s0(t9Var.c)) {
                    arrayList.add(new r9(t9Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.a.j().f.c("Failed to get user properties as. appId", w3.s(str), e);
            return Collections.emptyList();
        }
    }

    @Override // m0.h.a.b.f.b.o3
    public final String u(w9 w9Var) {
        J(w9Var);
        k9 k9Var = this.a;
        try {
            return (String) ((FutureTask) k9Var.i.h().t(new n9(k9Var, w9Var))).get(30000, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            k9Var.i.j().f.c("Failed to get app instance id. appId", w3.s(w9Var.f), e);
            return null;
        }
    }

    @Override // m0.h.a.b.f.b.o3
    public final void v(Bundle bundle, w9 w9Var) {
        if (ca.b() && this.a.i.g.o(p.O0)) {
            J(w9Var);
            H(new f5(this, w9Var, bundle));
        }
    }

    @Override // m0.h.a.b.f.b.o3
    public final byte[] y(n nVar, String str) {
        c.e(str);
        Objects.requireNonNull(nVar, "null reference");
        I(str, true);
        this.a.j().m.b("Log and bundle. event", this.a.I().u(nVar.f));
        Objects.requireNonNull((m0.h.a.b.b.p.c) this.a.i.n);
        long nanoTime = System.nanoTime() / 1000000;
        x4 h = this.a.h();
        p5 p5Var = new p5(this, nVar, str);
        h.n();
        y4<?> y4Var = new y4<>(h, p5Var, true, "Task exception on worker thread");
        if (Thread.currentThread() == h.c) {
            y4Var.run();
        } else {
            h.u(y4Var);
        }
        try {
            byte[] bArr = (byte[]) y4Var.get();
            if (bArr == null) {
                this.a.j().f.b("Log and bundle returned null. appId", w3.s(str));
                bArr = new byte[0];
            }
            Objects.requireNonNull((m0.h.a.b.b.p.c) this.a.i.n);
            this.a.j().m.d("Log and bundle processed. event, size, time_ms", this.a.I().u(nVar.f), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.a.j().f.d("Failed to log and bundle. appId, event, error", w3.s(str), this.a.I().u(nVar.f), e);
            return null;
        }
    }
}
