package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import o0.h.a.b.c.a;

public final class ic extends a implements gc {
    public ic(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // o0.h.a.b.e.e.gc
    public final void beginAdUnitExposure(String str, long j) {
        Parcel F = F();
        F.writeString(str);
        F.writeLong(j);
        H(23, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        w.c(F, bundle);
        H(9, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void endAdUnitExposure(String str, long j) {
        Parcel F = F();
        F.writeString(str);
        F.writeLong(j);
        H(24, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void generateEventId(hc hcVar) {
        Parcel F = F();
        w.b(F, hcVar);
        H(22, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getCachedAppInstanceId(hc hcVar) {
        Parcel F = F();
        w.b(F, hcVar);
        H(19, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getConditionalUserProperties(String str, String str2, hc hcVar) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        w.b(F, hcVar);
        H(10, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getCurrentScreenClass(hc hcVar) {
        Parcel F = F();
        w.b(F, hcVar);
        H(17, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getCurrentScreenName(hc hcVar) {
        Parcel F = F();
        w.b(F, hcVar);
        H(16, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getGmpAppId(hc hcVar) {
        Parcel F = F();
        w.b(F, hcVar);
        H(21, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getMaxUserProperties(String str, hc hcVar) {
        Parcel F = F();
        F.writeString(str);
        w.b(F, hcVar);
        H(6, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void getUserProperties(String str, String str2, boolean z, hc hcVar) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        ClassLoader classLoader = w.a;
        F.writeInt(z ? 1 : 0);
        w.b(F, hcVar);
        H(5, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void initialize(a aVar, f fVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        w.c(F, fVar);
        F.writeLong(j);
        H(1, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        w.c(F, bundle);
        F.writeInt(z ? 1 : 0);
        F.writeInt(z2 ? 1 : 0);
        F.writeLong(j);
        H(2, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void logHealthData(int i, String str, a aVar, a aVar2, a aVar3) {
        Parcel F = F();
        F.writeInt(i);
        F.writeString(str);
        w.b(F, aVar);
        w.b(F, aVar2);
        w.b(F, aVar3);
        H(33, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivityCreated(a aVar, Bundle bundle, long j) {
        Parcel F = F();
        w.b(F, aVar);
        w.c(F, bundle);
        F.writeLong(j);
        H(27, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivityDestroyed(a aVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        F.writeLong(j);
        H(28, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivityPaused(a aVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        F.writeLong(j);
        H(29, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivityResumed(a aVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        F.writeLong(j);
        H(30, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivitySaveInstanceState(a aVar, hc hcVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        w.b(F, hcVar);
        F.writeLong(j);
        H(31, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivityStarted(a aVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        F.writeLong(j);
        H(25, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void onActivityStopped(a aVar, long j) {
        Parcel F = F();
        w.b(F, aVar);
        F.writeLong(j);
        H(26, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void registerOnMeasurementEventListener(c cVar) {
        Parcel F = F();
        w.b(F, cVar);
        H(35, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel F = F();
        w.c(F, bundle);
        F.writeLong(j);
        H(8, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void setCurrentScreen(a aVar, String str, String str2, long j) {
        Parcel F = F();
        w.b(F, aVar);
        F.writeString(str);
        F.writeString(str2);
        F.writeLong(j);
        H(15, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void setDataCollectionEnabled(boolean z) {
        Parcel F = F();
        ClassLoader classLoader = w.a;
        F.writeInt(z ? 1 : 0);
        H(39, F);
    }

    @Override // o0.h.a.b.e.e.gc
    public final void setUserProperty(String str, String str2, a aVar, boolean z, long j) {
        Parcel F = F();
        F.writeString(str);
        F.writeString(str2);
        w.b(F, aVar);
        F.writeInt(z ? 1 : 0);
        F.writeLong(j);
        H(4, F);
    }
}
