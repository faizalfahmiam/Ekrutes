package com.csdev.ekrutes;

import a1.a.a.a.a.d;
import a1.a.c.e;
import a1.a.c.k.b;
import a1.a.c.k.c;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import c1.a.a;
import com.csdev.ekrutes.data.local.LocalDb;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;
import s0.b.h.a1;

public final class App extends Application {
    @SuppressLint({"StaticFieldLeak"})
    public static Context f;
    @SuppressLint({"StaticFieldLeak"})
    public static App g;

    public static final class a extends j implements l<e, t> {
        public final /* synthetic */ App g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(App app) {
            super(1);
            this.g = app;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(e eVar) {
            e eVar2 = eVar;
            if (eVar2 != null) {
                App app = this.g;
                if (app != null) {
                    c cVar = eVar2.a.b;
                    b bVar = b.INFO;
                    if (cVar.e(bVar)) {
                        eVar2.a.b.d("[init] declare Android Context");
                    }
                    int i = 0;
                    eVar2.a.b(m0.k.a.a.c2(n0.a.a.a.u0.m.o1.c.Z(false, false, new a1.a.a.a.a.b(app), 3)));
                    eVar2.a.b(m0.k.a.a.c2(n0.a.a.a.u0.m.o1.c.Z(false, false, new d(app), 3)));
                    List<a1.a.c.l.a> list = m0.a.a.a.a.h;
                    if (list != null) {
                        if (eVar2.a.b.e(bVar)) {
                            double Y = n0.a.a.a.u0.m.o1.c.Y(new a1.a.c.c(eVar2, list));
                            Collection<a1.a.c.p.b> values = eVar2.a.a.a.values();
                            ArrayList arrayList = new ArrayList(m0.k.a.a.A(values, 10));
                            Iterator<T> it = values.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(it.next().c.size()));
                            }
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                i += ((Number) it2.next()).intValue();
                            }
                            c cVar2 = eVar2.a.b;
                            cVar2.d("loaded " + i + " definitions - " + Y + " ms");
                        } else {
                            eVar2.a.b(list);
                        }
                        if (eVar2.a.b.e(bVar)) {
                            double Y2 = n0.a.a.a.u0.m.o1.c.Y(new a1.a.c.d(eVar2));
                            c cVar3 = eVar2.a.b;
                            cVar3.d("create context - " + Y2 + " ms");
                        } else {
                            eVar2.a.a.a();
                        }
                        return t.a;
                    }
                    i.f("modules");
                    throw null;
                }
                i.f("androidContext");
                throw null;
            }
            i.f("$receiver");
            throw null;
        }
    }

    public static final SharedPreferences a() {
        App app = g;
        if (app != null) {
            SharedPreferences sharedPreferences = app.getSharedPreferences("myUserPref", 0);
            i.b(sharedPreferences, "getInstance!!.getSharedP…f\", Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
        i.e();
        throw null;
    }

    public void onCreate() {
        super.onCreate();
        f = this;
        g = this;
        LocalDb.a aVar = LocalDb.h;
        if (LocalDb.g == null) {
            synchronized (aVar) {
                s0.u.c a2 = s0.h.b.c.t(getApplicationContext(), LocalDb.class, "ekrutes_db").a();
                i.b(a2, "Room.databaseBuilder(\n  …                ).build()");
                LocalDb.g = (LocalDb) a2;
            }
        }
        a.b bVar = new a.b();
        a.c[] cVarArr = c1.a.a.a;
        if (bVar != c1.a.a.d) {
            List<a.c> list = c1.a.a.b;
            synchronized (list) {
                list.add(bVar);
                c1.a.a.c = (a.c[]) list.toArray(new a.c[list.size()]);
            }
            a aVar2 = new a(this);
            a1.a.c.g.a aVar3 = new a1.a.c.g.a();
            if (aVar3 != null) {
                synchronized (a1.a.c.g.c.b) {
                    if (a1.a.c.g.c.a == null) {
                        a1.a.c.g.c.a = aVar3;
                    } else {
                        throw new IllegalStateException("A KoinContext is already started".toString());
                    }
                }
                e eVar = new e(null);
                a1.a.c.o.b bVar2 = eVar.a.a;
                Objects.requireNonNull(bVar2);
                a1.a.c.p.b bVar3 = a1.a.c.p.b.e;
                a1.a.c.n.b bVar4 = a1.a.c.p.b.d;
                bVar2.a.put(bVar4.a, new a1.a.c.p.b(bVar4, true, new HashSet()));
                a1.a.c.g.b bVar5 = a1.a.c.g.c.a;
                if (bVar5 != null) {
                    bVar5.a(eVar);
                    aVar2.i(eVar);
                    if (eVar.a.b.e(b.DEBUG)) {
                        double Y = n0.a.a.a.u0.m.o1.c.Y(new a1.a.c.b(eVar));
                        c cVar = eVar.a.b;
                        cVar.a("instances started in " + Y + " ms");
                    } else {
                        eVar.a.a();
                    }
                    s0.e.c<WeakReference<s0.b.c.j>> cVar2 = s0.b.c.j.f;
                    a1.a = true;
                    return;
                }
                throw new IllegalStateException("No Koin Context configured. Please use startKoin or koinApplication DSL. ".toString());
            }
            i.f("koinContext");
            throw null;
        }
        throw new IllegalArgumentException("Cannot plant Timber into itself.");
    }
}
