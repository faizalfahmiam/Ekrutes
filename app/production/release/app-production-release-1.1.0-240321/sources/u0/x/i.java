package u0.x;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import u0.e.e;
import u0.h.j.l;

public abstract class i implements Cloneable {
    public static final e A = new a();
    public static ThreadLocal<u0.e.a<Animator, b>> B = new ThreadLocal<>();
    public static final int[] z = {2, 1, 3, 4};
    public String f = getClass().getName();
    public long g = -1;
    public long h = -1;
    public TimeInterpolator i = null;
    public ArrayList<Integer> j = new ArrayList<>();
    public ArrayList<View> k = new ArrayList<>();
    public r l = new r();
    public r m = new r();
    public o n = null;
    public int[] o = z;
    public ArrayList<q> p;
    public ArrayList<q> q;
    public ArrayList<Animator> r = new ArrayList<>();
    public int s = 0;
    public boolean t = false;
    public boolean u = false;
    public ArrayList<d> v = null;
    public ArrayList<Animator> w = new ArrayList<>();
    public c x;
    public e y = A;

    public static class a extends e {
        @Override // u0.x.e
        public Path a(float f, float f2, float f3, float f4) {
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f3, f4);
            return path;
        }
    }

    public static class b {
        public View a;
        public String b;
        public q c;
        public d0 d;
        public i e;

        public b(View view, String str, i iVar, d0 d0Var, q qVar) {
            this.a = view;
            this.b = str;
            this.c = qVar;
            this.d = d0Var;
            this.e = iVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a(i iVar);

        void b(i iVar);

        void c(i iVar);

        void d(i iVar);

        void e(i iVar);
    }

    public static boolean A(q qVar, q qVar2, String str) {
        Object obj = qVar.a.get(str);
        Object obj2 = qVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    public static void d(r rVar, View view, q qVar) {
        rVar.a.put(view, qVar);
        int id = view.getId();
        if (id >= 0) {
            if (rVar.b.indexOfKey(id) >= 0) {
                rVar.b.put(id, null);
            } else {
                rVar.b.put(id, view);
            }
        }
        AtomicInteger atomicInteger = l.a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (rVar.d.e(transitionName) >= 0) {
                rVar.d.put(transitionName, null);
            } else {
                rVar.d.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                e<View> eVar = rVar.c;
                if (eVar.f) {
                    eVar.j();
                }
                if (u0.e.d.b(eVar.g, eVar.i, itemIdAtPosition) >= 0) {
                    View k2 = rVar.c.k(itemIdAtPosition);
                    if (k2 != null) {
                        k2.setHasTransientState(false);
                        rVar.c.p(itemIdAtPosition, null);
                        return;
                    }
                    return;
                }
                view.setHasTransientState(true);
                rVar.c.p(itemIdAtPosition, view);
            }
        }
    }

    public static u0.e.a<Animator, b> v() {
        u0.e.a<Animator, b> aVar = B.get();
        if (aVar != null) {
            return aVar;
        }
        u0.e.a<Animator, b> aVar2 = new u0.e.a<>();
        B.set(aVar2);
        return aVar2;
    }

    public void B(View view) {
        if (!this.u) {
            u0.e.a<Animator, b> v2 = v();
            int i2 = v2.h;
            z zVar = t.a;
            c0 c0Var = new c0(view);
            for (int i3 = i2 - 1; i3 >= 0; i3--) {
                b m2 = v2.m(i3);
                if (m2.a != null && c0Var.equals(m2.d)) {
                    v2.h(i3).pause();
                }
            }
            ArrayList<d> arrayList = this.v;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.v.clone();
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((d) arrayList2.get(i4)).c(this);
                }
            }
            this.t = true;
        }
    }

    public i C(d dVar) {
        ArrayList<d> arrayList = this.v;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(dVar);
        if (this.v.size() == 0) {
            this.v = null;
        }
        return this;
    }

    public i E(View view) {
        this.k.remove(view);
        return this;
    }

    public void F(View view) {
        if (this.t) {
            if (!this.u) {
                u0.e.a<Animator, b> v2 = v();
                int i2 = v2.h;
                z zVar = t.a;
                c0 c0Var = new c0(view);
                for (int i3 = i2 - 1; i3 >= 0; i3--) {
                    b m2 = v2.m(i3);
                    if (m2.a != null && c0Var.equals(m2.d)) {
                        v2.h(i3).resume();
                    }
                }
                ArrayList<d> arrayList = this.v;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.v.clone();
                    int size = arrayList2.size();
                    for (int i4 = 0; i4 < size; i4++) {
                        ((d) arrayList2.get(i4)).d(this);
                    }
                }
            }
            this.t = false;
        }
    }

    public void G() {
        O();
        u0.e.a<Animator, b> v2 = v();
        Iterator<Animator> it = this.w.iterator();
        while (it.hasNext()) {
            Animator next = it.next();
            if (v2.containsKey(next)) {
                O();
                if (next != null) {
                    next.addListener(new j(this, v2));
                    long j2 = this.h;
                    if (j2 >= 0) {
                        next.setDuration(j2);
                    }
                    long j3 = this.g;
                    if (j3 >= 0) {
                        next.setStartDelay(next.getStartDelay() + j3);
                    }
                    TimeInterpolator timeInterpolator = this.i;
                    if (timeInterpolator != null) {
                        next.setInterpolator(timeInterpolator);
                    }
                    next.addListener(new k(this));
                    next.start();
                }
            }
        }
        this.w.clear();
        s();
    }

    public i H(long j2) {
        this.h = j2;
        return this;
    }

    public void I(c cVar) {
        this.x = cVar;
    }

    public i J(TimeInterpolator timeInterpolator) {
        this.i = timeInterpolator;
        return this;
    }

    public void K(e eVar) {
        if (eVar == null) {
            eVar = A;
        }
        this.y = eVar;
    }

    public void L(n nVar) {
    }

    public i M(long j2) {
        this.g = j2;
        return this;
    }

    public void O() {
        if (this.s == 0) {
            ArrayList<d> arrayList = this.v;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.v.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((d) arrayList2.get(i2)).a(this);
                }
            }
            this.u = false;
        }
        this.s++;
    }

    public String P(String str) {
        StringBuilder s2 = o0.b.a.a.a.s(str);
        s2.append(getClass().getSimpleName());
        s2.append("@");
        s2.append(Integer.toHexString(hashCode()));
        s2.append(": ");
        String sb = s2.toString();
        if (this.h != -1) {
            StringBuilder v2 = o0.b.a.a.a.v(sb, "dur(");
            v2.append(this.h);
            v2.append(") ");
            sb = v2.toString();
        }
        if (this.g != -1) {
            StringBuilder v3 = o0.b.a.a.a.v(sb, "dly(");
            v3.append(this.g);
            v3.append(") ");
            sb = v3.toString();
        }
        if (this.i != null) {
            StringBuilder v4 = o0.b.a.a.a.v(sb, "interp(");
            v4.append(this.i);
            v4.append(") ");
            sb = v4.toString();
        }
        if (this.j.size() <= 0 && this.k.size() <= 0) {
            return sb;
        }
        String h2 = o0.b.a.a.a.h(sb, "tgts(");
        if (this.j.size() > 0) {
            for (int i2 = 0; i2 < this.j.size(); i2++) {
                if (i2 > 0) {
                    h2 = o0.b.a.a.a.h(h2, ", ");
                }
                StringBuilder s3 = o0.b.a.a.a.s(h2);
                s3.append(this.j.get(i2));
                h2 = s3.toString();
            }
        }
        if (this.k.size() > 0) {
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                if (i3 > 0) {
                    h2 = o0.b.a.a.a.h(h2, ", ");
                }
                StringBuilder s4 = o0.b.a.a.a.s(h2);
                s4.append(this.k.get(i3));
                h2 = s4.toString();
            }
        }
        return o0.b.a.a.a.h(h2, ")");
    }

    public i b(d dVar) {
        if (this.v == null) {
            this.v = new ArrayList<>();
        }
        this.v.add(dVar);
        return this;
    }

    public i c(View view) {
        this.k.add(view);
        return this;
    }

    public void cancel() {
        for (int size = this.r.size() - 1; size >= 0; size--) {
            this.r.get(size).cancel();
        }
        ArrayList<d> arrayList = this.v;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.v.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((d) arrayList2.get(i2)).b(this);
            }
        }
    }

    public abstract void e(q qVar);

    public final void j(View view, boolean z2) {
        if (view != null) {
            view.getId();
            if (view.getParent() instanceof ViewGroup) {
                q qVar = new q(view);
                if (z2) {
                    m(qVar);
                } else {
                    e(qVar);
                }
                qVar.c.add(this);
                k(qVar);
                d(z2 ? this.l : this.m, view, qVar);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    j(viewGroup.getChildAt(i2), z2);
                }
            }
        }
    }

    public void k(q qVar) {
    }

    public abstract void m(q qVar);

    public void n(ViewGroup viewGroup, boolean z2) {
        o(z2);
        if (this.j.size() > 0 || this.k.size() > 0) {
            for (int i2 = 0; i2 < this.j.size(); i2++) {
                View findViewById = viewGroup.findViewById(this.j.get(i2).intValue());
                if (findViewById != null) {
                    q qVar = new q(findViewById);
                    if (z2) {
                        m(qVar);
                    } else {
                        e(qVar);
                    }
                    qVar.c.add(this);
                    k(qVar);
                    d(z2 ? this.l : this.m, findViewById, qVar);
                }
            }
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                View view = this.k.get(i3);
                q qVar2 = new q(view);
                if (z2) {
                    m(qVar2);
                } else {
                    e(qVar2);
                }
                qVar2.c.add(this);
                k(qVar2);
                d(z2 ? this.l : this.m, view, qVar2);
            }
            return;
        }
        j(viewGroup, z2);
    }

    public void o(boolean z2) {
        r rVar;
        if (z2) {
            this.l.a.clear();
            this.l.b.clear();
            rVar = this.l;
        } else {
            this.m.a.clear();
            this.m.b.clear();
            rVar = this.m;
        }
        rVar.c.c();
    }

    /* renamed from: p */
    public i clone() {
        try {
            i iVar = (i) super.clone();
            iVar.w = new ArrayList<>();
            iVar.l = new r();
            iVar.m = new r();
            iVar.p = null;
            iVar.q = null;
            return iVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator q(ViewGroup viewGroup, q qVar, q qVar2) {
        return null;
    }

    public void r(ViewGroup viewGroup, r rVar, r rVar2, ArrayList<q> arrayList, ArrayList<q> arrayList2) {
        int i2;
        Animator q2;
        Animator animator;
        q qVar;
        View view;
        q qVar2;
        Animator animator2;
        u0.e.a<Animator, b> v2 = v();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            q qVar3 = arrayList.get(i3);
            q qVar4 = arrayList2.get(i3);
            if (qVar3 != null && !qVar3.c.contains(this)) {
                qVar3 = null;
            }
            if (qVar4 != null && !qVar4.c.contains(this)) {
                qVar4 = null;
            }
            if (!(qVar3 == null && qVar4 == null)) {
                if ((qVar3 == null || qVar4 == null || y(qVar3, qVar4)) && (q2 = q(viewGroup, qVar3, qVar4)) != null) {
                    if (qVar4 != null) {
                        View view2 = qVar4.b;
                        String[] w2 = w();
                        if (w2 != null && w2.length > 0) {
                            qVar2 = new q(view2);
                            q qVar5 = rVar2.a.get(view2);
                            if (qVar5 != null) {
                                int i4 = 0;
                                while (i4 < w2.length) {
                                    qVar2.a.put(w2[i4], qVar5.a.get(w2[i4]));
                                    i4++;
                                    q2 = q2;
                                    size = size;
                                    qVar5 = qVar5;
                                }
                            }
                            i2 = size;
                            int i5 = v2.h;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= i5) {
                                    animator2 = q2;
                                    break;
                                }
                                b bVar = v2.get(v2.h(i6));
                                if (bVar.c != null && bVar.a == view2 && bVar.b.equals(this.f) && bVar.c.equals(qVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i6++;
                            }
                        } else {
                            i2 = size;
                            animator2 = q2;
                            qVar2 = null;
                        }
                        view = view2;
                        animator = animator2;
                        qVar = qVar2;
                    } else {
                        i2 = size;
                        view = qVar3.b;
                        animator = q2;
                        qVar = null;
                    }
                    if (animator != null) {
                        String str = this.f;
                        z zVar = t.a;
                        v2.put(animator, new b(view, str, this, new c0(viewGroup), qVar));
                        this.w.add(animator);
                    }
                    i3++;
                    size = i2;
                }
            }
            i2 = size;
            i3++;
            size = i2;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                Animator animator3 = this.w.get(sparseIntArray.keyAt(i7));
                animator3.setStartDelay(animator3.getStartDelay() + (((long) sparseIntArray.valueAt(i7)) - RecyclerView.FOREVER_NS));
            }
        }
    }

    public void s() {
        int i2 = this.s - 1;
        this.s = i2;
        if (i2 == 0) {
            ArrayList<d> arrayList = this.v;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.v.clone();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((d) arrayList2.get(i3)).e(this);
                }
            }
            for (int i4 = 0; i4 < this.l.c.r(); i4++) {
                View s2 = this.l.c.s(i4);
                if (s2 != null) {
                    AtomicInteger atomicInteger = l.a;
                    s2.setHasTransientState(false);
                }
            }
            for (int i5 = 0; i5 < this.m.c.r(); i5++) {
                View s3 = this.m.c.s(i5);
                if (s3 != null) {
                    AtomicInteger atomicInteger2 = l.a;
                    s3.setHasTransientState(false);
                }
            }
            this.u = true;
        }
    }

    public q t(View view, boolean z2) {
        o oVar = this.n;
        if (oVar != null) {
            return oVar.t(view, z2);
        }
        ArrayList<q> arrayList = z2 ? this.p : this.q;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = -1;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            q qVar = arrayList.get(i3);
            if (qVar == null) {
                return null;
            }
            if (qVar.b == view) {
                i2 = i3;
                break;
            }
            i3++;
        }
        if (i2 < 0) {
            return null;
        }
        return (z2 ? this.q : this.p).get(i2);
    }

    public String toString() {
        return P(BuildConfig.FLAVOR);
    }

    public String[] w() {
        return null;
    }

    public q x(View view, boolean z2) {
        o oVar = this.n;
        if (oVar != null) {
            return oVar.x(view, z2);
        }
        return (z2 ? this.l : this.m).a.getOrDefault(view, null);
    }

    public boolean y(q qVar, q qVar2) {
        if (qVar == null || qVar2 == null) {
            return false;
        }
        String[] w2 = w();
        if (w2 != null) {
            for (String str : w2) {
                if (!A(qVar, qVar2, str)) {
                }
            }
            return false;
        }
        for (String str2 : qVar.a.keySet()) {
            if (A(qVar, qVar2, str2)) {
            }
        }
        return false;
        return true;
    }

    public boolean z(View view) {
        return (this.j.size() == 0 && this.k.size() == 0) || this.j.contains(Integer.valueOf(view.getId())) || this.k.contains(view);
    }
}
