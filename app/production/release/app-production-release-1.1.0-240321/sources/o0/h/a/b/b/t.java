package o0.h.a.b.b;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Objects;
import javax.annotation.CheckReturnValue;
import o0.h.a.b.b.m.x;
import o0.h.a.b.b.m.y;
import o0.h.a.b.b.m.z;
import o0.h.a.b.c.b;

@CheckReturnValue
public final class t {
    public static volatile x a;
    public static final Object b = new Object();
    public static Context c;

    public static d0 a(String str, v vVar, boolean z, boolean z2) {
        x xVar;
        try {
            if (a == null) {
                Objects.requireNonNull(c, "null reference");
                synchronized (b) {
                    if (a == null) {
                        IBinder b2 = DynamiteModule.c(c, DynamiteModule.j, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                        int i = y.a;
                        if (b2 == null) {
                            xVar = null;
                        } else {
                            IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                            xVar = queryLocalInterface instanceof x ? (x) queryLocalInterface : new z(b2);
                        }
                        a = xVar;
                    }
                }
            }
            Objects.requireNonNull(c, "null reference");
            try {
                if (a.t(new b0(str, vVar, z, z2), new b(c.getPackageManager()))) {
                    return d0.d;
                }
                return new f0(new u(z, str, vVar), null);
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return new d0(false, "module call", e);
            }
        } catch (DynamiteModule.a e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            String valueOf = String.valueOf(e2.getMessage());
            return new d0(false, valueOf.length() != 0 ? "module init: ".concat(valueOf) : new String("module init: "), e2);
        }
    }
}
