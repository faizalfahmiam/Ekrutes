package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.util.DynamiteApi;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import m0.h.a.b.e.e.c;
import m0.h.a.b.e.e.d;
import m0.h.a.b.e.e.f;
import m0.h.a.b.e.e.fc;
import m0.h.a.b.e.e.hc;
import m0.h.a.b.f.b.a5;
import m0.h.a.b.f.b.a7;
import m0.h.a.b.f.b.a8;
import m0.h.a.b.f.b.b7;
import m0.h.a.b.f.b.b9;
import m0.h.a.b.f.b.c6;
import m0.h.a.b.f.b.c7;
import m0.h.a.b.f.b.d6;
import m0.h.a.b.f.b.e6;
import m0.h.a.b.f.b.f6;
import m0.h.a.b.f.b.i6;
import m0.h.a.b.f.b.j6;
import m0.h.a.b.f.b.j7;
import m0.h.a.b.f.b.k6;
import m0.h.a.b.f.b.k7;
import m0.h.a.b.f.b.m;
import m0.h.a.b.f.b.n;
import m0.h.a.b.f.b.n6;
import m0.h.a.b.f.b.p6;
import m0.h.a.b.f.b.q6;
import m0.h.a.b.f.b.s9;
import m0.h.a.b.f.b.u6;
import m0.h.a.b.f.b.u9;
import m0.h.a.b.f.b.v6;
import m0.h.a.b.f.b.w6;
import m0.h.a.b.f.b.x6;
import m0.h.a.b.f.b.y3;
import m0.h.a.b.f.b.z6;

@DynamiteApi
public class AppMeasurementDynamiteService extends fc {
    public a5 a = null;
    public Map<Integer, d6> b = new s0.e.a();

    public class a implements d6 {
        public c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // m0.h.a.b.f.b.d6
        public final void a(String str, String str2, Bundle bundle, long j) {
            try {
                this.a.k(str, str2, bundle, j);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.a.j().i.b("Event listener threw exception", e);
            }
        }
    }

    public class b implements e6 {
        public c a;

        public b(c cVar) {
            this.a = cVar;
        }
    }

    public final void G() {
        if (this.a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void beginAdUnitExposure(String str, long j) {
        G();
        this.a.A().w(str, j);
    }

    @Override // m0.h.a.b.e.e.gc
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        G();
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        s.P(null, str, str2, bundle);
    }

    @Override // m0.h.a.b.e.e.gc
    public void endAdUnitExposure(String str, long j) {
        G();
        this.a.A().z(str, j);
    }

    @Override // m0.h.a.b.e.e.gc
    public void generateEventId(hc hcVar) {
        G();
        this.a.t().J(hcVar, this.a.t().u0());
    }

    @Override // m0.h.a.b.e.e.gc
    public void getAppInstanceId(hc hcVar) {
        G();
        this.a.h().v(new c6(this, hcVar));
    }

    @Override // m0.h.a.b.e.e.gc
    public void getCachedAppInstanceId(hc hcVar) {
        G();
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        this.a.t().L(hcVar, s.g.get());
    }

    @Override // m0.h.a.b.e.e.gc
    public void getConditionalUserProperties(String str, String str2, hc hcVar) {
        G();
        this.a.h().v(new u9(this, hcVar, str, str2));
    }

    @Override // m0.h.a.b.e.e.gc
    public void getCurrentScreenClass(hc hcVar) {
        G();
        this.a.t().L(hcVar, this.a.s().J());
    }

    @Override // m0.h.a.b.e.e.gc
    public void getCurrentScreenName(hc hcVar) {
        G();
        this.a.t().L(hcVar, this.a.s().I());
    }

    @Override // m0.h.a.b.e.e.gc
    public void getGmpAppId(hc hcVar) {
        G();
        this.a.t().L(hcVar, this.a.s().K());
    }

    @Override // m0.h.a.b.e.e.gc
    public void getMaxUserProperties(String str, hc hcVar) {
        G();
        this.a.s();
        m0.g.a.a.c.e(str);
        this.a.t().I(hcVar, 25);
    }

    @Override // m0.h.a.b.e.e.gc
    public void getTestFlag(hc hcVar, int i) {
        G();
        if (i == 0) {
            s9 t = this.a.t();
            f6 s = this.a.s();
            Objects.requireNonNull(s);
            AtomicReference atomicReference = new AtomicReference();
            t.L(hcVar, (String) s.h().s(atomicReference, 15000, "String test flag value", new q6(s, atomicReference)));
        } else if (i == 1) {
            s9 t2 = this.a.t();
            f6 s2 = this.a.s();
            Objects.requireNonNull(s2);
            AtomicReference atomicReference2 = new AtomicReference();
            t2.J(hcVar, ((Long) s2.h().s(atomicReference2, 15000, "long test flag value", new v6(s2, atomicReference2))).longValue());
        } else if (i == 2) {
            s9 t3 = this.a.t();
            f6 s3 = this.a.s();
            Objects.requireNonNull(s3);
            AtomicReference atomicReference3 = new AtomicReference();
            double doubleValue = ((Double) s3.h().s(atomicReference3, 15000, "double test flag value", new x6(s3, atomicReference3))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                hcVar.f(bundle);
            } catch (RemoteException e) {
                t3.a.j().i.b("Error returning double value to wrapper", e);
            }
        } else if (i == 3) {
            s9 t4 = this.a.t();
            f6 s4 = this.a.s();
            Objects.requireNonNull(s4);
            AtomicReference atomicReference4 = new AtomicReference();
            t4.I(hcVar, ((Integer) s4.h().s(atomicReference4, 15000, "int test flag value", new u6(s4, atomicReference4))).intValue());
        } else if (i == 4) {
            s9 t5 = this.a.t();
            f6 s5 = this.a.s();
            Objects.requireNonNull(s5);
            AtomicReference atomicReference5 = new AtomicReference();
            t5.N(hcVar, ((Boolean) s5.h().s(atomicReference5, 15000, "boolean test flag value", new k6(s5, atomicReference5))).booleanValue());
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void getUserProperties(String str, String str2, boolean z, hc hcVar) {
        G();
        this.a.h().v(new c7(this, hcVar, str, str2, z));
    }

    @Override // m0.h.a.b.e.e.gc
    public void initForTests(Map map) {
        G();
    }

    @Override // m0.h.a.b.e.e.gc
    public void initialize(m0.h.a.b.c.a aVar, f fVar, long j) {
        Context context = (Context) m0.h.a.b.c.b.H(aVar);
        a5 a5Var = this.a;
        if (a5Var == null) {
            this.a = a5.a(context, fVar, Long.valueOf(j));
        } else {
            a5Var.j().i.a("Attempting to initialize multiple times");
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void isDataCollectionEnabled(hc hcVar) {
        G();
        this.a.h().v(new b9(this, hcVar));
    }

    @Override // m0.h.a.b.e.e.gc
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        G();
        this.a.s().C(str, str2, bundle, z, z2, j);
    }

    @Override // m0.h.a.b.e.e.gc
    public void logEventAndBundle(String str, String str2, Bundle bundle, hc hcVar, long j) {
        Bundle bundle2;
        G();
        m0.g.a.a.c.e(str2);
        if (bundle == null) {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        this.a.h().v(new a8(this, hcVar, new n(str2, new m(bundle), "app", j), str));
    }

    @Override // m0.h.a.b.e.e.gc
    public void logHealthData(int i, String str, m0.h.a.b.c.a aVar, m0.h.a.b.c.a aVar2, m0.h.a.b.c.a aVar3) {
        G();
        Object obj = null;
        Object H = aVar == null ? null : m0.h.a.b.c.b.H(aVar);
        Object H2 = aVar2 == null ? null : m0.h.a.b.c.b.H(aVar2);
        if (aVar3 != null) {
            obj = m0.h.a.b.c.b.H(aVar3);
        }
        this.a.j().w(i, true, false, str, H, H2, obj);
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivityCreated(m0.h.a.b.c.a aVar, Bundle bundle, long j) {
        G();
        a7 a7Var = this.a.s().c;
        if (a7Var != null) {
            this.a.s().G();
            a7Var.onActivityCreated((Activity) m0.h.a.b.c.b.H(aVar), bundle);
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivityDestroyed(m0.h.a.b.c.a aVar, long j) {
        G();
        a7 a7Var = this.a.s().c;
        if (a7Var != null) {
            this.a.s().G();
            a7Var.onActivityDestroyed((Activity) m0.h.a.b.c.b.H(aVar));
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivityPaused(m0.h.a.b.c.a aVar, long j) {
        G();
        a7 a7Var = this.a.s().c;
        if (a7Var != null) {
            this.a.s().G();
            a7Var.onActivityPaused((Activity) m0.h.a.b.c.b.H(aVar));
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivityResumed(m0.h.a.b.c.a aVar, long j) {
        G();
        a7 a7Var = this.a.s().c;
        if (a7Var != null) {
            this.a.s().G();
            a7Var.onActivityResumed((Activity) m0.h.a.b.c.b.H(aVar));
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivitySaveInstanceState(m0.h.a.b.c.a aVar, hc hcVar, long j) {
        G();
        a7 a7Var = this.a.s().c;
        Bundle bundle = new Bundle();
        if (a7Var != null) {
            this.a.s().G();
            a7Var.onActivitySaveInstanceState((Activity) m0.h.a.b.c.b.H(aVar), bundle);
        }
        try {
            hcVar.f(bundle);
        } catch (RemoteException e) {
            this.a.j().i.b("Error returning bundle value to wrapper", e);
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivityStarted(m0.h.a.b.c.a aVar, long j) {
        G();
        if (this.a.s().c != null) {
            this.a.s().G();
            Activity activity = (Activity) m0.h.a.b.c.b.H(aVar);
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void onActivityStopped(m0.h.a.b.c.a aVar, long j) {
        G();
        if (this.a.s().c != null) {
            this.a.s().G();
            Activity activity = (Activity) m0.h.a.b.c.b.H(aVar);
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void performAction(Bundle bundle, hc hcVar, long j) {
        G();
        hcVar.f(null);
    }

    @Override // m0.h.a.b.e.e.gc
    public void registerOnMeasurementEventListener(c cVar) {
        G();
        d6 d6Var = this.b.get(Integer.valueOf(cVar.a()));
        if (d6Var == null) {
            d6Var = new a(cVar);
            this.b.put(Integer.valueOf(cVar.a()), d6Var);
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        s.u();
        if (!s.e.add(d6Var)) {
            s.j().i.a("OnEventListener already registered");
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void resetAnalyticsData(long j) {
        G();
        f6 s = this.a.s();
        s.g.set(null);
        s.h().v(new n6(s, j));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setConditionalUserProperty(Bundle bundle, long j) {
        G();
        if (bundle == null) {
            this.a.j().f.a("Conditional user property must not be null");
        } else {
            this.a.s().x(bundle, j);
        }
    }

    @Override // m0.h.a.b.e.e.gc
    public void setCurrentScreen(m0.h.a.b.c.a aVar, String str, String str2, long j) {
        y3 y3Var;
        Integer valueOf;
        String str3;
        y3 y3Var2;
        String str4;
        G();
        j7 w = this.a.w();
        Activity activity = (Activity) m0.h.a.b.c.b.H(aVar);
        if (!w.a.g.A().booleanValue()) {
            y3Var2 = w.j().k;
            str4 = "setCurrentScreen cannot be called while screen reporting is disabled.";
        } else if (w.c == null) {
            y3Var2 = w.j().k;
            str4 = "setCurrentScreen cannot be called while no activity active";
        } else if (w.f.get(activity) == null) {
            y3Var2 = w.j().k;
            str4 = "setCurrentScreen must be called with an activity in the activity lifecycle";
        } else {
            if (str2 == null) {
                str2 = j7.y(activity.getClass().getCanonicalName());
            }
            boolean q02 = s9.q0(w.c.b, str2);
            boolean q03 = s9.q0(w.c.a, str);
            if (!q02 || !q03) {
                if (str != null && (str.length() <= 0 || str.length() > 100)) {
                    y3Var = w.j().k;
                    valueOf = Integer.valueOf(str.length());
                    str3 = "Invalid screen name length in setCurrentScreen. Length";
                } else if (str2 == null || (str2.length() > 0 && str2.length() <= 100)) {
                    w.j().n.c("Setting current screen to name, class", str == null ? "null" : str, str2);
                    k7 k7Var = new k7(str, str2, w.e().u0(), false);
                    w.f.put(activity, k7Var);
                    w.A(activity, k7Var, true);
                    return;
                } else {
                    y3Var = w.j().k;
                    valueOf = Integer.valueOf(str2.length());
                    str3 = "Invalid class name length in setCurrentScreen. Length";
                }
                y3Var.b(str3, valueOf);
                return;
            }
            y3Var2 = w.j().k;
            str4 = "setCurrentScreen cannot be called with the same class and name";
        }
        y3Var2.a(str4);
    }

    @Override // m0.h.a.b.e.e.gc
    public void setDataCollectionEnabled(boolean z) {
        G();
        f6 s = this.a.s();
        s.u();
        Objects.requireNonNull(s.a);
        s.h().v(new z6(s, z));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setDefaultEventParameters(Bundle bundle) {
        G();
        f6 s = this.a.s();
        s.h().v(new i6(s, bundle == null ? null : new Bundle(bundle)));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setEventInterceptor(c cVar) {
        G();
        f6 s = this.a.s();
        b bVar = new b(cVar);
        Objects.requireNonNull(s.a);
        s.u();
        s.h().v(new p6(s, bVar));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setInstanceIdProvider(d dVar) {
        G();
    }

    @Override // m0.h.a.b.e.e.gc
    public void setMeasurementEnabled(boolean z, long j) {
        G();
        f6 s = this.a.s();
        s.u();
        Objects.requireNonNull(s.a);
        s.h().v(new w6(s, z));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setMinimumSessionDuration(long j) {
        G();
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        s.h().v(new b7(s, j));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setSessionTimeoutDuration(long j) {
        G();
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        s.h().v(new j6(s, j));
    }

    @Override // m0.h.a.b.e.e.gc
    public void setUserId(String str, long j) {
        G();
        this.a.s().F(null, "_id", str, true, j);
    }

    @Override // m0.h.a.b.e.e.gc
    public void setUserProperty(String str, String str2, m0.h.a.b.c.a aVar, boolean z, long j) {
        G();
        this.a.s().F(str, str2, m0.h.a.b.c.b.H(aVar), z, j);
    }

    @Override // m0.h.a.b.e.e.gc
    public void unregisterOnMeasurementEventListener(c cVar) {
        G();
        d6 remove = this.b.remove(Integer.valueOf(cVar.a()));
        if (remove == null) {
            remove = new a(cVar);
        }
        f6 s = this.a.s();
        Objects.requireNonNull(s.a);
        s.u();
        if (!s.e.remove(remove)) {
            s.j().i.a("OnEventListener had not been registered");
        }
    }
}
