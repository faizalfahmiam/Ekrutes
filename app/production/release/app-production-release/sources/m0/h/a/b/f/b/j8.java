package m0.h.a.b.f.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Objects;
import m0.g.a.a.c;
import m0.h.a.b.b.m.b;
import m0.h.a.b.b.o.a;

public final class j8 implements ServiceConnection, b.a, b.AbstractC0061b {
    public volatile boolean a;
    public volatile x3 b;
    public final /* synthetic */ s7 c;

    public j8(s7 s7Var) {
        this.c = s7Var;
    }

    @Override // m0.h.a.b.b.m.b.a
    public final void a(int i) {
        c.d("MeasurementServiceConnection.onConnectionSuspended");
        this.c.j().m.a("Service connection suspended");
        this.c.h().v(new n8(this));
    }

    @Override // m0.h.a.b.b.m.b.AbstractC0061b
    public final void b(m0.h.a.b.b.b bVar) {
        c.d("MeasurementServiceConnection.onConnectionFailed");
        a5 a5Var = this.c.a;
        w3 w3Var = a5Var.i;
        w3 w3Var2 = (w3Var == null || !w3Var.r()) ? null : a5Var.i;
        if (w3Var2 != null) {
            w3Var2.i.b("Service connection failed", bVar);
        }
        synchronized (this) {
            this.a = false;
            this.b = null;
        }
        this.c.h().v(new q8(this));
    }

    @Override // m0.h.a.b.b.m.b.a
    public final void c(Bundle bundle) {
        c.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                this.c.h().v(new o8(this, (o3) this.b.j()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.b = null;
                this.a = false;
            }
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        c.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.a = false;
                this.c.j().f.a("Service connected with null binder");
                return;
            }
            o3 o3Var = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    o3Var = queryLocalInterface instanceof o3 ? (o3) queryLocalInterface : new q3(iBinder);
                    this.c.j().n.a("Bound to IMeasurementService interface");
                } else {
                    this.c.j().f.b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.c.j().f.a("Service connect failed to get IMeasurementService");
            }
            if (o3Var == null) {
                this.a = false;
                try {
                    a b2 = a.b();
                    s7 s7Var = this.c;
                    Context context = s7Var.a.a;
                    j8 j8Var = s7Var.c;
                    Objects.requireNonNull(b2);
                    context.unbindService(j8Var);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.c.h().v(new m8(this, o3Var));
            }
        }
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        c.d("MeasurementServiceConnection.onServiceDisconnected");
        this.c.j().m.a("Service disconnected");
        this.c.h().v(new l8(this, componentName));
    }
}
