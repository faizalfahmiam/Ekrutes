package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.Objects;
import java.util.UUID;
import u0.l.b.l0;
import u0.l.b.n;
import u0.l.b.q;
import u0.l.b.s;
import u0.l.b.u;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;
import u0.o.o;
import u0.o.x;
import u0.o.y;

public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, j, y, u0.v.c {
    public static final Object X = new Object();
    public int A;
    public String B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public ViewGroup H;
    public View I;
    public boolean J;
    public boolean K;
    public a L;
    public boolean M;
    public boolean N;
    public float O;
    public LayoutInflater P;
    public boolean Q;
    public e.b R;
    public k S;
    public l0 T;
    public o<j> U;
    public u0.v.b V;
    public int W;
    public int f;
    public Bundle g;
    public SparseArray<Parcelable> h;
    public String i;
    public Bundle j;
    public Fragment k;
    public String l;
    public int m;
    public Boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public q v;
    public n<?> w;
    public q x;
    public Fragment y;
    public int z;

    public static class a {
        public View a;
        public Animator b;
        public int c;
        public int d;
        public int e;
        public Object f;
        public Object g;
        public Object h;
        public c i;
        public boolean j;

        public a() {
            Object obj = Fragment.X;
            this.f = obj;
            this.g = obj;
            this.h = obj;
        }
    }

    public static class b extends RuntimeException {
        public b(String str, Exception exc) {
            super(str, exc);
        }
    }

    public interface c {
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();
        public final Bundle f;

        public static class a implements Parcelable.ClassLoaderCreator<d> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i) {
                return new d[i];
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }
        }

        public d(Bundle bundle) {
            this.f = bundle;
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.f = readBundle;
            if (classLoader != null && readBundle != null) {
                readBundle.setClassLoader(classLoader);
            }
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.f);
        }
    }

    public Fragment() {
        this.f = -1;
        this.i = UUID.randomUUID().toString();
        this.l = null;
        this.n = null;
        this.x = new s();
        this.F = true;
        this.K = true;
        this.R = e.b.RESUMED;
        this.U = new o<>();
        x();
    }

    public Fragment(int i2) {
        this();
        this.W = i2;
    }

    public final boolean A() {
        return this.u > 0;
    }

    public final boolean B() {
        Fragment fragment = this.y;
        return fragment != null && (fragment.p || fragment.B());
    }

    public void C(Bundle bundle) {
        this.G = true;
    }

    public void D(int i2, int i3, Intent intent) {
    }

    @Deprecated
    public void E() {
        this.G = true;
    }

    public void F(Context context) {
        this.G = true;
        n<?> nVar = this.w;
        if ((nVar == null ? null : nVar.f) != null) {
            this.G = false;
            E();
        }
    }

    public void G() {
    }

    public boolean H() {
        return false;
    }

    public void I(Bundle bundle) {
        Parcelable parcelable;
        boolean z2 = true;
        this.G = true;
        if (!(bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null)) {
            this.x.c0(parcelable);
            this.x.l();
        }
        q qVar = this.x;
        if (qVar.m < 1) {
            z2 = false;
        }
        if (!z2) {
            qVar.l();
        }
    }

    public Animation J() {
        return null;
    }

    public Animator K() {
        return null;
    }

    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = this.W;
        if (i2 != 0) {
            return layoutInflater.inflate(i2, viewGroup, false);
        }
        return null;
    }

    public void M() {
        this.G = true;
    }

    public void N() {
        this.G = true;
    }

    public void O() {
        this.G = true;
    }

    public LayoutInflater P(Bundle bundle) {
        return n();
    }

    public void Q() {
    }

    @Deprecated
    public void R() {
        this.G = true;
    }

    public void S(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.G = true;
        n<?> nVar = this.w;
        if ((nVar == null ? null : nVar.f) != null) {
            this.G = false;
            R();
        }
    }

    public void T() {
    }

    public void U() {
    }

    public void V(boolean z2) {
    }

    public void W() {
    }

    public void X() {
        this.G = true;
    }

    public void Y(Bundle bundle) {
    }

    public void Z() {
        this.G = true;
    }

    @Override // u0.o.j
    public e a() {
        return this.S;
    }

    public void a0() {
        this.G = true;
    }

    public final a b() {
        if (this.L == null) {
            this.L = new a();
        }
        return this.L;
    }

    public void b0(View view, Bundle bundle) {
    }

    public void c0() {
        this.G = true;
    }

    @Override // u0.v.c
    public final u0.v.a d() {
        return this.V.b;
    }

    public void d0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.x.W();
        boolean z2 = true;
        this.t = true;
        this.T = new l0();
        View L2 = L(layoutInflater, viewGroup, bundle);
        this.I = L2;
        if (L2 != null) {
            l0 l0Var = this.T;
            if (l0Var.f == null) {
                l0Var.f = new k(l0Var);
            }
            this.U.h(this.T);
            return;
        }
        if (this.T.f == null) {
            z2 = false;
        }
        if (!z2) {
            this.T = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    public final u0.l.b.e e() {
        n<?> nVar = this.w;
        if (nVar == null) {
            return null;
        }
        return (u0.l.b.e) nVar.f;
    }

    public void e0() {
        onLowMemory();
        this.x.o();
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public View f() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        return aVar.a;
    }

    public boolean f0(Menu menu) {
        if (!this.C) {
            return false | this.x.u(menu);
        }
        return false;
    }

    public final q g() {
        if (this.w != null) {
            return this.x;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " has not been attached yet."));
    }

    public final u0.l.b.e g0() {
        u0.l.b.e e = e();
        if (e != null) {
            return e;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " not attached to an activity."));
    }

    public Context h() {
        n<?> nVar = this.w;
        if (nVar == null) {
            return null;
        }
        return nVar.g;
    }

    public final Context h0() {
        Context h2 = h();
        if (h2 != null) {
            return h2;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " not attached to a context."));
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // u0.o.y
    public x i() {
        q qVar = this.v;
        if (qVar != null) {
            u uVar = qVar.B;
            x xVar = uVar.e.get(this.i);
            if (xVar != null) {
                return xVar;
            }
            x xVar2 = new x();
            uVar.e.put(this.i, xVar2);
            return xVar2;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final View i0() {
        View view = this.I;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public Object j() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        Objects.requireNonNull(aVar);
        return null;
    }

    public void j0(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.x.c0(parcelable);
            this.x.l();
        }
    }

    public void k() {
        a aVar = this.L;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
        }
    }

    public void k0(View view) {
        b().a = view;
    }

    public Object l() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        Objects.requireNonNull(aVar);
        return null;
    }

    public void l0(Animator animator) {
        b().b = animator;
    }

    public void m() {
        a aVar = this.L;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
        }
    }

    public void m0(Bundle bundle) {
        q qVar = this.v;
        if (qVar != null) {
            if (qVar == null ? false : qVar.R()) {
                throw new IllegalStateException("Fragment already added and state has been saved");
            }
        }
        this.j = bundle;
    }

    @Deprecated
    public LayoutInflater n() {
        n<?> nVar = this.w;
        if (nVar != null) {
            LayoutInflater j2 = nVar.j();
            j2.setFactory2(this.x.f);
            return j2;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void n0(boolean z2) {
        b().j = z2;
    }

    public int o() {
        a aVar = this.L;
        if (aVar == null) {
            return 0;
        }
        return aVar.d;
    }

    public void o0(int i2) {
        if (this.L != null || i2 != 0) {
            b().d = i2;
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.G = true;
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        g0().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public void onLowMemory() {
        this.G = true;
    }

    public final q p() {
        q qVar = this.v;
        if (qVar != null) {
            return qVar;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " not associated with a fragment manager."));
    }

    public void p0(c cVar) {
        b();
        c cVar2 = this.L.i;
        if (cVar != cVar2) {
            if (cVar != null && cVar2 != null) {
                throw new IllegalStateException("Trying to set a replacement startPostponedEnterTransition on " + this);
            } else if (cVar != null) {
                ((q.h) cVar).c++;
            }
        }
    }

    public Object q() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        Object obj = aVar.g;
        if (obj != X) {
            return obj;
        }
        l();
        return null;
    }

    public void q0(int i2) {
        b().c = i2;
    }

    public final Resources r() {
        return h0().getResources();
    }

    public void r0(@SuppressLint({"UnknownNullness"}) Intent intent) {
        n<?> nVar = this.w;
        if (nVar != null) {
            nVar.l(this, intent, -1, null);
            return;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " not attached to Activity"));
    }

    public Object s() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        Object obj = aVar.f;
        if (obj != X) {
            return obj;
        }
        j();
        return null;
    }

    public void s0(@SuppressLint({"UnknownNullness"}) Intent intent, int i2) {
        n<?> nVar = this.w;
        if (nVar != null) {
            nVar.l(this, intent, i2, null);
            return;
        }
        throw new IllegalStateException(o0.b.a.a.a.g("Fragment ", this, " not attached to Activity"));
    }

    public Object t() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        Objects.requireNonNull(aVar);
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("}");
        sb.append(" (");
        sb.append(this.i);
        sb.append(")");
        if (this.z != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.z));
        }
        if (this.B != null) {
            sb.append(" ");
            sb.append(this.B);
        }
        sb.append('}');
        return sb.toString();
    }

    public Object u() {
        a aVar = this.L;
        if (aVar == null) {
            return null;
        }
        Object obj = aVar.h;
        if (obj != X) {
            return obj;
        }
        t();
        return null;
    }

    public int v() {
        a aVar = this.L;
        if (aVar == null) {
            return 0;
        }
        return aVar.c;
    }

    public final String w(int i2) {
        return r().getString(i2);
    }

    public final void x() {
        this.S = new k(this);
        this.V = new u0.v.b(this);
        this.S.a(new h() {
            /* class androidx.fragment.app.Fragment.AnonymousClass2 */

            @Override // u0.o.h
            public void d(j jVar, e.a aVar) {
                View view;
                if (aVar == e.a.ON_STOP && (view = Fragment.this.I) != null) {
                    view.cancelPendingInputEvents();
                }
            }
        });
    }

    public final boolean y() {
        return this.w != null && this.o;
    }

    public boolean z() {
        a aVar = this.L;
        if (aVar == null) {
            return false;
        }
        return aVar.j;
    }
}
