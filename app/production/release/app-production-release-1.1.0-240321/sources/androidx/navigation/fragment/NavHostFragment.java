package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.navigation.NavController;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import o0.b.a.a.a;
import u0.h.b.c;
import u0.l.b.q;
import u0.o.v;
import u0.o.w;
import u0.o.x;
import u0.s.e;
import u0.s.f;
import u0.s.g;
import u0.s.j;
import u0.s.m;
import u0.s.r;
import u0.s.s;
import u0.s.u.b;

public class NavHostFragment extends Fragment {
    public m Y;
    public Boolean Z = null;
    public View a0;
    public int b0;
    public boolean c0;

    public static NavController t0(Fragment fragment) {
        for (Fragment fragment2 = fragment; fragment2 != null; fragment2 = fragment2.y) {
            if (fragment2 instanceof NavHostFragment) {
                m mVar = ((NavHostFragment) fragment2).Y;
                if (mVar != null) {
                    return mVar;
                }
                throw new IllegalStateException("NavController is not available before onCreate()");
            }
            Fragment fragment3 = fragment2.p().q;
            if (fragment3 instanceof NavHostFragment) {
                m mVar2 = ((NavHostFragment) fragment3).Y;
                if (mVar2 != null) {
                    return mVar2;
                }
                throw new IllegalStateException("NavController is not available before onCreate()");
            }
        }
        View view = fragment.I;
        if (view != null) {
            return c.v(view);
        }
        throw new IllegalStateException(a.g("Fragment ", fragment, " does not have a NavController set"));
    }

    @Override // androidx.fragment.app.Fragment
    public void F(Context context) {
        super.F(context);
        if (this.c0) {
            u0.l.b.a aVar = new u0.l.b.a(p());
            aVar.p(this);
            aVar.c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Bundle bundle) {
        Bundle bundle2;
        v vVar;
        super.I(bundle);
        m mVar = new m(h0());
        this.Y = mVar;
        mVar.i = this;
        this.S.a(mVar.m);
        m mVar2 = this.Y;
        OnBackPressedDispatcher onBackPressedDispatcher = g0().j;
        if (mVar2.i != null) {
            mVar2.n.b();
            onBackPressedDispatcher.a(mVar2.i, mVar2.n);
            m mVar3 = this.Y;
            Boolean bool = this.Z;
            int i = 0;
            mVar3.o = bool != null && bool.booleanValue();
            mVar3.k();
            Bundle bundle3 = null;
            this.Z = null;
            m mVar4 = this.Y;
            x i2 = i();
            if (mVar4.h.isEmpty()) {
                w.a aVar = g.d;
                String canonicalName = g.class.getCanonicalName();
                if (canonicalName != null) {
                    String h = a.h("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                    v vVar2 = i2.a.get(h);
                    if (!g.class.isInstance(vVar2)) {
                        if (aVar instanceof w.b) {
                            vVar = ((w.b) aVar).c(h, g.class);
                        } else {
                            vVar = new g();
                        }
                        vVar2 = vVar;
                        v put = i2.a.put(h, vVar2);
                        if (put != null) {
                            put.g();
                        }
                    } else if (aVar instanceof w.c) {
                        ((w.c) aVar).b(vVar2);
                    }
                    mVar4.j = (g) vVar2;
                    m mVar5 = this.Y;
                    mVar5.k.a(new DialogFragmentNavigator(h0(), g()));
                    r rVar = mVar5.k;
                    Context h0 = h0();
                    q g = g();
                    int i3 = this.z;
                    if (i3 == 0 || i3 == -1) {
                        i3 = R.id.nav_host_fragment_container;
                    }
                    rVar.a(new u0.s.u.a(h0, g, i3));
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("android-support-nav:fragment:navControllerState");
                        if (bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                            this.c0 = true;
                            u0.l.b.a aVar2 = new u0.l.b.a(p());
                            aVar2.p(this);
                            aVar2.c();
                        }
                        this.b0 = bundle.getInt("android-support-nav:fragment:graphId");
                    } else {
                        bundle2 = null;
                    }
                    if (bundle2 != null) {
                        m mVar6 = this.Y;
                        Objects.requireNonNull(mVar6);
                        bundle2.setClassLoader(mVar6.a.getClassLoader());
                        mVar6.e = bundle2.getBundle("android-support-nav:controller:navigatorState");
                        mVar6.f = bundle2.getParcelableArray("android-support-nav:controller:backStack");
                        mVar6.g = bundle2.getBoolean("android-support-nav:controller:deepLinkHandled");
                    }
                    int i4 = this.b0;
                    if (i4 != 0) {
                        this.Y.j(i4, null);
                        return;
                    }
                    Bundle bundle4 = this.j;
                    if (bundle4 != null) {
                        i = bundle4.getInt("android-support-nav:fragment:graphId");
                    }
                    if (bundle4 != null) {
                        bundle3 = bundle4.getBundle("android-support-nav:fragment:startDestinationArgs");
                    }
                    if (i != 0) {
                        this.Y.j(i, bundle3);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentContainerView fragmentContainerView = new FragmentContainerView(layoutInflater.getContext());
        int i = this.z;
        if (i == 0 || i == -1) {
            i = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(i);
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void N() {
        this.G = true;
        View view = this.a0;
        if (view != null && c.v(view) == this.Y) {
            this.a0.setTag(R.id.nav_controller_view_tag, null);
        }
        this.a0 = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void S(Context context, AttributeSet attributeSet, Bundle bundle) {
        super.S(context, attributeSet, bundle);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.b);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.b0 = resourceId;
        }
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, b.c);
        if (obtainStyledAttributes2.getBoolean(0, false)) {
            this.c0 = true;
        }
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void V(boolean z) {
        m mVar = this.Y;
        if (mVar != null) {
            mVar.o = z;
            mVar.k();
            return;
        }
        this.Z = Boolean.valueOf(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void Y(Bundle bundle) {
        Bundle bundle2;
        m mVar = this.Y;
        Objects.requireNonNull(mVar);
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle3 = new Bundle();
        for (Map.Entry<String, u0.s.q<? extends j>> entry : mVar.k.a.entrySet()) {
            String key = entry.getKey();
            Bundle d = entry.getValue().d();
            if (d != null) {
                arrayList.add(key);
                bundle3.putBundle(key, d);
            }
        }
        if (!arrayList.isEmpty()) {
            bundle2 = new Bundle();
            bundle3.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle2.putBundle("android-support-nav:controller:navigatorState", bundle3);
        } else {
            bundle2 = null;
        }
        if (!mVar.h.isEmpty()) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[mVar.h.size()];
            int i = 0;
            for (e eVar : mVar.h) {
                parcelableArr[i] = new f(eVar);
                i++;
            }
            bundle2.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (mVar.g) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putBoolean("android-support-nav:controller:deepLinkHandled", mVar.g);
        }
        if (bundle2 != null) {
            bundle.putBundle("android-support-nav:fragment:navControllerState", bundle2);
        }
        if (this.c0) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i2 = this.b0;
        if (i2 != 0) {
            bundle.putInt("android-support-nav:fragment:graphId", i2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void b0(View view, Bundle bundle) {
        if (view instanceof ViewGroup) {
            view.setTag(R.id.nav_controller_view_tag, this.Y);
            if (view.getParent() != null) {
                View view2 = (View) view.getParent();
                this.a0 = view2;
                if (view2.getId() == this.z) {
                    this.a0.setTag(R.id.nav_controller_view_tag, this.Y);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("created host view " + view + " is not a ViewGroup");
    }
}
