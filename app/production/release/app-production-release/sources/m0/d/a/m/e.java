package m0.d.a.m;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import m0.d.a.h;
import m0.d.a.m.c;
import m0.d.a.p.b;
import m0.d.a.r.j;

public final class e implements c {
    public final Context f;
    public final c.a g;
    public boolean h;
    public boolean i;
    public final BroadcastReceiver j = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.h;
            eVar.h = eVar.l(context);
            if (z != e.this.h) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    StringBuilder s = m0.b.a.a.a.s("connectivity changed, isConnected: ");
                    s.append(e.this.h);
                    Log.d("ConnectivityMonitor", s.toString());
                }
                e eVar2 = e.this;
                c.a aVar = eVar2.g;
                boolean z2 = eVar2.h;
                h.b bVar = (h.b) aVar;
                Objects.requireNonNull(bVar);
                if (z2) {
                    synchronized (h.this) {
                        n nVar = bVar.a;
                        Iterator it = ((ArrayList) j.e(nVar.a)).iterator();
                        while (it.hasNext()) {
                            b bVar2 = (b) it.next();
                            if (!bVar2.d() && !bVar2.a()) {
                                bVar2.clear();
                                if (!nVar.c) {
                                    bVar2.c();
                                } else {
                                    nVar.b.add(bVar2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public e(Context context, c.a aVar) {
        this.f = context.getApplicationContext();
        this.g = aVar;
    }

    @Override // m0.d.a.m.i
    public void d() {
        if (this.i) {
            this.f.unregisterReceiver(this.j);
            this.i = false;
        }
    }

    @Override // m0.d.a.m.i
    public void i() {
        if (!this.i) {
            this.h = l(this.f);
            try {
                this.f.registerReceiver(this.j, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.i = true;
            } catch (SecurityException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register", e);
                }
            }
        }
    }

    @Override // m0.d.a.m.i
    public void k() {
    }

    @SuppressLint({"MissingPermission"})
    public boolean l(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Objects.requireNonNull(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (RuntimeException e) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e);
            }
            return true;
        }
    }
}
