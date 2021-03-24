package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import java.util.Objects;
import o0.h.a.b.f.b.a5;
import o0.h.a.b.f.b.t4;
import o0.h.a.b.f.b.w3;
import o0.h.a.b.f.b.w4;
import o0.h.a.b.f.b.y3;
import u0.n.a.a;

public final class AppMeasurementReceiver extends a implements w4 {
    public t4 c;

    public final void onReceive(Context context, Intent intent) {
        String str;
        y3 y3Var;
        if (this.c == null) {
            this.c = new t4(this);
        }
        t4 t4Var = this.c;
        Objects.requireNonNull(t4Var);
        w3 j = a5.a(context, null, null).j();
        if (intent == null) {
            y3Var = j.i;
            str = "Receiver called with null intent";
        } else {
            String action = intent.getAction();
            j.n.b("Local receiver got", action);
            if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
                Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
                className.setAction("com.google.android.gms.measurement.UPLOAD");
                j.n.a("Starting wakeful intent.");
                Objects.requireNonNull((AppMeasurementReceiver) t4Var.a);
                SparseArray<PowerManager.WakeLock> sparseArray = a.a;
                synchronized (sparseArray) {
                    int i = a.b;
                    int i2 = i + 1;
                    a.b = i2;
                    if (i2 <= 0) {
                        a.b = 1;
                    }
                    className.putExtra("androidx.contentpager.content.wakelockid", i);
                    ComponentName startService = context.startService(className);
                    if (startService != null) {
                        PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                        newWakeLock.setReferenceCounted(false);
                        newWakeLock.acquire(60000);
                        sparseArray.put(i, newWakeLock);
                    }
                }
                return;
            } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                y3Var = j.i;
                str = "Install Referrer Broadcasts are deprecated";
            } else {
                return;
            }
        }
        y3Var.a(str);
    }
}
