package o0.h.a.b.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.b.f;
import o0.h.a.b.b.g;
import o0.h.a.b.e.a.c;
import o0.h.a.b.e.a.d;

@ParametersAreNonnullByDefault
public class a {
    @GuardedBy("this")
    public o0.h.a.b.b.a a;
    @GuardedBy("this")
    public o0.h.a.b.e.a.b b;
    @GuardedBy("this")
    public boolean c;
    public final Object d = new Object();
    @GuardedBy("mAutoDisconnectTaskLock")
    public b e;
    @GuardedBy("this")
    public final Context f;
    public final boolean g;
    public final long h;

    /* renamed from: o0.h.a.b.a.a.a$a  reason: collision with other inner class name */
    public static final class C0072a {
        public final String a;
        public final boolean b;

        public C0072a(String str, boolean z) {
            this.a = str;
            this.b = z;
        }

        public final String toString() {
            String str = this.a;
            boolean z = this.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z);
            return sb.toString();
        }
    }

    public static class b extends Thread {
        public WeakReference<a> f;
        public long g;
        public CountDownLatch h = new CountDownLatch(1);
        public boolean i = false;

        public b(a aVar, long j) {
            this.f = new WeakReference<>(aVar);
            this.g = j;
            start();
        }

        public final void run() {
            a aVar;
            try {
                if (!this.h.await(this.g, TimeUnit.MILLISECONDS) && (aVar = this.f.get()) != null) {
                    aVar.a();
                    this.i = true;
                }
            } catch (InterruptedException unused) {
                a aVar2 = this.f.get();
                if (aVar2 != null) {
                    aVar2.a();
                    this.i = true;
                }
            }
        }
    }

    public a(Context context, long j, boolean z, boolean z2) {
        Context applicationContext;
        Objects.requireNonNull(context, "null reference");
        if (z && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f = context;
        this.c = false;
        this.h = j;
        this.g = z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002a A[Catch:{ all -> 0x0030 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002b A[Catch:{ all -> 0x0030 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static o0.h.a.b.a.a.a.C0072a b(android.content.Context r13) {
        /*
        // Method dump skipped, instructions count: 118
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.a.a.a.b(android.content.Context):o0.h.a.b.a.a.a$a");
    }

    public static o0.h.a.b.b.a d(Context context, boolean z) {
        try {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            int c2 = f.b.c(context, 12451000);
            if (c2 == 0 || c2 == 2) {
                String str = z ? "com.google.android.gms.ads.identifier.service.PERSISTENT_START" : "com.google.android.gms.ads.identifier.service.START";
                o0.h.a.b.b.a aVar = new o0.h.a.b.b.a();
                Intent intent = new Intent(str);
                intent.setPackage("com.google.android.gms");
                try {
                    o0.h.a.b.b.o.a b2 = o0.h.a.b.b.o.a.b();
                    Objects.requireNonNull(b2);
                    context.getClass().getName();
                    if (b2.c(context, intent, aVar, 1)) {
                        return aVar;
                    }
                    throw new IOException("Connection failure");
                } catch (Throwable th) {
                    throw new IOException(th);
                }
            } else {
                throw new IOException("Google Play services not available");
            }
        } catch (PackageManager.NameNotFoundException unused) {
            throw new g(9);
        }
    }

    public static o0.h.a.b.e.a.b e(o0.h.a.b.b.a aVar) {
        try {
            IBinder a2 = aVar.a(10000, TimeUnit.MILLISECONDS);
            int i = c.a;
            IInterface queryLocalInterface = a2.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
            return queryLocalInterface instanceof o0.h.a.b.e.a.b ? (o0.h.a.b.e.a.b) queryLocalInterface : new d(a2);
        } catch (InterruptedException unused) {
            throw new IOException("Interrupted exception");
        } catch (Throwable th) {
            throw new IOException(th);
        }
    }

    public final void a() {
        o0.g.a.a.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.f != null && this.a != null) {
                try {
                    if (this.c) {
                        o0.h.a.b.b.o.a b2 = o0.h.a.b.b.o.a.b();
                        Context context = this.f;
                        o0.h.a.b.b.a aVar = this.a;
                        Objects.requireNonNull(b2);
                        context.unbindService(aVar);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.c = false;
                this.b = null;
                this.a = null;
            }
        }
    }

    public C0072a c() {
        C0072a aVar;
        o0.g.a.a.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (!this.c) {
                synchronized (this.d) {
                    b bVar = this.e;
                    if (bVar == null || !bVar.i) {
                        throw new IOException("AdvertisingIdClient is not connected.");
                    }
                }
                try {
                    g(false);
                    if (!this.c) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.");
                    }
                } catch (Exception e2) {
                    throw new IOException("AdvertisingIdClient cannot reconnect.", e2);
                }
            }
            Objects.requireNonNull(this.a, "null reference");
            Objects.requireNonNull(this.b, "null reference");
            try {
                aVar = new C0072a(this.b.d(), this.b.x(true));
            } catch (RemoteException e3) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", e3);
                throw new IOException("Remote exception");
            }
        }
        f();
        return aVar;
    }

    public final void f() {
        synchronized (this.d) {
            b bVar = this.e;
            if (bVar != null) {
                bVar.h.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            if (this.h > 0) {
                this.e = new b(this, this.h);
            }
        }
    }

    public void finalize() {
        a();
        super.finalize();
    }

    public final void g(boolean z) {
        o0.g.a.a.c.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            if (this.c) {
                a();
            }
            o0.h.a.b.b.a d2 = d(this.f, this.g);
            this.a = d2;
            this.b = e(d2);
            this.c = true;
            if (z) {
                f();
            }
        }
    }

    public final boolean h(C0072a aVar, boolean z, float f2, long j, String str, Throwable th) {
        String str2;
        if (Math.random() > ((double) f2)) {
            return false;
        }
        HashMap hashMap = new HashMap();
        String str3 = "1";
        hashMap.put("app_context", z ? str3 : "0");
        if (aVar != null) {
            if (!aVar.b) {
                str3 = "0";
            }
            hashMap.put("limit_ad_tracking", str3);
        }
        if (!(aVar == null || (str2 = aVar.a) == null)) {
            hashMap.put("ad_id_size", Integer.toString(str2.length()));
        }
        if (th != null) {
            hashMap.put("error", th.getClass().getName());
        }
        if (str != null && !str.isEmpty()) {
            hashMap.put("experiment_id", str);
        }
        hashMap.put("tag", "AdvertisingIdClient");
        hashMap.put("time_spent", Long.toString(j));
        new b(hashMap).start();
        return true;
    }
}
