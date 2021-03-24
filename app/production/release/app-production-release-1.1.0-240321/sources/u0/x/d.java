package u0.x;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.f.a;
import u0.h.j.l;
import u0.l.b.k0;
import u0.x.i;
import u0.x.m;

@SuppressLint({"RestrictedApi"})
public class d extends k0 {

    public class a extends i.c {
        public a(d dVar, Rect rect) {
        }
    }

    public class b implements i.d {
        public final /* synthetic */ View a;
        public final /* synthetic */ ArrayList b;

        public b(d dVar, View view, ArrayList arrayList) {
            this.a = view;
            this.b = arrayList;
        }

        @Override // u0.x.i.d
        public void a(i iVar) {
            iVar.C(this);
            iVar.b(this);
        }

        @Override // u0.x.i.d
        public void b(i iVar) {
        }

        @Override // u0.x.i.d
        public void c(i iVar) {
        }

        @Override // u0.x.i.d
        public void d(i iVar) {
        }

        @Override // u0.x.i.d
        public void e(i iVar) {
            iVar.C(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }
    }

    public class c extends l {
        public final /* synthetic */ Object a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ Object c;
        public final /* synthetic */ ArrayList d;
        public final /* synthetic */ Object e;
        public final /* synthetic */ ArrayList f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // u0.x.l, u0.x.i.d
        public void a(i iVar) {
            Object obj = this.a;
            if (obj != null) {
                d.this.n(obj, this.b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                d.this.n(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                d.this.n(obj3, this.f, null);
            }
        }

        @Override // u0.x.i.d
        public void e(i iVar) {
            iVar.C(this);
        }
    }

    /* renamed from: u0.x.d$d  reason: collision with other inner class name */
    public class C0252d implements a.AbstractC0228a {
        public final /* synthetic */ i a;

        public C0252d(d dVar, i iVar) {
            this.a = iVar;
        }

        @Override // u0.h.f.a.AbstractC0228a
        public void a() {
            this.a.cancel();
        }
    }

    public class e implements i.d {
        public final /* synthetic */ Runnable a;

        public e(d dVar, Runnable runnable) {
            this.a = runnable;
        }

        @Override // u0.x.i.d
        public void a(i iVar) {
        }

        @Override // u0.x.i.d
        public void b(i iVar) {
        }

        @Override // u0.x.i.d
        public void c(i iVar) {
        }

        @Override // u0.x.i.d
        public void d(i iVar) {
        }

        @Override // u0.x.i.d
        public void e(i iVar) {
            this.a.run();
        }
    }

    public class f extends i.c {
        public f(d dVar, Rect rect) {
        }
    }

    public static boolean w(i iVar) {
        return !k0.k(iVar.j) || !k0.k(null) || !k0.k(null);
    }

    @Override // u0.l.b.k0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((i) obj).c(view);
        }
    }

    @Override // u0.l.b.k0
    public void b(Object obj, ArrayList<View> arrayList) {
        i iVar = (i) obj;
        if (iVar != null) {
            int i = 0;
            if (iVar instanceof o) {
                o oVar = (o) iVar;
                int size = oVar.C.size();
                while (i < size) {
                    b(oVar.R(i), arrayList);
                    i++;
                }
            } else if (!w(iVar) && k0.k(iVar.k)) {
                int size2 = arrayList.size();
                while (i < size2) {
                    iVar.c(arrayList.get(i));
                    i++;
                }
            }
        }
    }

    @Override // u0.l.b.k0
    public void c(ViewGroup viewGroup, Object obj) {
        i iVar = (i) obj;
        if (!m.c.contains(viewGroup)) {
            AtomicInteger atomicInteger = l.a;
            if (viewGroup.isLaidOut()) {
                m.c.add(viewGroup);
                i p = iVar.clone();
                ArrayList<i> orDefault = m.a().getOrDefault(viewGroup, null);
                if (orDefault != null && orDefault.size() > 0) {
                    Iterator<i> it = orDefault.iterator();
                    while (it.hasNext()) {
                        it.next().B(viewGroup);
                    }
                }
                if (p != null) {
                    p.n(viewGroup, true);
                }
                if (((h) viewGroup.getTag(R.id.transition_current_scene)) == null) {
                    viewGroup.setTag(R.id.transition_current_scene, null);
                    if (p != null) {
                        m.a aVar = new m.a(p, viewGroup);
                        viewGroup.addOnAttachStateChangeListener(aVar);
                        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
                        return;
                    }
                    return;
                }
                throw null;
            }
        }
    }

    @Override // u0.l.b.k0
    public boolean e(Object obj) {
        return obj instanceof i;
    }

    @Override // u0.l.b.k0
    public Object g(Object obj) {
        if (obj != null) {
            return ((i) obj).clone();
        }
        return null;
    }

    @Override // u0.l.b.k0
    public Object l(Object obj, Object obj2, Object obj3) {
        o oVar = new o();
        if (obj != null) {
            oVar.Q((i) obj);
        }
        if (obj2 != null) {
            oVar.Q((i) obj2);
        }
        if (obj3 != null) {
            oVar.Q((i) obj3);
        }
        return oVar;
    }

    @Override // u0.l.b.k0
    public void m(Object obj, View view) {
        if (obj != null) {
            ((i) obj).E(view);
        }
    }

    @Override // u0.l.b.k0
    public void n(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        i iVar = (i) obj;
        int i = 0;
        if (iVar instanceof o) {
            o oVar = (o) iVar;
            int size = oVar.C.size();
            while (i < size) {
                n(oVar.R(i), arrayList, arrayList2);
                i++;
            }
        } else if (!w(iVar)) {
            ArrayList<View> arrayList3 = iVar.k;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    iVar.c(arrayList2.get(i));
                    i++;
                }
                int size3 = arrayList.size();
                while (true) {
                    size3--;
                    if (size3 >= 0) {
                        iVar.E(arrayList.get(size3));
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // u0.l.b.k0
    public void o(Object obj, View view, ArrayList<View> arrayList) {
        ((i) obj).b(new b(this, view, arrayList));
    }

    @Override // u0.l.b.k0
    public void p(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((i) obj).b(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // u0.l.b.k0
    public void q(Object obj, Rect rect) {
        if (obj != null) {
            ((i) obj).I(new f(this, rect));
        }
    }

    @Override // u0.l.b.k0
    public void r(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            j(view, rect);
            ((i) obj).I(new a(this, rect));
        }
    }

    @Override // u0.l.b.k0
    public void s(Fragment fragment, Object obj, u0.h.f.a aVar, Runnable runnable) {
        i iVar = (i) obj;
        aVar.a(new C0252d(this, iVar));
        iVar.b(new e(this, runnable));
    }

    @Override // u0.l.b.k0
    public void t(Object obj, View view, ArrayList<View> arrayList) {
        o oVar = (o) obj;
        ArrayList<View> arrayList2 = oVar.k;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k0.d(arrayList2, arrayList.get(i));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(oVar, arrayList);
    }

    @Override // u0.l.b.k0
    public void u(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        o oVar = (o) obj;
        if (oVar != null) {
            oVar.k.clear();
            oVar.k.addAll(arrayList2);
            n(oVar, arrayList, arrayList2);
        }
    }

    @Override // u0.l.b.k0
    public Object v(Object obj) {
        if (obj == null) {
            return null;
        }
        o oVar = new o();
        oVar.Q((i) obj);
        return oVar;
    }
}
