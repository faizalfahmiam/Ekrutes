package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import u0.h.b.p;
import u0.o.e;
import u0.o.h;
import u0.o.i;
import u0.o.j;
import u0.o.x;
import u0.s.e;
import u0.s.g;
import u0.s.j;
import u0.s.k;
import u0.s.l;
import u0.s.n;
import u0.s.q;
import u0.s.r;

public class NavController {
    public final Context a;
    public Activity b;
    public n c;
    public k d;
    public Bundle e;
    public Parcelable[] f;
    public boolean g;
    public final Deque<e> h = new ArrayDeque();
    public j i;
    public g j;
    public r k = new r();
    public final CopyOnWriteArrayList<b> l = new CopyOnWriteArrayList<>();
    public final i m = new h() {
        /* class androidx.navigation.NavController.AnonymousClass1 */

        @Override // u0.o.h
        public void d(j jVar, e.a aVar) {
            e.b bVar;
            NavController navController = NavController.this;
            if (navController.d != null) {
                for (u0.s.e eVar : navController.h) {
                    Objects.requireNonNull(eVar);
                    int ordinal = aVar.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal == 2) {
                                bVar = e.b.RESUMED;
                            } else if (ordinal != 3) {
                                if (ordinal != 4) {
                                    if (ordinal == 5) {
                                        bVar = e.b.DESTROYED;
                                    } else {
                                        throw new IllegalArgumentException("Unexpected event value " + aVar);
                                    }
                                }
                            }
                            eVar.k = bVar;
                            eVar.b();
                        }
                        bVar = e.b.STARTED;
                        eVar.k = bVar;
                        eVar.b();
                    }
                    bVar = e.b.CREATED;
                    eVar.k = bVar;
                    eVar.b();
                }
            }
        }
    };
    public final u0.a.b n = new a(false);
    public boolean o = true;

    public class a extends u0.a.b {
        public a(boolean z) {
            super(z);
        }

        @Override // u0.a.b
        public void a() {
            NavController.this.h();
        }
    }

    public interface b {
        void a(NavController navController, u0.s.j jVar, Bundle bundle);
    }

    public NavController(Context context) {
        this.a = context;
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            } else if (context instanceof Activity) {
                this.b = (Activity) context;
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        r rVar = this.k;
        rVar.a(new l(rVar));
        this.k.a(new u0.s.a(this.a));
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x000d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a() {
        /*
        // Method dump skipped, instructions count: 246
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.a():boolean");
    }

    public u0.s.j b(int i2) {
        u0.s.j jVar;
        k kVar;
        k kVar2 = this.d;
        if (kVar2 == null) {
            return null;
        }
        if (kVar2.h == i2) {
            return kVar2;
        }
        if (this.h.isEmpty()) {
            jVar = this.d;
        } else {
            jVar = this.h.getLast().f;
        }
        if (jVar instanceof k) {
            kVar = (k) jVar;
        } else {
            kVar = jVar.g;
        }
        return kVar.t(i2, true);
    }

    public u0.s.j c() {
        u0.s.e last = this.h.isEmpty() ? null : this.h.getLast();
        if (last != null) {
            return last.f;
        }
        return null;
    }

    public final int d() {
        int i2 = 0;
        for (u0.s.e eVar : this.h) {
            if (!(eVar.f instanceof k)) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(int r9) {
        /*
        // Method dump skipped, instructions count: 171
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.e(int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027 A[LOOP:0: B:10:0x0027->B:15:0x004d, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(u0.s.j r11, android.os.Bundle r12, u0.s.o r13, u0.s.q.a r14) {
        /*
        // Method dump skipped, instructions count: 206
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.f(u0.s.j, android.os.Bundle, u0.s.o, u0.s.q$a):void");
    }

    public boolean g() {
        int i2;
        k kVar;
        int i3;
        int i4;
        Intent intent;
        if (d() != 1) {
            return h();
        }
        k kVar2 = c();
        do {
            i2 = kVar2.h;
            kVar = kVar2.g;
            if (kVar == null) {
                return false;
            }
            i4 = kVar.o;
            kVar2 = kVar;
        } while (i4 == i2);
        Bundle bundle = new Bundle();
        Activity activity = this.b;
        if (!(activity == null || activity.getIntent() == null || this.b.getIntent().getData() == null)) {
            bundle.putParcelable("android-support-nav:controller:deepLinkIntent", this.b.getIntent());
            j.a j2 = this.d.j(new u0.s.i(this.b.getIntent()));
            if (j2 != null) {
                bundle.putAll(j2.g);
            }
        }
        Context context = this.a;
        if (context instanceof Activity) {
            intent = new Intent(context, context.getClass());
        } else {
            intent = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (intent == null) {
                intent = new Intent();
            }
        }
        intent.addFlags(268468224);
        k kVar3 = this.d;
        if (kVar3 != null) {
            int i5 = kVar.h;
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(kVar3);
            u0.s.j jVar = null;
            while (!arrayDeque.isEmpty() && jVar == null) {
                u0.s.j jVar2 = (u0.s.j) arrayDeque.poll();
                if (jVar2.h == i5) {
                    jVar = jVar2;
                } else if (jVar2 instanceof k) {
                    k.a aVar = new k.a();
                    while (aVar.hasNext()) {
                        arrayDeque.add((u0.s.j) aVar.next());
                    }
                }
            }
            if (jVar != null) {
                intent.putExtra("android-support-nav:controller:deepLinkIds", jVar.g());
                intent.putExtra("android-support-nav:controller:deepLinkExtras", bundle);
                if (intent.getIntArrayExtra("android-support-nav:controller:deepLinkIds") != null) {
                    p pVar = new p(context);
                    pVar.f(new Intent(intent));
                    for (i3 = 0; i3 < pVar.f.size(); i3++) {
                        pVar.f.get(i3).putExtra("android-support-nav:controller:deepLinkIntent", intent);
                    }
                    pVar.h();
                    Activity activity2 = this.b;
                    if (activity2 != null) {
                        activity2.finish();
                    }
                    return true;
                }
                throw new IllegalStateException("You must call setDestination() before constructing the deep link");
            }
            String i6 = u0.s.j.i(context, i5);
            throw new IllegalArgumentException("Navigation destination " + i6 + " cannot be found in the navigation graph " + kVar3);
        }
        throw new IllegalStateException("You must call setGraph() before calling getGraph()");
    }

    public boolean h() {
        if (!this.h.isEmpty() && i(c().h, true) && a()) {
            return true;
        }
        return false;
    }

    public boolean i(int i2, boolean z) {
        boolean z2;
        x remove;
        boolean z3 = false;
        if (this.h.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<u0.s.e> descendingIterator = this.h.descendingIterator();
        while (true) {
            if (!descendingIterator.hasNext()) {
                z2 = false;
                break;
            }
            u0.s.j jVar = descendingIterator.next().f;
            q c2 = this.k.c(jVar.f);
            if (z || jVar.h != i2) {
                arrayList.add(c2);
            }
            if (jVar.h == i2) {
                z2 = true;
                break;
            }
        }
        if (!z2) {
            String i3 = u0.s.j.i(this.a, i2);
            Log.i("NavController", "Ignoring popBackStack to destination " + i3 + " as it was not found on the current back stack");
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext() && ((q) it.next()).e()) {
            u0.s.e removeLast = this.h.removeLast();
            removeLast.l = e.b.DESTROYED;
            removeLast.b();
            g gVar = this.j;
            if (!(gVar == null || (remove = gVar.c.remove(removeLast.j)) == null)) {
                remove.a();
            }
            z3 = true;
        }
        k();
        return z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:122:0x0279, code lost:
        if (r1 == false) goto L_0x027c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j(int r19, android.os.Bundle r20) {
        /*
        // Method dump skipped, instructions count: 651
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavController.j(int, android.os.Bundle):void");
    }

    public final void k() {
        u0.a.b bVar = this.n;
        boolean z = true;
        if (!this.o || d() <= 1) {
            z = false;
        }
        bVar.a = z;
    }
}
