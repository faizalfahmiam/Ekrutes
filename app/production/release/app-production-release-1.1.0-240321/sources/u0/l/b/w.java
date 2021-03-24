package u0.l.b;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import java.util.Objects;
import u0.o.e;

public class w {
    public final p a;
    public final Fragment b;
    public int c = -1;

    public w(p pVar, Fragment fragment) {
        this.a = pVar;
        this.b = fragment;
    }

    public w(p pVar, Fragment fragment, v vVar) {
        this.a = pVar;
        this.b = fragment;
        fragment.h = null;
        fragment.u = 0;
        fragment.r = false;
        fragment.o = false;
        Fragment fragment2 = fragment.k;
        fragment.l = fragment2 != null ? fragment2.i : null;
        fragment.k = null;
        Bundle bundle = vVar.r;
        fragment.g = bundle == null ? new Bundle() : bundle;
    }

    public w(p pVar, ClassLoader classLoader, m mVar, v vVar) {
        this.a = pVar;
        Fragment a2 = mVar.a(classLoader, vVar.f);
        this.b = a2;
        Bundle bundle = vVar.o;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a2.m0(vVar.o);
        a2.i = vVar.g;
        a2.q = vVar.h;
        a2.s = true;
        a2.z = vVar.i;
        a2.A = vVar.j;
        a2.B = vVar.k;
        a2.E = vVar.l;
        a2.p = vVar.m;
        a2.D = vVar.n;
        a2.C = vVar.p;
        a2.R = e.b.values()[vVar.q];
        Bundle bundle2 = vVar.r;
        a2.g = bundle2 == null ? new Bundle() : bundle2;
        if (q.N(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + a2);
        }
    }

    public void a(ClassLoader classLoader) {
        Bundle bundle = this.b.g;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            Fragment fragment = this.b;
            fragment.h = fragment.g.getSparseParcelableArray("android:view_state");
            Fragment fragment2 = this.b;
            fragment2.l = fragment2.g.getString("android:target_state");
            Fragment fragment3 = this.b;
            if (fragment3.l != null) {
                fragment3.m = fragment3.g.getInt("android:target_req_state", 0);
            }
            Fragment fragment4 = this.b;
            Objects.requireNonNull(fragment4);
            fragment4.K = fragment4.g.getBoolean("android:user_visible_hint", true);
            Fragment fragment5 = this.b;
            if (!fragment5.K) {
                fragment5.J = true;
            }
        }
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        Fragment fragment = this.b;
        fragment.Y(bundle);
        fragment.V.b(bundle);
        Parcelable d0 = fragment.x.d0();
        if (d0 != null) {
            bundle.putParcelable("android:support:fragments", d0);
        }
        this.a.j(this.b, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.b.I != null) {
            c();
        }
        if (this.b.h != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.b.h);
        }
        if (!this.b.K) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.b.K);
        }
        return bundle;
    }

    public void c() {
        if (this.b.I != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.b.I.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.b.h = sparseArray;
            }
        }
    }
}
