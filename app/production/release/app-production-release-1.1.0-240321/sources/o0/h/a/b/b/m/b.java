package o0.h.a.b.b.m;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.b.m.f;
import o0.h.a.b.b.m.i;

public abstract class b<T extends IInterface> {
    public static final o0.h.a.b.b.d[] v = new o0.h.a.b.b.d[0];
    public u a;
    public final Context b;
    public final f c;
    public final o0.h.a.b.b.f d;
    public final Handler e;
    public final Object f = new Object();
    public final Object g = new Object();
    @GuardedBy("mServiceBrokerLock")
    public k h;
    public c i;
    @GuardedBy("mLock")
    public T j;
    public final ArrayList<g<?>> k = new ArrayList<>();
    @GuardedBy("mLock")
    public i l;
    @GuardedBy("mLock")
    public int m = 1;
    public final a n;
    public final AbstractC0075b o;
    public final int p;
    public final String q;
    public o0.h.a.b.b.b r = null;
    public boolean s = false;
    public volatile o t = null;
    public AtomicInteger u = new AtomicInteger(0);

    public interface a {
        void a(int i);

        void c(Bundle bundle);
    }

    /* renamed from: o0.h.a.b.b.m.b$b  reason: collision with other inner class name */
    public interface AbstractC0075b {
        void b(o0.h.a.b.b.b bVar);
    }

    public interface c {
        void a(o0.h.a.b.b.b bVar);
    }

    public class d implements c {
        public d() {
        }

        @Override // o0.h.a.b.b.m.b.c
        public void a(o0.h.a.b.b.b bVar) {
            if (bVar.g()) {
                b bVar2 = b.this;
                bVar2.h(null, bVar2.i());
                return;
            }
            AbstractC0075b bVar3 = b.this.o;
            if (bVar3 != null) {
                bVar3.b(bVar);
            }
        }
    }

    public abstract class e extends g<Boolean> {
        public final int d;
        public final Bundle e;

        public e(int i, Bundle bundle) {
            super(Boolean.TRUE);
            this.d = i;
            this.e = bundle;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // o0.h.a.b.b.m.b.g
        public final /* synthetic */ void b(Boolean bool) {
            o0.h.a.b.b.b bVar;
            int i = this.d;
            PendingIntent pendingIntent = null;
            if (i != 0) {
                if (i != 10) {
                    b.this.q(1, null);
                    Bundle bundle = this.e;
                    if (bundle != null) {
                        pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                    }
                    bVar = new o0.h.a.b.b.b(this.d, pendingIntent);
                } else {
                    b.this.q(1, null);
                    throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", getClass().getSimpleName(), b.this.l(), b.this.k()));
                }
            } else if (!e()) {
                b.this.q(1, null);
                bVar = new o0.h.a.b.b.b(8, null);
            } else {
                return;
            }
            d(bVar);
        }

        @Override // o0.h.a.b.b.m.b.g
        public final void c() {
        }

        public abstract void d(o0.h.a.b.b.b bVar);

        public abstract boolean e();
    }

    public final class f extends o0.h.a.b.e.c.d {
        public f(Looper looper) {
            super(looper);
        }

        public static boolean a(Message message) {
            int i = message.what;
            return i == 2 || i == 1 || i == 7;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x002f, code lost:
            if (r0 == 5) goto L_0x0031;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void handleMessage(android.os.Message r8) {
            /*
            // Method dump skipped, instructions count: 351
            */
            throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.b.m.b.f.handleMessage(android.os.Message):void");
        }
    }

    public abstract class g<TListener> {
        public TListener a;
        public boolean b = false;

        public g(TListener tlistener) {
            this.a = tlistener;
        }

        public final void a() {
            synchronized (this) {
                this.a = null;
            }
            synchronized (b.this.k) {
                b.this.k.remove(this);
            }
        }

        public abstract void b(TListener tlistener);

        public abstract void c();
    }

    public static final class h extends i.a {
        public b a;
        public final int b;

        public h(b bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public final void G(int i, IBinder iBinder, Bundle bundle) {
            o0.g.a.a.c.i(this.a, "onPostInitComplete can be called only once per call to getRemoteService");
            b bVar = this.a;
            int i2 = this.b;
            Handler handler = bVar.e;
            handler.sendMessage(handler.obtainMessage(1, i2, -1, new j(i, iBinder, bundle)));
            this.a = null;
        }
    }

    public final class i implements ServiceConnection {
        public final int a;

        public i(int i) {
            this.a = i;
        }

        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            b bVar = b.this;
            if (iBinder == null) {
                b.r(bVar);
                return;
            }
            synchronized (bVar.g) {
                b bVar2 = b.this;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                bVar2.h = (queryLocalInterface == null || !(queryLocalInterface instanceof k)) ? new j(iBinder) : (k) queryLocalInterface;
            }
            b bVar3 = b.this;
            int i = this.a;
            Handler handler = bVar3.e;
            handler.sendMessage(handler.obtainMessage(7, i, -1, new k(0)));
        }

        public final void onServiceDisconnected(ComponentName componentName) {
            b bVar;
            synchronized (b.this.g) {
                bVar = b.this;
                bVar.h = null;
            }
            Handler handler = bVar.e;
            handler.sendMessage(handler.obtainMessage(6, this.a, 1));
        }
    }

    public final class j extends e {
        public final IBinder g;

        public j(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.g = iBinder;
        }

        @Override // o0.h.a.b.b.m.b.e
        public final void d(o0.h.a.b.b.b bVar) {
            AbstractC0075b bVar2 = b.this.o;
            if (bVar2 != null) {
                bVar2.b(bVar);
            }
            Objects.requireNonNull(b.this);
            System.currentTimeMillis();
        }

        @Override // o0.h.a.b.b.m.b.e
        public final boolean e() {
            try {
                String interfaceDescriptor = this.g.getInterfaceDescriptor();
                if (!b.this.k().equals(interfaceDescriptor)) {
                    String k = b.this.k();
                    StringBuilder sb = new StringBuilder(String.valueOf(interfaceDescriptor).length() + String.valueOf(k).length() + 34);
                    sb.append("service descriptor mismatch: ");
                    sb.append(k);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface c = b.this.c(this.g);
                if (c == null || (!b.s(b.this, 2, 4, c) && !b.s(b.this, 3, 4, c))) {
                    return false;
                }
                b bVar = b.this;
                bVar.r = null;
                a aVar = bVar.n;
                if (aVar == null) {
                    return true;
                }
                aVar.c(null);
                return true;
            } catch (RemoteException unused) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    public final class k extends e {
        public k(int i) {
            super(i, null);
        }

        @Override // o0.h.a.b.b.m.b.e
        public final void d(o0.h.a.b.b.b bVar) {
            Objects.requireNonNull(b.this);
            b.this.i.a(bVar);
            Objects.requireNonNull(b.this);
            System.currentTimeMillis();
        }

        @Override // o0.h.a.b.b.m.b.e
        public final boolean e() {
            b.this.i.a(o0.h.a.b.b.b.j);
            return true;
        }
    }

    public b(Context context, Looper looper, f fVar, o0.h.a.b.b.f fVar2, int i2, a aVar, AbstractC0075b bVar, String str) {
        o0.g.a.a.c.i(context, "Context must not be null");
        this.b = context;
        o0.g.a.a.c.i(looper, "Looper must not be null");
        o0.g.a.a.c.i(fVar, "Supervisor must not be null");
        this.c = fVar;
        o0.g.a.a.c.i(fVar2, "API availability must not be null");
        this.d = fVar2;
        this.e = new f(looper);
        this.p = i2;
        this.n = aVar;
        this.o = bVar;
        this.q = str;
    }

    public static void r(b bVar) {
        boolean z;
        int i2;
        synchronized (bVar.f) {
            z = bVar.m == 3;
        }
        if (z) {
            i2 = 5;
            bVar.s = true;
        } else {
            i2 = 4;
        }
        Handler handler = bVar.e;
        handler.sendMessage(handler.obtainMessage(i2, bVar.u.get(), 16));
    }

    public static boolean s(b bVar, int i2, int i3, IInterface iInterface) {
        boolean z;
        synchronized (bVar.f) {
            if (bVar.m != i2) {
                z = false;
            } else {
                bVar.q(i3, iInterface);
                z = true;
            }
        }
        return z;
    }

    public static boolean t(b bVar) {
        if (bVar.s || TextUtils.isEmpty(bVar.k()) || TextUtils.isEmpty(null)) {
            return false;
        }
        try {
            Class.forName(bVar.k());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void a() {
        int c2 = this.d.c(this.b, g());
        if (c2 != 0) {
            q(1, null);
            d dVar = new d();
            o0.g.a.a.c.i(dVar, "Connection progress callbacks cannot be null.");
            this.i = dVar;
            Handler handler = this.e;
            handler.sendMessage(handler.obtainMessage(3, this.u.get(), c2, null));
            return;
        }
        b(new d());
    }

    public void b(c cVar) {
        o0.g.a.a.c.i(cVar, "Connection progress callbacks cannot be null.");
        this.i = cVar;
        q(2, null);
    }

    public abstract T c(IBinder iBinder);

    public void d() {
        this.u.incrementAndGet();
        synchronized (this.k) {
            int size = this.k.size();
            for (int i2 = 0; i2 < size; i2++) {
                g<?> gVar = this.k.get(i2);
                synchronized (gVar) {
                    gVar.a = null;
                }
            }
            this.k.clear();
        }
        synchronized (this.g) {
            this.h = null;
        }
        q(1, null);
    }

    public Account e() {
        return null;
    }

    public Bundle f() {
        return new Bundle();
    }

    public abstract int g();

    public void h(h hVar, Set<Scope> set) {
        Bundle f2 = f();
        e eVar = new e(this.p);
        eVar.i = this.b.getPackageName();
        eVar.l = f2;
        if (set != null) {
            eVar.k = (Scope[]) set.toArray(new Scope[set.size()]);
        }
        if (p()) {
            eVar.m = e() != null ? e() : new Account("<<default account>>", "com.google");
            if (hVar != null) {
                eVar.j = hVar.asBinder();
            }
        }
        o0.h.a.b.b.d[] dVarArr = v;
        eVar.n = dVarArr;
        eVar.o = dVarArr;
        try {
            synchronized (this.g) {
                k kVar = this.h;
                if (kVar != null) {
                    kVar.s(new h(this, this.u.get()), eVar);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            Handler handler = this.e;
            handler.sendMessage(handler.obtainMessage(6, this.u.get(), 1));
        } catch (SecurityException e3) {
            throw e3;
        } catch (RemoteException | RuntimeException e4) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e4);
            int i2 = this.u.get();
            Handler handler2 = this.e;
            handler2.sendMessage(handler2.obtainMessage(1, i2, -1, new j(8, null, null)));
        }
    }

    public Set<Scope> i() {
        return Collections.EMPTY_SET;
    }

    public final T j() {
        T t2;
        synchronized (this.f) {
            if (this.m == 5) {
                throw new DeadObjectException();
            } else if (m()) {
                o0.g.a.a.c.k(this.j != null, "Client is connected but service is null");
                t2 = this.j;
            } else {
                throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
            }
        }
        return t2;
    }

    public abstract String k();

    public abstract String l();

    public boolean m() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    public boolean n() {
        boolean z;
        synchronized (this.f) {
            int i2 = this.m;
            if (i2 != 2) {
                if (i2 != 3) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public void o(int i2, T t2) {
    }

    public boolean p() {
        return false;
    }

    public final void q(int i2, T t2) {
        u uVar;
        o0.g.a.a.c.a((i2 == 4) == (t2 != null));
        synchronized (this.f) {
            this.m = i2;
            this.j = t2;
            o(i2, t2);
            if (i2 == 1) {
                i iVar = this.l;
                if (iVar != null) {
                    f fVar = this.c;
                    String str = this.a.a;
                    String u2 = u();
                    Objects.requireNonNull(fVar);
                    fVar.c(new f.a(str, "com.google.android.gms", 129), iVar, u2);
                    this.l = null;
                }
            } else if (i2 == 2 || i2 == 3) {
                if (!(this.l == null || (uVar = this.a) == null)) {
                    String str2 = uVar.a;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                    sb.append("Calling connect() while still connected, missing disconnect() for ");
                    sb.append(str2);
                    sb.append(" on ");
                    sb.append("com.google.android.gms");
                    Log.e("GmsClient", sb.toString());
                    f fVar2 = this.c;
                    String str3 = this.a.a;
                    i iVar2 = this.l;
                    String u3 = u();
                    Objects.requireNonNull(fVar2);
                    fVar2.c(new f.a(str3, "com.google.android.gms", 129), iVar2, u3);
                    this.u.incrementAndGet();
                }
                this.l = new i(this.u.get());
                String l2 = l();
                this.a = new u("com.google.android.gms", l2, false);
                if (!this.c.b(new f.a(l2, "com.google.android.gms", 129), this.l, u())) {
                    String str4 = this.a.a;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 34 + "com.google.android.gms".length());
                    sb2.append("unable to connect to service: ");
                    sb2.append(str4);
                    sb2.append(" on ");
                    sb2.append("com.google.android.gms");
                    Log.e("GmsClient", sb2.toString());
                    int i3 = this.u.get();
                    Handler handler = this.e;
                    handler.sendMessage(handler.obtainMessage(7, i3, -1, new k(16)));
                }
            } else if (i2 == 4) {
                System.currentTimeMillis();
            }
        }
    }

    public final String u() {
        String str = this.q;
        return str == null ? this.b.getClass().getName() : str;
    }
}
