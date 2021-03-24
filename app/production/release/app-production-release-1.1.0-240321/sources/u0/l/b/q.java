package u0.l.b;

import android.animation.Animator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import com.karumi.dexter.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import u0.h.f.a;
import u0.l.b.f0;
import u0.l.b.u;
import u0.l.b.y;
import u0.o.e;
import u0.o.j;
import u0.o.v;
import u0.o.w;
import u0.o.x;
import u0.p.a.b;

public abstract class q {
    public ArrayList<h> A;
    public u B;
    public Runnable C = new d();
    public final ArrayList<f> a = new ArrayList<>();
    public boolean b;
    public final x c = new x();
    public ArrayList<a> d;
    public ArrayList<Fragment> e;
    public final o f = new o(this);
    public OnBackPressedDispatcher g;
    public final u0.a.b h = new a(false);
    public final AtomicInteger i = new AtomicInteger();
    public ConcurrentHashMap<Fragment, HashSet<u0.h.f.a>> j = new ConcurrentHashMap<>();
    public final f0.a k = new b();
    public final p l = new p(this);
    public int m = -1;
    public n<?> n;
    public k o;
    public Fragment p;
    public Fragment q;
    public m r = new c();
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public ArrayList<a> x;
    public ArrayList<Boolean> y;
    public ArrayList<Fragment> z;

    public class a extends u0.a.b {
        public a(boolean z) {
            super(z);
        }

        @Override // u0.a.b
        public void a() {
            q qVar = q.this;
            qVar.B(true);
            if (qVar.h.a) {
                qVar.X();
            } else {
                qVar.g.b();
            }
        }
    }

    public class b implements f0.a {
        public b() {
        }

        public void a(Fragment fragment, u0.h.f.a aVar) {
            boolean z;
            synchronized (aVar) {
                z = aVar.a;
            }
            if (!z) {
                q qVar = q.this;
                HashSet<u0.h.f.a> hashSet = qVar.j.get(fragment);
                if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                    qVar.j.remove(fragment);
                    if (fragment.f < 3) {
                        qVar.h(fragment);
                        qVar.V(fragment, fragment.v());
                    }
                }
            }
        }

        public void b(Fragment fragment, u0.h.f.a aVar) {
            q qVar = q.this;
            if (qVar.j.get(fragment) == null) {
                qVar.j.put(fragment, new HashSet<>());
            }
            qVar.j.get(fragment).add(aVar);
        }
    }

    public class c extends m {
        public c() {
        }

        @Override // u0.l.b.m
        public Fragment a(ClassLoader classLoader, String str) {
            n<?> nVar = q.this.n;
            Context context = nVar.g;
            Objects.requireNonNull(nVar);
            Object obj = Fragment.X;
            try {
                return (Fragment) m.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (InstantiationException e) {
                throw new Fragment.b(o0.b.a.a.a.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
            } catch (IllegalAccessException e2) {
                throw new Fragment.b(o0.b.a.a.a.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
            } catch (NoSuchMethodException e3) {
                throw new Fragment.b(o0.b.a.a.a.i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
            } catch (InvocationTargetException e4) {
                throw new Fragment.b(o0.b.a.a.a.i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            q.this.B(true);
        }
    }

    public static abstract class e {
    }

    public interface f {
        boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class g implements f {
        public final String a;
        public final int b;
        public final int c;

        public g(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        @Override // u0.l.b.q.f
        public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = q.this.q;
            if (fragment == null || this.b >= 0 || this.a != null || !fragment.g().X()) {
                return q.this.Y(arrayList, arrayList2, this.a, this.b, this.c);
            }
            return false;
        }
    }

    public static class h implements Fragment.c {
        public final boolean a;
        public final a b;
        public int c;

        public h(a aVar, boolean z) {
            this.a = z;
            this.b = aVar;
        }

        public void a() {
            boolean z = this.c > 0;
            for (Fragment fragment : this.b.q.L()) {
                fragment.p0(null);
            }
            a aVar = this.b;
            aVar.q.g(aVar, this.a, !z, true);
        }
    }

    public static boolean N(int i2) {
        return Log.isLoggable("FragmentManager", i2);
    }

    public final void A(boolean z2) {
        if (this.b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.n == null) {
            if (this.v) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() != this.n.h.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else if (z2 || !R()) {
            if (this.x == null) {
                this.x = new ArrayList<>();
                this.y = new ArrayList<>();
            }
            this.b = true;
            try {
                E(null, null);
            } finally {
                this.b = false;
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: finally extract failed */
    public boolean B(boolean z2) {
        boolean z3;
        A(z2);
        boolean z4 = false;
        while (true) {
            ArrayList<a> arrayList = this.x;
            ArrayList<Boolean> arrayList2 = this.y;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z3 = false;
                } else {
                    int size = this.a.size();
                    z3 = false;
                    for (int i2 = 0; i2 < size; i2++) {
                        z3 |= this.a.get(i2).a(arrayList, arrayList2);
                    }
                    this.a.clear();
                    this.n.h.removeCallbacks(this.C);
                }
            }
            if (z3) {
                this.b = true;
                try {
                    a0(this.x, this.y);
                    f();
                    z4 = true;
                } catch (Throwable th) {
                    f();
                    throw th;
                }
            } else {
                m0();
                w();
                this.c.b();
                return z4;
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public void C(f fVar, boolean z2) {
        if (!z2 || (this.n != null && !this.v)) {
            A(z2);
            ((a) fVar).a(this.x, this.y);
            this.b = true;
            try {
                a0(this.x, this.y);
                f();
                m0();
                w();
                this.c.b();
            } catch (Throwable th) {
                f();
                throw th;
            }
        }
    }

    public final void D(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, int i2, int i3) {
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z3 = arrayList.get(i2).p;
        ArrayList<Fragment> arrayList4 = this.z;
        if (arrayList4 == null) {
            this.z = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.z.addAll(this.c.g());
        Fragment fragment = this.q;
        int i8 = i2;
        boolean z4 = false;
        while (true) {
            int i9 = 1;
            if (i8 < i3) {
                a aVar = arrayList.get(i8);
                int i10 = 3;
                if (!arrayList3.get(i8).booleanValue()) {
                    ArrayList<Fragment> arrayList5 = this.z;
                    int i11 = 0;
                    while (i11 < aVar.a.size()) {
                        y.a aVar2 = aVar.a.get(i11);
                        int i12 = aVar2.a;
                        if (i12 != i9) {
                            if (i12 == 2) {
                                Fragment fragment2 = aVar2.b;
                                int i13 = fragment2.A;
                                int size = arrayList5.size() - 1;
                                boolean z5 = false;
                                while (size >= 0) {
                                    Fragment fragment3 = arrayList5.get(size);
                                    if (fragment3.A != i13) {
                                        i7 = i13;
                                    } else if (fragment3 == fragment2) {
                                        i7 = i13;
                                        z5 = true;
                                    } else {
                                        if (fragment3 == fragment) {
                                            i7 = i13;
                                            aVar.a.add(i11, new y.a(9, fragment3));
                                            i11++;
                                            fragment = null;
                                        } else {
                                            i7 = i13;
                                        }
                                        y.a aVar3 = new y.a(3, fragment3);
                                        aVar3.c = aVar2.c;
                                        aVar3.e = aVar2.e;
                                        aVar3.d = aVar2.d;
                                        aVar3.f = aVar2.f;
                                        aVar.a.add(i11, aVar3);
                                        arrayList5.remove(fragment3);
                                        i11++;
                                    }
                                    size--;
                                    i13 = i7;
                                }
                                if (z5) {
                                    aVar.a.remove(i11);
                                    i11--;
                                } else {
                                    i6 = 1;
                                    aVar2.a = 1;
                                    arrayList5.add(fragment2);
                                    i11 += i6;
                                    i10 = 3;
                                    i9 = 1;
                                }
                            } else if (i12 == i10 || i12 == 6) {
                                arrayList5.remove(aVar2.b);
                                Fragment fragment4 = aVar2.b;
                                if (fragment4 == fragment) {
                                    aVar.a.add(i11, new y.a(9, fragment4));
                                    i11++;
                                    fragment = null;
                                }
                            } else if (i12 != 7) {
                                if (i12 == 8) {
                                    aVar.a.add(i11, new y.a(9, fragment));
                                    i11++;
                                    fragment = aVar2.b;
                                }
                            }
                            i6 = 1;
                            i11 += i6;
                            i10 = 3;
                            i9 = 1;
                        }
                        i6 = 1;
                        arrayList5.add(aVar2.b);
                        i11 += i6;
                        i10 = 3;
                        i9 = 1;
                    }
                } else {
                    int i14 = 1;
                    ArrayList<Fragment> arrayList6 = this.z;
                    int size2 = aVar.a.size() - 1;
                    while (size2 >= 0) {
                        y.a aVar4 = aVar.a.get(size2);
                        int i15 = aVar4.a;
                        if (i15 != i14) {
                            if (i15 != 3) {
                                switch (i15) {
                                    case 8:
                                        fragment = null;
                                        break;
                                    case 9:
                                        fragment = aVar4.b;
                                        break;
                                    case 10:
                                        aVar4.h = aVar4.g;
                                        break;
                                }
                                size2--;
                                i14 = 1;
                            }
                            arrayList6.add(aVar4.b);
                            size2--;
                            i14 = 1;
                        }
                        arrayList6.remove(aVar4.b);
                        size2--;
                        i14 = 1;
                    }
                }
                z4 = z4 || aVar.g;
                i8++;
                arrayList3 = arrayList2;
            } else {
                this.z.clear();
                if (!z3) {
                    f0.o(this, arrayList, arrayList2, i2, i3, false, this.k);
                }
                int i16 = i2;
                while (i16 < i3) {
                    a aVar5 = arrayList.get(i16);
                    if (arrayList2.get(i16).booleanValue()) {
                        aVar5.e(-1);
                        aVar5.j(i16 == i3 + -1);
                    } else {
                        aVar5.e(1);
                        aVar5.i();
                    }
                    i16++;
                }
                if (z3) {
                    u0.e.c<Fragment> cVar = new u0.e.c<>(0);
                    a(cVar);
                    i4 = i2;
                    int i17 = i3;
                    for (int i18 = i3 - 1; i18 >= i4; i18--) {
                        a aVar6 = arrayList.get(i18);
                        boolean booleanValue = arrayList2.get(i18).booleanValue();
                        int i19 = 0;
                        while (true) {
                            if (i19 >= aVar6.a.size()) {
                                z2 = false;
                            } else if (a.m(aVar6.a.get(i19))) {
                                z2 = true;
                            } else {
                                i19++;
                            }
                        }
                        if (z2 && !aVar6.l(arrayList, i18 + 1, i3)) {
                            if (this.A == null) {
                                this.A = new ArrayList<>();
                            }
                            h hVar = new h(aVar6, booleanValue);
                            this.A.add(hVar);
                            for (int i20 = 0; i20 < aVar6.a.size(); i20++) {
                                y.a aVar7 = aVar6.a.get(i20);
                                if (a.m(aVar7)) {
                                    aVar7.b.p0(hVar);
                                }
                            }
                            if (booleanValue) {
                                aVar6.i();
                            } else {
                                aVar6.j(false);
                            }
                            i17--;
                            if (i18 != i17) {
                                arrayList.remove(i18);
                                arrayList.add(i17, aVar6);
                            }
                            a(cVar);
                        }
                    }
                    int i21 = cVar.h;
                    for (int i22 = 0; i22 < i21; i22++) {
                        Fragment fragment5 = (Fragment) cVar.g[i22];
                        if (!fragment5.o) {
                            View i0 = fragment5.i0();
                            fragment5.O = i0.getAlpha();
                            i0.setAlpha(0.0f);
                        }
                    }
                    i5 = i17;
                } else {
                    i4 = i2;
                    i5 = i3;
                }
                if (i5 != i4 && z3) {
                    f0.o(this, arrayList, arrayList2, i2, i5, true, this.k);
                    U(this.m, true);
                }
                while (i4 < i3) {
                    a aVar8 = arrayList.get(i4);
                    if (arrayList2.get(i4).booleanValue() && aVar8.s >= 0) {
                        aVar8.s = -1;
                    }
                    Objects.requireNonNull(aVar8);
                    i4++;
                }
                return;
            }
        }
    }

    public final void E(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        int indexOf;
        int indexOf2;
        ArrayList<h> arrayList3 = this.A;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i2 = 0;
        while (i2 < size) {
            h hVar = this.A.get(i2);
            if (arrayList == null || hVar.a || (indexOf2 = arrayList.indexOf(hVar.b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf2).booleanValue()) {
                if ((hVar.c == 0) || (arrayList != null && hVar.b.l(arrayList, 0, arrayList.size()))) {
                    this.A.remove(i2);
                    i2--;
                    size--;
                    if (arrayList == null || hVar.a || (indexOf = arrayList.indexOf(hVar.b)) == -1 || arrayList2 == null || !arrayList2.get(indexOf).booleanValue()) {
                        hVar.a();
                    }
                }
                i2++;
            } else {
                this.A.remove(i2);
                i2--;
                size--;
            }
            a aVar = hVar.b;
            aVar.q.g(aVar, hVar.a, false, false);
            i2++;
        }
    }

    public Fragment F(String str) {
        return this.c.e(str);
    }

    public Fragment G(int i2) {
        x xVar = this.c;
        int size = xVar.a.size();
        while (true) {
            size--;
            if (size >= 0) {
                Fragment fragment = xVar.a.get(size);
                if (fragment != null && fragment.z == i2) {
                    return fragment;
                }
            } else {
                for (w wVar : xVar.b.values()) {
                    if (wVar != null) {
                        Fragment fragment2 = wVar.b;
                        if (fragment2.z == i2) {
                            return fragment2;
                        }
                    }
                }
                return null;
            }
        }
    }

    public Fragment H(String str) {
        x xVar = this.c;
        Objects.requireNonNull(xVar);
        if (str != null) {
            int size = xVar.a.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                Fragment fragment = xVar.a.get(size);
                if (fragment != null && str.equals(fragment.B)) {
                    return fragment;
                }
            }
        }
        if (str != null) {
            for (w wVar : xVar.b.values()) {
                if (wVar != null) {
                    Fragment fragment2 = wVar.b;
                    if (str.equals(fragment2.B)) {
                        return fragment2;
                    }
                }
            }
        }
        return null;
    }

    public Fragment I(String str) {
        for (w wVar : this.c.b.values()) {
            if (wVar != null) {
                Fragment fragment = wVar.b;
                if (!str.equals(fragment.i)) {
                    fragment = fragment.x.I(str);
                }
                if (fragment != null) {
                    return fragment;
                }
            }
        }
        return null;
    }

    public final ViewGroup J(Fragment fragment) {
        if (fragment.A > 0 && this.o.e()) {
            View b2 = this.o.b(fragment.A);
            if (b2 instanceof ViewGroup) {
                return (ViewGroup) b2;
            }
        }
        return null;
    }

    public m K() {
        Fragment fragment = this.p;
        return fragment != null ? fragment.v.K() : this.r;
    }

    public List<Fragment> L() {
        return this.c.g();
    }

    public void M(Fragment fragment) {
        if (N(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.C) {
            fragment.C = true;
            fragment.N = true ^ fragment.N;
            i0(fragment);
        }
    }

    public final boolean O(Fragment fragment) {
        q qVar = fragment.x;
        Iterator it = ((ArrayList) qVar.c.f()).iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            Fragment fragment2 = (Fragment) it.next();
            if (fragment2 != null) {
                z2 = qVar.O(fragment2);
                continue;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public boolean P(Fragment fragment) {
        q qVar;
        if (fragment == null) {
            return true;
        }
        return fragment.F && ((qVar = fragment.v) == null || qVar.P(fragment.y));
    }

    public boolean Q(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        q qVar = fragment.v;
        if (!fragment.equals(qVar.q) || !Q(qVar.p)) {
            return false;
        }
        return true;
    }

    public boolean R() {
        return this.t || this.u;
    }

    public void S(Fragment fragment) {
        if (!this.c.c(fragment.i)) {
            w wVar = new w(this.l, fragment);
            wVar.a(this.n.g.getClassLoader());
            this.c.b.put(wVar.b.i, wVar);
            wVar.c = this.m;
            if (N(2)) {
                Log.v("FragmentManager", "Added fragment to active set " + fragment);
            }
        }
    }

    public void T(Fragment fragment) {
        Animator animator;
        ViewGroup viewGroup;
        int indexOfChild;
        int indexOfChild2;
        if (this.c.c(fragment.i)) {
            V(fragment, this.m);
            if (fragment.I != null) {
                x xVar = this.c;
                Objects.requireNonNull(xVar);
                ViewGroup viewGroup2 = fragment.H;
                View view = fragment.I;
                Fragment fragment2 = null;
                if (viewGroup2 != null && view != null) {
                    int indexOf = xVar.a.indexOf(fragment);
                    while (true) {
                        indexOf--;
                        if (indexOf < 0) {
                            break;
                        }
                        Fragment fragment3 = xVar.a.get(indexOf);
                        if (fragment3.H == viewGroup2 && fragment3.I != null) {
                            fragment2 = fragment3;
                            break;
                        }
                    }
                }
                if (fragment2 != null && (indexOfChild2 = viewGroup.indexOfChild(fragment.I)) < (indexOfChild = (viewGroup = fragment.H).indexOfChild(fragment2.I))) {
                    viewGroup.removeViewAt(indexOfChild2);
                    viewGroup.addView(fragment.I, indexOfChild);
                }
                if (fragment.M && fragment.H != null) {
                    float f2 = fragment.O;
                    if (f2 > 0.0f) {
                        fragment.I.setAlpha(f2);
                    }
                    fragment.O = 0.0f;
                    fragment.M = false;
                    i G = u0.h.b.c.G(this.n.g, this.o, fragment, true);
                    if (G != null) {
                        Animation animation = G.a;
                        if (animation != null) {
                            fragment.I.startAnimation(animation);
                        } else {
                            G.b.setTarget(fragment.I);
                            G.b.start();
                        }
                    }
                }
            }
            if (fragment.N) {
                if (fragment.I != null) {
                    i G2 = u0.h.b.c.G(this.n.g, this.o, fragment, !fragment.C);
                    if (G2 == null || (animator = G2.b) == null) {
                        if (G2 != null) {
                            fragment.I.startAnimation(G2.a);
                            G2.a.start();
                        }
                        fragment.I.setVisibility((!fragment.C || fragment.z()) ? 0 : 8);
                        if (fragment.z()) {
                            fragment.n0(false);
                        }
                    } else {
                        animator.setTarget(fragment.I);
                        if (!fragment.C) {
                            fragment.I.setVisibility(0);
                        } else if (fragment.z()) {
                            fragment.n0(false);
                        } else {
                            ViewGroup viewGroup3 = fragment.H;
                            View view2 = fragment.I;
                            viewGroup3.startViewTransition(view2);
                            G2.b.addListener(new r(this, viewGroup3, view2, fragment));
                        }
                        G2.b.start();
                    }
                }
                if (fragment.o && O(fragment)) {
                    this.s = true;
                }
                fragment.N = false;
                fragment.Q();
            }
        } else if (N(3)) {
            Log.d("FragmentManager", "Ignoring moving " + fragment + " to state " + this.m + "since it is not added to " + this);
        }
    }

    public void U(int i2, boolean z2) {
        n<?> nVar;
        if (this.n == null && i2 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z2 || i2 != this.m) {
            this.m = i2;
            for (Fragment fragment : this.c.g()) {
                T(fragment);
            }
            Iterator it = ((ArrayList) this.c.f()).iterator();
            while (it.hasNext()) {
                Fragment fragment2 = (Fragment) it.next();
                if (fragment2 != null && !fragment2.M) {
                    T(fragment2);
                }
            }
            k0();
            if (this.s && (nVar = this.n) != null && this.m == 4) {
                nVar.m();
                this.s = false;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: u0.l.b.p */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.view.LayoutInflater, androidx.fragment.app.Fragment, u0.l.b.n<?>, u0.l.b.q, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00af, code lost:
        if (r1 != 3) goto L_0x0854;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x03e7  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0440  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x06c2  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x06cb  */
    /* JADX WARNING: Removed duplicated region for block: B:343:0x07a8  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0200  */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void V(androidx.fragment.app.Fragment r17, int r18) {
        /*
        // Method dump skipped, instructions count: 2184
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.l.b.q.V(androidx.fragment.app.Fragment, int):void");
    }

    public void W() {
        if (this.n != null) {
            this.t = false;
            this.u = false;
            for (Fragment fragment : this.c.g()) {
                if (fragment != null) {
                    fragment.x.W();
                }
            }
        }
    }

    public boolean X() {
        B(false);
        A(true);
        Fragment fragment = this.q;
        if (fragment != null && fragment.g().X()) {
            return true;
        }
        boolean Y = Y(this.x, this.y, null, -1, 0);
        if (Y) {
            this.b = true;
            try {
                a0(this.x, this.y);
            } finally {
                f();
            }
        }
        m0();
        w();
        this.c.b();
        return Y;
    }

    public boolean Y(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2, String str, int i2, int i3) {
        Boolean bool = Boolean.TRUE;
        ArrayList<a> arrayList3 = this.d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i2 < 0 && (i3 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.d.remove(size));
            arrayList2.add(bool);
        } else {
            int i4 = -1;
            if (str != null || i2 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    a aVar = this.d.get(size2);
                    if ((str != null && str.equals(aVar.i)) || (i2 >= 0 && i2 == aVar.s)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i3 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        a aVar2 = this.d.get(size2);
                        if ((str == null || !str.equals(aVar2.i)) && (i2 < 0 || i2 != aVar2.s)) {
                            break;
                        }
                    }
                }
                i4 = size2;
            }
            if (i4 == this.d.size() - 1) {
                return false;
            }
            for (int size3 = this.d.size() - 1; size3 > i4; size3--) {
                arrayList.add(this.d.remove(size3));
                arrayList2.add(bool);
            }
        }
        return true;
    }

    public void Z(Fragment fragment) {
        if (N(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.u);
        }
        boolean z2 = !fragment.A();
        if (!fragment.D || z2) {
            this.c.h(fragment);
            if (O(fragment)) {
                this.s = true;
            }
            fragment.p = true;
            i0(fragment);
        }
    }

    public final void a(u0.e.c<Fragment> cVar) {
        int i2 = this.m;
        if (i2 >= 1) {
            int min = Math.min(i2, 3);
            for (Fragment fragment : this.c.g()) {
                if (fragment.f < min) {
                    V(fragment, min);
                    if (fragment.I != null && !fragment.C && fragment.M) {
                        cVar.add(fragment);
                    }
                }
            }
        }
    }

    public final void a0(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                E(arrayList, arrayList2);
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i2 < size) {
                    if (!arrayList.get(i2).p) {
                        if (i3 != i2) {
                            D(arrayList, arrayList2, i3, i2);
                        }
                        i3 = i2 + 1;
                        if (arrayList2.get(i2).booleanValue()) {
                            while (i3 < size && arrayList2.get(i3).booleanValue() && !arrayList.get(i3).p) {
                                i3++;
                            }
                        }
                        D(arrayList, arrayList2, i2, i3);
                        i2 = i3 - 1;
                    }
                    i2++;
                }
                if (i3 != size) {
                    D(arrayList, arrayList2, i3, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    public void b(Fragment fragment) {
        if (N(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        S(fragment);
        if (!fragment.D) {
            this.c.a(fragment);
            fragment.p = false;
            if (fragment.I == null) {
                fragment.N = false;
            }
            if (O(fragment)) {
                this.s = true;
            }
        }
    }

    public void b0(Fragment fragment) {
        if (!R()) {
            if ((this.B.c.remove(fragment.i) != null) && N(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
            }
        } else if (N(2)) {
            Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
        }
    }

    public void c(n<?> nVar, k kVar, Fragment fragment) {
        if (this.n == null) {
            this.n = nVar;
            this.o = kVar;
            this.p = fragment;
            if (fragment != null) {
                m0();
            }
            if (nVar instanceof u0.a.c) {
                u0.a.c cVar = (u0.a.c) nVar;
                OnBackPressedDispatcher c2 = cVar.c();
                this.g = c2;
                j jVar = cVar;
                if (fragment != null) {
                    jVar = fragment;
                }
                c2.a(jVar, this.h);
            }
            if (fragment != null) {
                u uVar = fragment.v.B;
                u uVar2 = uVar.d.get(fragment.i);
                if (uVar2 == null) {
                    uVar2 = new u(uVar.f);
                    uVar.d.put(fragment.i, uVar2);
                }
                this.B = uVar2;
            } else if (nVar instanceof u0.o.y) {
                x i2 = ((u0.o.y) nVar).i();
                w.a aVar = u.h;
                String canonicalName = u.class.getCanonicalName();
                if (canonicalName != null) {
                    String h2 = o0.b.a.a.a.h("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                    v vVar = i2.a.get(h2);
                    if (!u.class.isInstance(vVar)) {
                        vVar = aVar instanceof w.b ? ((w.b) aVar).c(h2, u.class) : ((u.a) aVar).a(u.class);
                        v put = i2.a.put(h2, vVar);
                        if (put != null) {
                            put.g();
                        }
                    } else if (aVar instanceof w.c) {
                        ((w.c) aVar).b(vVar);
                    }
                    this.B = (u) vVar;
                    return;
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            } else {
                this.B = new u(false);
            }
        } else {
            throw new IllegalStateException("Already attached");
        }
    }

    public void c0(Parcelable parcelable) {
        w wVar;
        if (parcelable != null) {
            t tVar = (t) parcelable;
            if (tVar.f != null) {
                this.c.b.clear();
                Iterator<v> it = tVar.f.iterator();
                while (it.hasNext()) {
                    v next = it.next();
                    if (next != null) {
                        Fragment fragment = this.B.c.get(next.g);
                        if (fragment != null) {
                            if (N(2)) {
                                Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                            }
                            wVar = new w(this.l, fragment, next);
                        } else {
                            wVar = new w(this.l, this.n.g.getClassLoader(), K(), next);
                        }
                        Fragment fragment2 = wVar.b;
                        fragment2.v = this;
                        if (N(2)) {
                            StringBuilder s2 = o0.b.a.a.a.s("restoreSaveState: active (");
                            s2.append(fragment2.i);
                            s2.append("): ");
                            s2.append(fragment2);
                            Log.v("FragmentManager", s2.toString());
                        }
                        wVar.a(this.n.g.getClassLoader());
                        this.c.b.put(wVar.b.i, wVar);
                        wVar.c = this.m;
                    }
                }
                for (Fragment fragment3 : this.B.c.values()) {
                    if (!this.c.c(fragment3.i)) {
                        if (N(2)) {
                            Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + tVar.f);
                        }
                        V(fragment3, 1);
                        fragment3.p = true;
                        V(fragment3, -1);
                    }
                }
                x xVar = this.c;
                ArrayList<String> arrayList = tVar.g;
                xVar.a.clear();
                if (arrayList != null) {
                    for (String str : arrayList) {
                        Fragment e2 = xVar.e(str);
                        if (e2 != null) {
                            if (N(2)) {
                                Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + e2);
                            }
                            xVar.a(e2);
                        } else {
                            throw new IllegalStateException(o0.b.a.a.a.i("No instantiated fragment for (", str, ")"));
                        }
                    }
                }
                if (tVar.h != null) {
                    this.d = new ArrayList<>(tVar.h.length);
                    int i2 = 0;
                    while (true) {
                        b[] bVarArr = tVar.h;
                        if (i2 >= bVarArr.length) {
                            break;
                        }
                        b bVar = bVarArr[i2];
                        Objects.requireNonNull(bVar);
                        a aVar = new a(this);
                        int i3 = 0;
                        int i4 = 0;
                        while (true) {
                            int[] iArr = bVar.f;
                            if (i3 >= iArr.length) {
                                break;
                            }
                            y.a aVar2 = new y.a();
                            int i5 = i3 + 1;
                            aVar2.a = iArr[i3];
                            if (N(2)) {
                                Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i4 + " base fragment #" + bVar.f[i5]);
                            }
                            String str2 = bVar.g.get(i4);
                            aVar2.b = str2 != null ? this.c.e(str2) : null;
                            aVar2.g = e.b.values()[bVar.h[i4]];
                            aVar2.h = e.b.values()[bVar.i[i4]];
                            int[] iArr2 = bVar.f;
                            int i6 = i5 + 1;
                            int i7 = iArr2[i5];
                            aVar2.c = i7;
                            int i8 = i6 + 1;
                            int i9 = iArr2[i6];
                            aVar2.d = i9;
                            int i10 = i8 + 1;
                            int i11 = iArr2[i8];
                            aVar2.e = i11;
                            int i12 = iArr2[i10];
                            aVar2.f = i12;
                            aVar.b = i7;
                            aVar.c = i9;
                            aVar.d = i11;
                            aVar.e = i12;
                            aVar.b(aVar2);
                            i4++;
                            i3 = i10 + 1;
                        }
                        aVar.f = bVar.j;
                        aVar.i = bVar.k;
                        aVar.s = bVar.l;
                        aVar.g = true;
                        aVar.j = bVar.m;
                        aVar.k = bVar.n;
                        aVar.l = bVar.o;
                        aVar.m = bVar.p;
                        aVar.n = bVar.q;
                        aVar.o = bVar.r;
                        aVar.p = bVar.s;
                        aVar.e(1);
                        if (N(2)) {
                            StringBuilder t2 = o0.b.a.a.a.t("restoreAllState: back stack #", i2, " (index ");
                            t2.append(aVar.s);
                            t2.append("): ");
                            t2.append(aVar);
                            Log.v("FragmentManager", t2.toString());
                            PrintWriter printWriter = new PrintWriter(new u0.h.i.a("FragmentManager"));
                            aVar.h("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.d.add(aVar);
                        i2++;
                    }
                } else {
                    this.d = null;
                }
                this.i.set(tVar.i);
                String str3 = tVar.j;
                if (str3 != null) {
                    Fragment e3 = this.c.e(str3);
                    this.q = e3;
                    s(e3);
                }
            }
        }
    }

    public void d(Fragment fragment) {
        if (N(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.D) {
            fragment.D = false;
            if (!fragment.o) {
                this.c.a(fragment);
                if (N(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (O(fragment)) {
                    this.s = true;
                }
            }
        }
    }

    public Parcelable d0() {
        ArrayList<String> arrayList;
        int size;
        if (this.A != null) {
            while (!this.A.isEmpty()) {
                this.A.remove(0).a();
            }
        }
        y();
        B(true);
        this.t = true;
        x xVar = this.c;
        Objects.requireNonNull(xVar);
        ArrayList<v> arrayList2 = new ArrayList<>(xVar.b.size());
        for (w wVar : xVar.b.values()) {
            if (wVar != null) {
                Fragment fragment = wVar.b;
                v vVar = new v(fragment);
                Fragment fragment2 = wVar.b;
                if (fragment2.f <= -1 || vVar.r != null) {
                    vVar.r = fragment2.g;
                } else {
                    Bundle b2 = wVar.b();
                    vVar.r = b2;
                    if (wVar.b.l != null) {
                        if (b2 == null) {
                            vVar.r = new Bundle();
                        }
                        vVar.r.putString("android:target_state", wVar.b.l);
                        int i2 = wVar.b.m;
                        if (i2 != 0) {
                            vVar.r.putInt("android:target_req_state", i2);
                        }
                    }
                }
                arrayList2.add(vVar);
                if (N(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + vVar.r);
                }
            }
        }
        b[] bVarArr = null;
        if (arrayList2.isEmpty()) {
            if (N(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        x xVar2 = this.c;
        synchronized (xVar2.a) {
            if (xVar2.a.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(xVar2.a.size());
                Iterator<Fragment> it = xVar2.a.iterator();
                while (it.hasNext()) {
                    Fragment next = it.next();
                    arrayList.add(next.i);
                    if (N(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + next.i + "): " + next);
                    }
                }
            }
        }
        ArrayList<a> arrayList3 = this.d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new b[size];
            for (int i3 = 0; i3 < size; i3++) {
                bVarArr[i3] = new b(this.d.get(i3));
                if (N(2)) {
                    StringBuilder t2 = o0.b.a.a.a.t("saveAllState: adding back stack #", i3, ": ");
                    t2.append(this.d.get(i3));
                    Log.v("FragmentManager", t2.toString());
                }
            }
        }
        t tVar = new t();
        tVar.f = arrayList2;
        tVar.g = arrayList;
        tVar.h = bVarArr;
        tVar.i = this.i.get();
        Fragment fragment3 = this.q;
        if (fragment3 != null) {
            tVar.j = fragment3.i;
        }
        return tVar;
    }

    public final void e(Fragment fragment) {
        HashSet<u0.h.f.a> hashSet = this.j.get(fragment);
        if (hashSet != null) {
            Iterator<u0.h.f.a> it = hashSet.iterator();
            while (it.hasNext()) {
                u0.h.f.a next = it.next();
                synchronized (next) {
                    if (!next.a) {
                        next.a = true;
                        next.c = true;
                        a.AbstractC0228a aVar = next.b;
                        if (aVar != null) {
                            try {
                                aVar.a();
                            } catch (Throwable th) {
                                synchronized (next) {
                                    next.c = false;
                                    next.notifyAll();
                                    throw th;
                                }
                            }
                        }
                        synchronized (next) {
                            next.c = false;
                            next.notifyAll();
                        }
                    }
                }
            }
            hashSet.clear();
            h(fragment);
            this.j.remove(fragment);
        }
    }

    public void e0() {
        synchronized (this.a) {
            ArrayList<h> arrayList = this.A;
            boolean z2 = false;
            boolean z3 = arrayList != null && !arrayList.isEmpty();
            if (this.a.size() == 1) {
                z2 = true;
            }
            if (z3 || z2) {
                this.n.h.removeCallbacks(this.C);
                this.n.h.post(this.C);
                m0();
            }
        }
    }

    public final void f() {
        this.b = false;
        this.y.clear();
        this.x.clear();
    }

    public void f0(Fragment fragment, boolean z2) {
        ViewGroup J = J(fragment);
        if (J != null && (J instanceof FragmentContainerView)) {
            ((FragmentContainerView) J).setDrawDisappearingViewsLast(!z2);
        }
    }

    public void g(a aVar, boolean z2, boolean z3, boolean z4) {
        if (z2) {
            aVar.j(z4);
        } else {
            aVar.i();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z2));
        if (z3) {
            f0.o(this, arrayList, arrayList2, 0, 1, true, this.k);
        }
        if (z4) {
            U(this.m, true);
        }
        Iterator it = ((ArrayList) this.c.f()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.I != null && fragment.M && aVar.k(fragment.A)) {
                float f2 = fragment.O;
                if (f2 > 0.0f) {
                    fragment.I.setAlpha(f2);
                }
                if (z4) {
                    fragment.O = 0.0f;
                } else {
                    fragment.O = -1.0f;
                    fragment.M = false;
                }
            }
        }
    }

    public void g0(Fragment fragment, e.b bVar) {
        if (!fragment.equals(F(fragment.i)) || !(fragment.w == null || fragment.v == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.R = bVar;
    }

    public final void h(Fragment fragment) {
        fragment.x.v(1);
        if (fragment.I != null) {
            l0 l0Var = fragment.T;
            l0Var.f.d(e.a.ON_DESTROY);
        }
        fragment.f = 1;
        fragment.G = false;
        fragment.N();
        if (fragment.G) {
            b.C0240b bVar = ((u0.p.a.b) u0.p.a.a.b(fragment)).b;
            int o2 = bVar.c.o();
            for (int i2 = 0; i2 < o2; i2++) {
                Objects.requireNonNull(bVar.c.p(i2));
            }
            fragment.t = false;
            this.l.n(fragment, false);
            fragment.H = null;
            fragment.I = null;
            fragment.T = null;
            fragment.U.h(null);
            fragment.r = false;
            return;
        }
        throw new m0(o0.b.a.a.a.g("Fragment ", fragment, " did not call through to super.onDestroyView()"));
    }

    public void h0(Fragment fragment) {
        if (fragment == null || (fragment.equals(F(fragment.i)) && (fragment.w == null || fragment.v == this))) {
            Fragment fragment2 = this.q;
            this.q = fragment;
            s(fragment2);
            s(this.q);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void i(Fragment fragment) {
        if (N(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.D) {
            fragment.D = true;
            if (fragment.o) {
                if (N(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                this.c.h(fragment);
                if (O(fragment)) {
                    this.s = true;
                }
                i0(fragment);
            }
        }
    }

    public final void i0(Fragment fragment) {
        ViewGroup J = J(fragment);
        if (J != null) {
            if (J.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                J.setTag(R.id.visible_removing_fragment_view_tag, fragment);
            }
            ((Fragment) J.getTag(R.id.visible_removing_fragment_view_tag)).o0(fragment.o());
        }
    }

    public void j(Configuration configuration) {
        for (Fragment fragment : this.c.g()) {
            if (fragment != null) {
                fragment.onConfigurationChanged(configuration);
                fragment.x.j(configuration);
            }
        }
    }

    public void j0(Fragment fragment) {
        if (N(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.C) {
            fragment.C = false;
            fragment.N = !fragment.N;
        }
    }

    public boolean k(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.c.g()) {
            if (fragment != null) {
                if (!fragment.C && (fragment.H() || fragment.x.k(menuItem))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void k0() {
        Iterator it = ((ArrayList) this.c.f()).iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.J) {
                if (this.b) {
                    this.w = true;
                } else {
                    fragment.J = false;
                    V(fragment, this.m);
                }
            }
        }
    }

    public void l() {
        this.t = false;
        this.u = false;
        v(1);
    }

    public final void l0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new u0.h.i.a("FragmentManager"));
        n<?> nVar = this.n;
        if (nVar != null) {
            try {
                nVar.g("  ", null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        } else {
            x("  ", null, printWriter, new String[0]);
        }
        throw runtimeException;
    }

    public boolean m(Menu menu, MenuInflater menuInflater) {
        if (this.m < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z2 = false;
        for (Fragment fragment : this.c.g()) {
            if (fragment != null && P(fragment)) {
                if (!fragment.C ? fragment.x.m(menu, menuInflater) | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z2 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                Fragment fragment2 = this.e.get(i2);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    Objects.requireNonNull(fragment2);
                }
            }
        }
        this.e = arrayList;
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0018, code lost:
        if (r1 == null) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        r1 = r1.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001f, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r1 <= 0) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0028, code lost:
        if (Q(r4.p) == false) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002c, code lost:
        r0.a = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        r0 = r4.h;
        r1 = r4.d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m0() {
        /*
            r4 = this;
            java.util.ArrayList<u0.l.b.q$f> r0 = r4.a
            monitor-enter(r0)
            java.util.ArrayList<u0.l.b.q$f> r1 = r4.a     // Catch:{ all -> 0x002f }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x002f }
            r2 = 1
            if (r1 != 0) goto L_0x0012
            u0.a.b r1 = r4.h     // Catch:{ all -> 0x002f }
            r1.a = r2     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return
        L_0x0012:
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            u0.a.b r0 = r4.h
            java.util.ArrayList<u0.l.b.a> r1 = r4.d
            r3 = 0
            if (r1 == 0) goto L_0x001f
            int r1 = r1.size()
            goto L_0x0020
        L_0x001f:
            r1 = 0
        L_0x0020:
            if (r1 <= 0) goto L_0x002b
            androidx.fragment.app.Fragment r1 = r4.p
            boolean r1 = r4.Q(r1)
            if (r1 == 0) goto L_0x002b
            goto L_0x002c
        L_0x002b:
            r2 = 0
        L_0x002c:
            r0.a = r2
            return
        L_0x002f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.l.b.q.m0():void");
    }

    public void n() {
        this.v = true;
        B(true);
        y();
        v(-1);
        this.n = null;
        this.o = null;
        this.p = null;
        if (this.g != null) {
            this.h.b();
            this.g = null;
        }
    }

    public void o() {
        for (Fragment fragment : this.c.g()) {
            if (fragment != null) {
                fragment.e0();
            }
        }
    }

    public void p(boolean z2) {
        for (Fragment fragment : this.c.g()) {
            if (fragment != null) {
                fragment.T();
                fragment.x.p(z2);
            }
        }
    }

    public boolean q(MenuItem menuItem) {
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.c.g()) {
            if (fragment != null) {
                if (!fragment.C && fragment.x.q(menuItem)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void r(Menu menu) {
        if (this.m >= 1) {
            for (Fragment fragment : this.c.g()) {
                if (fragment != null && !fragment.C) {
                    fragment.x.r(menu);
                }
            }
        }
    }

    public final void s(Fragment fragment) {
        if (fragment != null && fragment.equals(F(fragment.i))) {
            boolean Q = fragment.v.Q(fragment);
            Boolean bool = fragment.n;
            if (bool == null || bool.booleanValue() != Q) {
                fragment.n = Boolean.valueOf(Q);
                fragment.V(Q);
                q qVar = fragment.x;
                qVar.m0();
                qVar.s(qVar.q);
            }
        }
    }

    public void t(boolean z2) {
        for (Fragment fragment : this.c.g()) {
            if (fragment != null) {
                fragment.U();
                fragment.x.t(z2);
            }
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.p;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.p;
        } else {
            n<?> nVar = this.n;
            if (nVar != null) {
                sb.append(nVar.getClass().getSimpleName());
                sb.append("{");
                obj = this.n;
            } else {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public boolean u(Menu menu) {
        boolean z2 = false;
        if (this.m < 1) {
            return false;
        }
        for (Fragment fragment : this.c.g()) {
            if (fragment != null && fragment.f0(menu)) {
                z2 = true;
            }
        }
        return z2;
    }

    /* JADX INFO: finally extract failed */
    public final void v(int i2) {
        try {
            this.b = true;
            this.c.d(i2);
            U(i2, false);
            this.b = false;
            B(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void w() {
        if (this.w) {
            this.w = false;
            k0();
        }
    }

    public void x(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2;
        String h2 = o0.b.a.a.a.h(str, "    ");
        x xVar = this.c;
        Objects.requireNonNull(xVar);
        String str3 = str + "    ";
        if (!xVar.b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (w wVar : xVar.b.values()) {
                printWriter.print(str);
                if (wVar != null) {
                    Fragment fragment = wVar.b;
                    printWriter.println(fragment);
                    Objects.requireNonNull(fragment);
                    printWriter.print(str3);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(fragment.z));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(fragment.A));
                    printWriter.print(" mTag=");
                    printWriter.println(fragment.B);
                    printWriter.print(str3);
                    printWriter.print("mState=");
                    printWriter.print(fragment.f);
                    printWriter.print(" mWho=");
                    printWriter.print(fragment.i);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(fragment.u);
                    printWriter.print(str3);
                    printWriter.print("mAdded=");
                    printWriter.print(fragment.o);
                    printWriter.print(" mRemoving=");
                    printWriter.print(fragment.p);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(fragment.q);
                    printWriter.print(" mInLayout=");
                    printWriter.println(fragment.r);
                    printWriter.print(str3);
                    printWriter.print("mHidden=");
                    printWriter.print(fragment.C);
                    printWriter.print(" mDetached=");
                    printWriter.print(fragment.D);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(fragment.F);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str3);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(fragment.E);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(fragment.K);
                    if (fragment.v != null) {
                        printWriter.print(str3);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(fragment.v);
                    }
                    if (fragment.w != null) {
                        printWriter.print(str3);
                        printWriter.print("mHost=");
                        printWriter.println(fragment.w);
                    }
                    if (fragment.y != null) {
                        printWriter.print(str3);
                        printWriter.print("mParentFragment=");
                        printWriter.println(fragment.y);
                    }
                    if (fragment.j != null) {
                        printWriter.print(str3);
                        printWriter.print("mArguments=");
                        printWriter.println(fragment.j);
                    }
                    if (fragment.g != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(fragment.g);
                    }
                    if (fragment.h != null) {
                        printWriter.print(str3);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(fragment.h);
                    }
                    Object obj = fragment.k;
                    if (obj == null) {
                        q qVar = fragment.v;
                        obj = (qVar == null || (str2 = fragment.l) == null) ? null : qVar.c.e(str2);
                    }
                    if (obj != null) {
                        printWriter.print(str3);
                        printWriter.print("mTarget=");
                        printWriter.print(obj);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(fragment.m);
                    }
                    if (fragment.o() != 0) {
                        printWriter.print(str3);
                        printWriter.print("mNextAnim=");
                        printWriter.println(fragment.o());
                    }
                    if (fragment.H != null) {
                        printWriter.print(str3);
                        printWriter.print("mContainer=");
                        printWriter.println(fragment.H);
                    }
                    if (fragment.I != null) {
                        printWriter.print(str3);
                        printWriter.print("mView=");
                        printWriter.println(fragment.I);
                    }
                    if (fragment.f() != null) {
                        printWriter.print(str3);
                        printWriter.print("mAnimatingAway=");
                        printWriter.println(fragment.f());
                        printWriter.print(str3);
                        printWriter.print("mStateAfterAnimating=");
                        printWriter.println(fragment.v());
                    }
                    if (fragment.h() != null) {
                        u0.p.a.a.b(fragment).a(str3, fileDescriptor, printWriter, strArr);
                    }
                    printWriter.print(str3);
                    printWriter.println("Child " + fragment.x + ":");
                    fragment.x.x(o0.b.a.a.a.h(str3, "  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = xVar.a.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i2 = 0; i2 < size3; i2++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(xVar.a.get(i2).toString());
            }
        }
        ArrayList<Fragment> arrayList = this.e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i3 = 0; i3 < size2; i3++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(this.e.get(i3).toString());
            }
        }
        ArrayList<a> arrayList2 = this.d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = this.d.get(i4);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i4);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.h(h2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.i.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i5 = 0; i5 < size4; i5++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i5);
                    printWriter.print(": ");
                    printWriter.println((f) this.a.get(i5));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.o);
        if (this.p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.t);
        printWriter.print(" mStopped=");
        printWriter.print(this.u);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.v);
        if (this.s) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.s);
        }
    }

    public final void y() {
        if (!this.j.isEmpty()) {
            for (Fragment fragment : this.j.keySet()) {
                e(fragment);
                V(fragment, fragment.v());
            }
        }
    }

    public void z(f fVar, boolean z2) {
        if (!z2) {
            if (this.n == null) {
                if (this.v) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (R()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.a) {
            if (this.n != null) {
                this.a.add(fVar);
                e0();
            } else if (!z2) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }
}
