package com.csdev.ekrutes.industriui.menuindustri;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.d.o.a;
import o0.a.a.d.r.b;
import o0.a.a.e.h.g;
import p0.q;
import p0.v.c;
import p0.z.c.i;
import u0.l.b.e;
import u0.o.k;

public final class MenuIndustriFragment extends g {
    public a Y;
    public ArrayList<Fragment> Z;
    public int a0 = 1;
    public HashMap b0;

    public static final void w0(MenuIndustriFragment menuIndustriFragment, boolean z, boolean z2, boolean z3) {
        Objects.requireNonNull(menuIndustriFragment);
        if (z2) {
            ConstraintLayout constraintLayout = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_home);
            i.b(constraintLayout, "cl_item_home");
            Context h = menuIndustriFragment.h();
            if (h != null) {
                Object obj = u0.h.c.a.a;
                constraintLayout.setBackground(h.getDrawable(R.drawable.bg_rounded_menu));
                ConstraintLayout constraintLayout2 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_job);
                i.b(constraintLayout2, "cl_item_job");
                constraintLayout2.setBackground(null);
            } else {
                throw new q("null cannot be cast to non-null type android.content.Context");
            }
        } else if (z) {
            ConstraintLayout constraintLayout3 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_home);
            i.b(constraintLayout3, "cl_item_home");
            constraintLayout3.setBackground(null);
            ConstraintLayout constraintLayout4 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_job);
            i.b(constraintLayout4, "cl_item_job");
            Context h2 = menuIndustriFragment.h();
            if (h2 != null) {
                Object obj2 = u0.h.c.a.a;
                constraintLayout4.setBackground(h2.getDrawable(R.drawable.bg_rounded_menu));
            } else {
                throw new q("null cannot be cast to non-null type android.content.Context");
            }
        } else if (z3) {
            ConstraintLayout constraintLayout5 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_home);
            i.b(constraintLayout5, "cl_item_home");
            constraintLayout5.setBackground(null);
            ConstraintLayout constraintLayout6 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_job);
            i.b(constraintLayout6, "cl_item_job");
            constraintLayout6.setBackground(null);
            ConstraintLayout constraintLayout7 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_test);
            i.b(constraintLayout7, "cl_item_test");
            Context h3 = menuIndustriFragment.h();
            if (h3 != null) {
                Object obj3 = u0.h.c.a.a;
                constraintLayout7.setBackground(h3.getDrawable(R.drawable.bg_rounded_menu));
                return;
            }
            throw new q("null cannot be cast to non-null type android.content.Context");
        } else {
            return;
        }
        ConstraintLayout constraintLayout8 = (ConstraintLayout) menuIndustriFragment.v0(R.id.cl_item_test);
        i.b(constraintLayout8, "cl_item_test");
        constraintLayout8.setBackground(null);
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(R.layout.menu_industri_fragment, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, o0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.b0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.b0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void u0() {
        int i = this.a0;
        if (i == 0) {
            e e = e();
            if (e != null) {
                u0.q.a.a.a((MainIndustriActivity) e).c(new Intent("jobtalent"));
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
            }
        } else if (i == 1) {
            e e2 = e();
            if (e2 != null) {
                u0.q.a.a.a((MainIndustriActivity) e2).c(new Intent("hometalent"));
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
            }
        } else if (i == 2) {
            e e3 = e();
            if (e3 != null) {
                u0.q.a.a.a((MainIndustriActivity) e3).c(new Intent("testtalent"));
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
            }
        }
        ArrayList<Fragment> arrayList = new ArrayList<>(new c(new Fragment[]{new o0.a.a.d.h.c(), new o0.a.a.d.g.a(), new b()}, true));
        this.Z = arrayList;
        u0.l.b.q g = g();
        i.b(g, "childFragmentManager");
        k kVar = this.S;
        i.b(kVar, "lifecycle");
        this.Y = new a(arrayList, g, kVar);
        ViewPager2 viewPager2 = (ViewPager2) v0(R.id.vp_main_industri);
        i.b(viewPager2, "vp_main_industri");
        a aVar = this.Y;
        if (aVar != null) {
            viewPager2.setAdapter(aVar);
            ViewPager2 viewPager22 = (ViewPager2) v0(R.id.vp_main_industri);
            i.b(viewPager22, "vp_main_industri");
            viewPager22.setUserInputEnabled(false);
            ((ViewPager2) v0(R.id.vp_main_industri)).c(1, false);
            ((ConstraintLayout) v0(R.id.cl_job)).setOnClickListener(new v(0, this));
            ((ConstraintLayout) v0(R.id.cl_home)).setOnClickListener(new v(1, this));
            ((ConstraintLayout) v0(R.id.cl_test)).setOnClickListener(new v(2, this));
            return;
        }
        i.g("adapterTalent");
        throw null;
    }

    public View v0(int i) {
        if (this.b0 == null) {
            this.b0 = new HashMap();
        }
        View view = (View) this.b0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.I;
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.b0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }
}
