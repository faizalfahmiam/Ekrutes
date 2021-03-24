package o0.h.a.b.e.e;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import o0.h.a.b.c.a;

public abstract class fc extends w0 implements gc {
    public fc() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static gc asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return queryLocalInterface instanceof gc ? (gc) queryLocalInterface : new ic(iBinder);
    }

    @Override // o0.h.a.b.e.e.w0
    public final boolean F(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z = false;
        hc hcVar = null;
        hc hcVar2 = null;
        hc hcVar3 = null;
        c cVar = null;
        c cVar2 = null;
        c cVar3 = null;
        hc hcVar4 = null;
        hc hcVar5 = null;
        hc hcVar6 = null;
        hc hcVar7 = null;
        hc hcVar8 = null;
        hc hcVar9 = null;
        d dVar = null;
        hc hcVar10 = null;
        hc hcVar11 = null;
        hc hcVar12 = null;
        hc hcVar13 = null;
        hc hcVar14 = null;
        switch (i) {
            case 1:
                initialize(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), (f) w.a(parcel, f.CREATOR), parcel.readLong());
                break;
            case 2:
                logEvent(parcel.readString(), parcel.readString(), (Bundle) w.a(parcel, Bundle.CREATOR), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readLong());
                break;
            case 3:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) w.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar = queryLocalInterface instanceof hc ? (hc) queryLocalInterface : new jc(readStrongBinder);
                }
                logEventAndBundle(readString, readString2, bundle, hcVar, parcel.readLong());
                break;
            case 4:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                a G = a.AbstractBinderC0077a.G(parcel.readStrongBinder());
                ClassLoader classLoader = w.a;
                setUserProperty(readString3, readString4, G, parcel.readInt() != 0, parcel.readLong());
                break;
            case 5:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                ClassLoader classLoader2 = w.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar14 = queryLocalInterface2 instanceof hc ? (hc) queryLocalInterface2 : new jc(readStrongBinder2);
                }
                getUserProperties(readString5, readString6, z, hcVar14);
                break;
            case 6:
                String readString7 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar13 = queryLocalInterface3 instanceof hc ? (hc) queryLocalInterface3 : new jc(readStrongBinder3);
                }
                getMaxUserProperties(readString7, hcVar13);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) w.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) w.a(parcel, Bundle.CREATOR));
                break;
            case 10:
                String readString8 = parcel.readString();
                String readString9 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar12 = queryLocalInterface4 instanceof hc ? (hc) queryLocalInterface4 : new jc(readStrongBinder4);
                }
                getConditionalUserProperties(readString8, readString9, hcVar12);
                break;
            case 11:
                ClassLoader classLoader3 = w.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                setMeasurementEnabled(z, parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case 13:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case 14:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case 16:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar11 = queryLocalInterface5 instanceof hc ? (hc) queryLocalInterface5 : new jc(readStrongBinder5);
                }
                getCurrentScreenName(hcVar11);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar10 = queryLocalInterface6 instanceof hc ? (hc) queryLocalInterface6 : new jc(readStrongBinder6);
                }
                getCurrentScreenClass(hcVar10);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    dVar = queryLocalInterface7 instanceof d ? (d) queryLocalInterface7 : new g(readStrongBinder7);
                }
                setInstanceIdProvider(dVar);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar9 = queryLocalInterface8 instanceof hc ? (hc) queryLocalInterface8 : new jc(readStrongBinder8);
                }
                getCachedAppInstanceId(hcVar9);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar8 = queryLocalInterface9 instanceof hc ? (hc) queryLocalInterface9 : new jc(readStrongBinder9);
                }
                getAppInstanceId(hcVar8);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar7 = queryLocalInterface10 instanceof hc ? (hc) queryLocalInterface10 : new jc(readStrongBinder10);
                }
                getGmpAppId(hcVar7);
                break;
            case 22:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar6 = queryLocalInterface11 instanceof hc ? (hc) queryLocalInterface11 : new jc(readStrongBinder11);
                }
                generateEventId(hcVar6);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 25:
                onActivityStarted(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 26:
                onActivityStopped(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 27:
                onActivityCreated(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), (Bundle) w.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 28:
                onActivityDestroyed(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 29:
                onActivityPaused(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 30:
                onActivityResumed(a.AbstractBinderC0077a.G(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 31:
                a G2 = a.AbstractBinderC0077a.G(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar5 = queryLocalInterface12 instanceof hc ? (hc) queryLocalInterface12 : new jc(readStrongBinder12);
                }
                onActivitySaveInstanceState(G2, hcVar5, parcel.readLong());
                break;
            case 32:
                Bundle bundle2 = (Bundle) w.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar4 = queryLocalInterface13 instanceof hc ? (hc) queryLocalInterface13 : new jc(readStrongBinder13);
                }
                performAction(bundle2, hcVar4, parcel.readLong());
                break;
            case 33:
                logHealthData(parcel.readInt(), parcel.readString(), a.AbstractBinderC0077a.G(parcel.readStrongBinder()), a.AbstractBinderC0077a.G(parcel.readStrongBinder()), a.AbstractBinderC0077a.G(parcel.readStrongBinder()));
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cVar3 = queryLocalInterface14 instanceof c ? (c) queryLocalInterface14 : new e(readStrongBinder14);
                }
                setEventInterceptor(cVar3);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cVar2 = queryLocalInterface15 instanceof c ? (c) queryLocalInterface15 : new e(readStrongBinder15);
                }
                registerOnMeasurementEventListener(cVar2);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    cVar = queryLocalInterface16 instanceof c ? (c) queryLocalInterface16 : new e(readStrongBinder16);
                }
                unregisterOnMeasurementEventListener(cVar);
                break;
            case 37:
                initForTests(parcel.readHashMap(w.a));
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar3 = queryLocalInterface17 instanceof hc ? (hc) queryLocalInterface17 : new jc(readStrongBinder17);
                }
                getTestFlag(hcVar3, parcel.readInt());
                break;
            case 39:
                ClassLoader classLoader4 = w.a;
                if (parcel.readInt() != 0) {
                    z = true;
                }
                setDataCollectionEnabled(z);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    hcVar2 = queryLocalInterface18 instanceof hc ? (hc) queryLocalInterface18 : new jc(readStrongBinder18);
                }
                isDataCollectionEnabled(hcVar2);
                break;
            case 41:
            default:
                return false;
            case 42:
                setDefaultEventParameters((Bundle) w.a(parcel, Bundle.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
