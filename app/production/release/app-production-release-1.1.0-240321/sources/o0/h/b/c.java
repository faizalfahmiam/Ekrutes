package o0.h.b;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.UserManager;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.concurrent.GuardedBy;
import o0.h.a.b.b.l.c.a;
import o0.h.a.b.b.m.l;
import o0.h.a.b.b.p.f;
import o0.h.b.g.k;
import o0.h.b.g.r;
import o0.h.b.g.s;
import o0.h.b.g.t;

public class c {
    public static final Object i = new Object();
    public static final Executor j = new d(null);
    @GuardedBy("LOCK")
    public static final Map<String, c> k = new u0.e.a();
    public final Context a;
    public final String b;
    public final e c;
    public final k d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();
    public final t<o0.h.b.p.a> g;
    public final List<b> h = new CopyOnWriteArrayList();

    public interface b {
        void a(boolean z);
    }

    @TargetApi(14)
    /* renamed from: o0.h.b.c$c  reason: collision with other inner class name */
    public static class C0086c implements a.AbstractC0073a {
        public static AtomicReference<C0086c> a = new AtomicReference<>();

        @Override // o0.h.a.b.b.l.c.a.AbstractC0073a
        public void a(boolean z) {
            Object obj = c.i;
            synchronized (c.i) {
                Iterator it = new ArrayList(c.k.values()).iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (cVar.e.get()) {
                        Log.d("FirebaseApp", "Notifying background state change listeners.");
                        for (b bVar : cVar.h) {
                            bVar.a(z);
                        }
                    }
                }
            }
        }
    }

    public static class d implements Executor {
        public static final Handler a = new Handler(Looper.getMainLooper());

        public d(a aVar) {
        }

        public void execute(Runnable runnable) {
            a.post(runnable);
        }
    }

    @TargetApi(24)
    public static class e extends BroadcastReceiver {
        public static AtomicReference<e> b = new AtomicReference<>();
        public final Context a;

        public e(Context context) {
            this.a = context;
        }

        public void onReceive(Context context, Intent intent) {
            Object obj = c.i;
            synchronized (c.i) {
                for (c cVar : c.k.values()) {
                    cVar.d();
                }
            }
            this.a.unregisterReceiver(this);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0173  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(android.content.Context r13, java.lang.String r14, o0.h.b.e r15) {
        /*
        // Method dump skipped, instructions count: 453
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.c.<init>(android.content.Context, java.lang.String, o0.h.b.e):void");
    }

    public static c b() {
        c cVar;
        synchronized (i) {
            cVar = k.get("[DEFAULT]");
            if (cVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + f.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return cVar;
    }

    public static c e(Context context, e eVar) {
        c cVar;
        AtomicReference<C0086c> atomicReference = C0086c.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            if (C0086c.a.get() == null) {
                C0086c cVar2 = new C0086c();
                if (C0086c.a.compareAndSet(null, cVar2)) {
                    o0.h.a.b.b.l.c.a.a(application);
                    o0.h.a.b.b.l.c.a aVar = o0.h.a.b.b.l.c.a.j;
                    Objects.requireNonNull(aVar);
                    synchronized (aVar) {
                        aVar.h.add(cVar2);
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (i) {
            Map<String, c> map = k;
            o0.g.a.a.c.k(!map.containsKey("[DEFAULT]"), "FirebaseApp name [DEFAULT] already exists!");
            o0.g.a.a.c.i(context, "Application context cannot be null.");
            cVar = new c(context, "[DEFAULT]", eVar);
            map.put("[DEFAULT]", cVar);
        }
        cVar.d();
        return cVar;
    }

    public final void a() {
        o0.g.a.a.c.k(!this.f.get(), "FirebaseApp was deleted");
    }

    public String c() {
        String str;
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        String str2 = null;
        if (bytes == null) {
            str = null;
        } else {
            str = Base64.encodeToString(bytes, 11);
        }
        sb.append(str);
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        if (bytes2 != null) {
            str2 = Base64.encodeToString(bytes2, 11);
        }
        sb.append(str2);
        return sb.toString();
    }

    public final void d() {
        Queue<o0.h.b.k.a<?>> queue;
        Set<Map.Entry<o0.h.b.k.b<Object>, Executor>> emptySet;
        if (!(Build.VERSION.SDK_INT >= 24 ? ((UserManager) this.a.getSystemService(UserManager.class)).isUserUnlocked() : true)) {
            Context context = this.a;
            if (e.b.get() == null) {
                e eVar = new e(context);
                if (e.b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                    return;
                }
                return;
            }
            return;
        }
        k kVar = this.d;
        boolean g2 = g();
        for (Map.Entry<o0.h.b.g.d<?>, t<?>> entry : kVar.a.entrySet()) {
            t<?> value = entry.getValue();
            int i2 = entry.getKey().c;
            boolean z = false;
            if (!(i2 == 1)) {
                if (i2 == 2) {
                    z = true;
                }
                if (z) {
                    if (!g2) {
                    }
                }
            }
            value.get();
        }
        s sVar = kVar.d;
        synchronized (sVar) {
            queue = sVar.b;
            if (queue != null) {
                sVar.b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (o0.h.b.k.a<?> aVar : queue) {
                Objects.requireNonNull(aVar);
                synchronized (sVar) {
                    Queue<o0.h.b.k.a<?>> queue2 = sVar.b;
                    if (queue2 != null) {
                        queue2.add(aVar);
                    } else {
                        synchronized (sVar) {
                            ConcurrentHashMap<o0.h.b.k.b<Object>, Executor> concurrentHashMap = sVar.a.get(null);
                            emptySet = concurrentHashMap == null ? Collections.emptySet() : concurrentHashMap.entrySet();
                        }
                        for (Map.Entry<o0.h.b.k.b<Object>, Executor> entry2 : emptySet) {
                            entry2.getValue().execute(new r(entry2, aVar));
                        }
                    }
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        String str = this.b;
        c cVar = (c) obj;
        cVar.a();
        return str.equals(cVar.b);
    }

    public boolean f() {
        a();
        return this.g.get().d.get();
    }

    public boolean g() {
        a();
        return "[DEFAULT]".equals(this.b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        l lVar = new l(this, null);
        lVar.a("name", this.b);
        lVar.a("options", this.c);
        return lVar.toString();
    }
}
