package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import p0.z.c.i;
import u0.b0.b.c;
import u0.b0.b.d;
import u0.b0.b.f;
import u0.b0.b.g;
import u0.h.j.l;
import u0.l.b.p;
import u0.l.b.q;
import u0.l.b.w;
import u0.o.e;
import u0.o.h;
import u0.o.j;
import u0.o.k;

public abstract class FragmentStateAdapter extends RecyclerView.g<f> implements g {
    public final e c;
    public final q d;
    public final u0.e.e<Fragment> e = new u0.e.e<>();
    public final u0.e.e<Fragment.d> f = new u0.e.e<>();
    public final u0.e.e<Integer> g = new u0.e.e<>();
    public b h;
    public boolean i = false;
    public boolean j = false;

    public static abstract class a extends RecyclerView.i {
        public a(u0.b0.b.a aVar) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void c(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public final void d(int i, int i2) {
            a();
        }
    }

    public class b {
        public ViewPager2.e a;
        public RecyclerView.i b;
        public h c;
        public ViewPager2 d;
        public long e = -1;

        public b() {
        }

        public final ViewPager2 a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void b(boolean z) {
            int currentItem;
            Fragment k;
            if (!FragmentStateAdapter.this.s() && this.d.getScrollState() == 0 && !FragmentStateAdapter.this.e.n() && FragmentStateAdapter.this.c() != 0 && (currentItem = this.d.getCurrentItem()) < FragmentStateAdapter.this.c()) {
                Objects.requireNonNull(FragmentStateAdapter.this);
                long j = (long) currentItem;
                if ((j != this.e || z) && (k = FragmentStateAdapter.this.e.k(j)) != null && k.y()) {
                    this.e = j;
                    u0.l.b.a aVar = new u0.l.b.a(FragmentStateAdapter.this.d);
                    Fragment fragment = null;
                    for (int i = 0; i < FragmentStateAdapter.this.e.r(); i++) {
                        long o = FragmentStateAdapter.this.e.o(i);
                        Fragment s = FragmentStateAdapter.this.e.s(i);
                        if (s.y()) {
                            if (o != this.e) {
                                aVar.o(s, e.b.STARTED);
                            } else {
                                fragment = s;
                            }
                            boolean z2 = o == this.e;
                            if (s.F != z2) {
                                s.F = z2;
                            }
                        }
                    }
                    if (fragment != null) {
                        aVar.o(fragment, e.b.RESUMED);
                    }
                    if (!aVar.a.isEmpty()) {
                        aVar.d();
                    }
                }
            }
        }
    }

    public FragmentStateAdapter(q qVar, e eVar) {
        this.d = qVar;
        this.c = eVar;
        if (!this.a.a()) {
            this.b = true;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public static boolean o(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    @Override // u0.b0.b.g
    public final Parcelable a() {
        Bundle bundle = new Bundle(this.f.r() + this.e.r());
        for (int i2 = 0; i2 < this.e.r(); i2++) {
            long o = this.e.o(i2);
            Fragment k = this.e.k(o);
            if (k != null && k.y()) {
                String e2 = o0.b.a.a.a.e("f#", o);
                q qVar = this.d;
                Objects.requireNonNull(qVar);
                if (k.v == qVar) {
                    bundle.putString(e2, k.i);
                } else {
                    qVar.l0(new IllegalStateException(o0.b.a.a.a.g("Fragment ", k, " is not currently in the FragmentManager")));
                    throw null;
                }
            }
        }
        for (int i3 = 0; i3 < this.f.r(); i3++) {
            long o2 = this.f.o(i3);
            if (m(o2)) {
                bundle.putParcelable(o0.b.a.a.a.e("s#", o2), this.f.k(o2));
            }
        }
        return bundle;
    }

    @Override // u0.b0.b.g
    public final void b(Parcelable parcelable) {
        if (!this.f.n() || !this.e.n()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (o(str, "f#")) {
                long parseLong = Long.parseLong(str.substring(2));
                q qVar = this.d;
                Objects.requireNonNull(qVar);
                String string = bundle.getString(str);
                Fragment fragment = null;
                if (string != null) {
                    Fragment e2 = qVar.c.e(string);
                    if (e2 != null) {
                        fragment = e2;
                    } else {
                        qVar.l0(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
                        throw null;
                    }
                }
                this.e.p(parseLong, fragment);
            } else if (o(str, "s#")) {
                long parseLong2 = Long.parseLong(str.substring(2));
                Fragment.d dVar = (Fragment.d) bundle.getParcelable(str);
                if (m(parseLong2)) {
                    this.f.p(parseLong2, dVar);
                }
            } else {
                throw new IllegalArgumentException(o0.b.a.a.a.h("Unexpected key in savedState: ", str));
            }
        }
        if (!this.e.n()) {
            this.j = true;
            this.i = true;
            n();
            final Handler handler = new Handler(Looper.getMainLooper());
            final c cVar = new c(this);
            this.c.a(new h(this) {
                /* class androidx.viewpager2.adapter.FragmentStateAdapter.AnonymousClass5 */

                @Override // u0.o.h
                public void d(j jVar, e.a aVar) {
                    if (aVar == e.a.ON_DESTROY) {
                        handler.removeCallbacks(cVar);
                        ((k) jVar.a()).a.j(this);
                    }
                }
            });
            handler.postDelayed(cVar, 10000);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long d(int i2) {
        return (long) i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void e(RecyclerView recyclerView) {
        if (this.h == null) {
            b bVar = new b();
            this.h = bVar;
            ViewPager2 a2 = bVar.a(recyclerView);
            bVar.d = a2;
            d dVar = new d(bVar);
            bVar.a = dVar;
            a2.h.a.add(dVar);
            u0.b0.b.e eVar = new u0.b0.b.e(bVar);
            bVar.b = eVar;
            FragmentStateAdapter.this.a.registerObserver(eVar);
            FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3 = new FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3(bVar);
            bVar.c = fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3;
            FragmentStateAdapter.this.c.a(fragmentStateAdapter$FragmentMaxLifecycleEnforcer$3);
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(f fVar, int i2) {
        Bundle bundle;
        f fVar2 = fVar;
        long j2 = fVar2.e;
        int id = ((FrameLayout) fVar2.a).getId();
        Long p = p(id);
        if (!(p == null || p.longValue() == j2)) {
            r(p.longValue());
            this.g.q(p.longValue());
        }
        this.g.p(j2, Integer.valueOf(id));
        long j3 = (long) i2;
        if (!this.e.e(j3)) {
            Fragment fragment = ((o0.a.a.d.o.a) this).k.get(i2);
            i.b(fragment, "fragmentList[position]");
            Fragment fragment2 = fragment;
            Fragment.d k = this.f.k(j3);
            if (fragment2.v == null) {
                if (k == null || (bundle = k.f) == null) {
                    bundle = null;
                }
                fragment2.g = bundle;
                this.e.p(j3, fragment2);
            } else {
                throw new IllegalStateException("Fragment already added");
            }
        }
        FrameLayout frameLayout = (FrameLayout) fVar2.a;
        AtomicInteger atomicInteger = l.a;
        if (frameLayout.isAttachedToWindow()) {
            if (frameLayout.getParent() == null) {
                frameLayout.addOnLayoutChangeListener(new u0.b0.b.a(this, frameLayout, fVar2));
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        n();
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public f g(ViewGroup viewGroup, int i2) {
        int i3 = f.t;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AtomicInteger atomicInteger = l.a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new f(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void h(RecyclerView recyclerView) {
        b bVar = this.h;
        ViewPager2 a2 = bVar.a(recyclerView);
        a2.h.a.remove(bVar.a);
        FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
        fragmentStateAdapter.a.unregisterObserver(bVar.b);
        e eVar = FragmentStateAdapter.this.c;
        ((k) eVar).a.j(bVar.c);
        bVar.d = null;
        this.h = null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public /* bridge */ /* synthetic */ boolean i(f fVar) {
        return true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void j(f fVar) {
        q(fVar);
        n();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void k(f fVar) {
        Long p = p(((FrameLayout) fVar.a).getId());
        if (p != null) {
            r(p.longValue());
            this.g.q(p.longValue());
        }
    }

    public void l(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        } else if (view.getParent() != frameLayout) {
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
        }
    }

    public boolean m(long j2) {
        return j2 >= 0 && j2 < ((long) c());
    }

    public void n() {
        Fragment m;
        View view;
        if (this.j && !s()) {
            u0.e.c cVar = new u0.e.c(0);
            for (int i2 = 0; i2 < this.e.r(); i2++) {
                long o = this.e.o(i2);
                if (!m(o)) {
                    cVar.add(Long.valueOf(o));
                    this.g.q(o);
                }
            }
            if (!this.i) {
                this.j = false;
                for (int i3 = 0; i3 < this.e.r(); i3++) {
                    long o2 = this.e.o(i3);
                    boolean z = true;
                    if (!this.g.e(o2) && ((m = this.e.m(o2, null)) == null || (view = m.I) == null || view.getParent() == null)) {
                        z = false;
                    }
                    if (!z) {
                        cVar.add(Long.valueOf(o2));
                    }
                }
            }
            Iterator it = cVar.iterator();
            while (it.hasNext()) {
                r(((Long) it.next()).longValue());
            }
        }
    }

    public final Long p(int i2) {
        Long l = null;
        for (int i3 = 0; i3 < this.g.r(); i3++) {
            if (this.g.s(i3).intValue() == i2) {
                if (l == null) {
                    l = Long.valueOf(this.g.o(i3));
                } else {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
            }
        }
        return l;
    }

    public void q(final f fVar) {
        Fragment k = this.e.k(fVar.e);
        if (k != null) {
            FrameLayout frameLayout = (FrameLayout) fVar.a;
            View view = k.I;
            if (!k.y() && view != null) {
                throw new IllegalStateException("Design assumption violated.");
            } else if (k.y() && view == null) {
                this.d.l.a.add(new p.a(new u0.b0.b.b(this, k, frameLayout), false));
            } else if (!k.y() || view.getParent() == null) {
                if (k.y()) {
                    l(view, frameLayout);
                } else if (!s()) {
                    this.d.l.a.add(new p.a(new u0.b0.b.b(this, k, frameLayout), false));
                    u0.l.b.a aVar = new u0.l.b.a(this.d);
                    StringBuilder s = o0.b.a.a.a.s("f");
                    s.append(fVar.e);
                    aVar.g(0, k, s.toString(), 1);
                    aVar.o(k, e.b.STARTED);
                    aVar.d();
                    this.h.b(false);
                } else if (!this.d.v) {
                    this.c.a(new h() {
                        /* class androidx.viewpager2.adapter.FragmentStateAdapter.AnonymousClass2 */

                        @Override // u0.o.h
                        public void d(j jVar, e.a aVar) {
                            if (!FragmentStateAdapter.this.s()) {
                                ((k) jVar.a()).a.j(this);
                                AtomicInteger atomicInteger = l.a;
                                if (((FrameLayout) fVar.a).isAttachedToWindow()) {
                                    FragmentStateAdapter.this.q(fVar);
                                }
                            }
                        }
                    });
                }
            } else if (view.getParent() != frameLayout) {
                l(view, frameLayout);
            }
        } else {
            throw new IllegalStateException("Design assumption violated.");
        }
    }

    public final void r(long j2) {
        Bundle b2;
        ViewParent parent;
        Fragment.d dVar = null;
        Fragment m = this.e.m(j2, null);
        if (m != null) {
            View view = m.I;
            if (!(view == null || (parent = view.getParent()) == null)) {
                ((FrameLayout) parent).removeAllViews();
            }
            if (!m(j2)) {
                this.f.q(j2);
            }
            if (!m.y()) {
                this.e.q(j2);
            } else if (s()) {
                this.j = true;
            } else {
                if (m.y() && m(j2)) {
                    u0.e.e<Fragment.d> eVar = this.f;
                    q qVar = this.d;
                    w wVar = qVar.c.b.get(m.i);
                    if (wVar == null || !wVar.b.equals(m)) {
                        qVar.l0(new IllegalStateException(o0.b.a.a.a.g("Fragment ", m, " is not currently in the FragmentManager")));
                        throw null;
                    }
                    if (wVar.b.f > -1 && (b2 = wVar.b()) != null) {
                        dVar = new Fragment.d(b2);
                    }
                    eVar.p(j2, dVar);
                }
                u0.l.b.a aVar = new u0.l.b.a(this.d);
                aVar.n(m);
                aVar.d();
                this.e.q(j2);
            }
        }
    }

    public boolean s() {
        return this.d.R();
    }
}
