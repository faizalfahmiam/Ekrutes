package o0.h.a.b.b.l.c;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
import o0.g.a.a.c;
import o0.h.a.b.b.d;
import o0.h.a.b.b.e;
import o0.h.a.b.b.i;
import o0.h.a.b.b.m.g;
import o0.h.a.b.b.m.l;

public class b implements Handler.Callback {
    public static final Status j = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status k = new Status(4, "The user must be signed in to make this API call.");
    public static final Object l = new Object();
    @GuardedBy("lock")
    public static b m;
    public long a = 10000;
    public final Context b;
    public final e c;
    public final g d;
    public final AtomicInteger e;
    public final Map<k<?>, a<?>> f;
    @GuardedBy("lock")
    public final Set<k<?>> g;
    public final Set<k<?>> h;
    public final Handler i;

    public class a<O> {
        public final Queue<g> a;
        public boolean b;
        public final List<C0074b> c;
        public o0.h.a.b.b.b d;
        public final /* synthetic */ b e;

        public final void a() {
            c.c(this.e.i);
            throw null;
        }

        public final void b() {
            c.c(this.e.i);
            this.d = null;
        }

        public final void c() {
            if (this.b) {
                this.e.i.removeMessages(11, null);
                this.e.i.removeMessages(9, null);
                this.b = false;
            }
        }

        public final void d(Status status) {
            c.c(this.e.i);
            for (g gVar : this.a) {
                gVar.a(status);
            }
            this.a.clear();
        }
    }

    /* renamed from: o0.h.a.b.b.l.c.b$b  reason: collision with other inner class name */
    public static class C0074b {
        public final k<?> a;
        public final d b;

        public final boolean equals(Object obj) {
            if (obj != null && (obj instanceof C0074b)) {
                C0074b bVar = (C0074b) obj;
                return c.u(this.a, bVar.a) && c.u(this.b, bVar.b);
            }
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.a, this.b});
        }

        public final String toString() {
            l lVar = new l(this, null);
            lVar.a("key", this.a);
            lVar.a("feature", this.b);
            return lVar.toString();
        }
    }

    public b(Context context, Looper looper, e eVar) {
        new AtomicInteger(1);
        this.e = new AtomicInteger(0);
        this.f = new ConcurrentHashMap(5, 0.75f, 1);
        this.g = new u0.e.c(0);
        this.h = new u0.e.c(0);
        this.b = context;
        o0.h.a.b.e.b.a aVar = new o0.h.a.b.e.b.a(looper, this);
        this.i = aVar;
        this.c = eVar;
        this.d = new g(eVar);
        aVar.sendMessage(aVar.obtainMessage(6));
    }

    public final void a(o0.h.a.b.b.l.a<?> aVar) {
        Objects.requireNonNull(aVar);
        if (this.f.get(null) == null) {
            new LinkedList();
            new HashSet();
            new HashMap();
            new ArrayList();
            this.i.getLooper();
            Objects.requireNonNull(aVar);
            new u0.e.c(0).addAll(Collections.emptySet());
            throw null;
        }
        throw null;
    }

    public final boolean b(o0.h.a.b.b.b bVar, int i2) {
        PendingIntent pendingIntent;
        e eVar = this.c;
        Context context = this.b;
        Objects.requireNonNull(eVar);
        int i3 = bVar.g;
        if ((i3 == 0 || bVar.h == null) ? false : true) {
            pendingIntent = bVar.h;
        } else {
            Intent a2 = eVar.a(context, i3, null);
            pendingIntent = a2 == null ? null : PendingIntent.getActivity(context, 0, a2, 134217728);
        }
        if (pendingIntent == null) {
            return false;
        }
        int i4 = bVar.g;
        int i5 = GoogleApiActivity.g;
        Intent intent = new Intent(context, GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntent);
        intent.putExtra("failing_client_id", i2);
        intent.putExtra("notify_manager", true);
        eVar.e(context, i4, PendingIntent.getActivity(context, 0, intent, 134217728));
        return true;
    }

    public boolean handleMessage(Message message) {
        d[] c2;
        int i2 = message.what;
        int i3 = 0;
        a<?> aVar = null;
        long j2 = 300000;
        switch (i2) {
            case 1:
                if (((Boolean) message.obj).booleanValue()) {
                    j2 = 10000;
                }
                this.a = j2;
                this.i.removeMessages(12);
                for (k<?> kVar : this.f.keySet()) {
                    Handler handler = this.i;
                    handler.sendMessageDelayed(handler.obtainMessage(12, kVar), this.a);
                }
                break;
            case 2:
                Objects.requireNonNull((l) message.obj);
                throw null;
            case 3:
                Iterator<a<?>> it = this.f.values().iterator();
                if (it.hasNext()) {
                    a<?> next = it.next();
                    next.b();
                    next.a();
                    throw null;
                }
                break;
            case 4:
            case 8:
            case 13:
                Objects.requireNonNull((i) message.obj);
                throw null;
            case 5:
                int i4 = message.arg1;
                o0.h.a.b.b.b bVar = (o0.h.a.b.b.b) message.obj;
                Iterator<a<?>> it2 = this.f.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        a<?> next2 = it2.next();
                        Objects.requireNonNull(next2);
                        if (i4 == 0) {
                            aVar = next2;
                        }
                    }
                }
                if (aVar != null) {
                    e eVar = this.c;
                    int i5 = bVar.g;
                    Objects.requireNonNull(eVar);
                    boolean z = i.a;
                    String h2 = o0.h.a.b.b.b.h(i5);
                    String str = bVar.i;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(h2).length() + 69);
                    sb.append("Error resolution was canceled by the user, original error message: ");
                    sb.append(h2);
                    sb.append(": ");
                    sb.append(str);
                    aVar.d(new Status(17, sb.toString()));
                    break;
                } else {
                    StringBuilder sb2 = new StringBuilder(76);
                    sb2.append("Could not find API instance ");
                    sb2.append(i4);
                    sb2.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb2.toString(), new Exception());
                    break;
                }
            case 6:
                if (this.b.getApplicationContext() instanceof Application) {
                    a.a((Application) this.b.getApplicationContext());
                    a aVar2 = a.j;
                    h hVar = new h(this);
                    Objects.requireNonNull(aVar2);
                    synchronized (aVar2) {
                        aVar2.h.add(hVar);
                    }
                    if (!aVar2.g.get()) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!aVar2.g.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            aVar2.f.set(true);
                        }
                    }
                    if (!aVar2.f.get()) {
                        this.a = 300000;
                        break;
                    }
                }
                break;
            case 7:
                a((o0.h.a.b.b.l.a) message.obj);
                throw null;
            case 9:
                if (this.f.containsKey(message.obj)) {
                    a<?> aVar3 = this.f.get(message.obj);
                    c.c(aVar3.e.i);
                    if (aVar3.b) {
                        aVar3.a();
                        throw null;
                    }
                }
                break;
            case 10:
                Iterator<k<?>> it3 = this.h.iterator();
                if (!it3.hasNext()) {
                    this.h.clear();
                    break;
                } else {
                    a<?> remove = this.f.remove(it3.next());
                    c.c(remove.e.i);
                    remove.d(j);
                    throw null;
                }
            case 11:
                if (this.f.containsKey(message.obj)) {
                    a<?> aVar4 = this.f.get(message.obj);
                    c.c(aVar4.e.i);
                    if (aVar4.b) {
                        aVar4.c();
                        b bVar2 = aVar4.e;
                        aVar4.d(bVar2.c.b(bVar2.b) == 18 ? new Status(8, "Connection timed out while waiting for Google Play services update to complete.") : new Status(8, "API failed to connect while resuming due to an unknown error."));
                        throw null;
                    }
                }
                break;
            case 12:
                if (this.f.containsKey(message.obj)) {
                    c.c(this.f.get(message.obj).e.i);
                    throw null;
                }
                break;
            case 14:
                Objects.requireNonNull((f) message.obj);
                if (!this.f.containsKey(null)) {
                    throw null;
                }
                c.c(this.f.get(null).e.i);
                throw null;
            case 15:
                C0074b bVar3 = (C0074b) message.obj;
                if (this.f.containsKey(bVar3.a)) {
                    a<?> aVar5 = this.f.get(bVar3.a);
                    if (aVar5.c.contains(bVar3) && !aVar5.b) {
                        throw null;
                    }
                }
                break;
            case 16:
                C0074b bVar4 = (C0074b) message.obj;
                if (this.f.containsKey(bVar4.a)) {
                    a<?> aVar6 = this.f.get(bVar4.a);
                    if (aVar6.c.remove(bVar4)) {
                        aVar6.e.i.removeMessages(15, bVar4);
                        aVar6.e.i.removeMessages(16, bVar4);
                        d dVar = bVar4.b;
                        ArrayList arrayList = new ArrayList(aVar6.a.size());
                        for (g gVar : aVar6.a) {
                            if ((gVar instanceof j) && (c2 = ((j) gVar).c(aVar6)) != null) {
                                int length = c2.length;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= length) {
                                        i6 = -1;
                                    } else if (!c.u(c2[i6], dVar)) {
                                        i6++;
                                    }
                                }
                                if (i6 >= 0) {
                                    arrayList.add(gVar);
                                }
                            }
                        }
                        int size = arrayList.size();
                        while (i3 < size) {
                            Object obj = arrayList.get(i3);
                            i3++;
                            g gVar2 = (g) obj;
                            aVar6.a.remove(gVar2);
                            gVar2.b(new o0.h.a.b.b.l.b(dVar));
                        }
                        break;
                    }
                }
                break;
            default:
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i2);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
        return true;
    }
}
