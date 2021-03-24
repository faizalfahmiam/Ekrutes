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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.d.l.a;
import m0.a.a.d.o.b;
import m0.a.a.e.h.g;
import n0.q;
import n0.v.c;
import n0.z.c.i;
import s0.l.b.e;
import s0.o.k;

public final class MenuIndustriFragment extends g {
    public a Y;
    public ArrayList<Fragment> Z;
    public int a0 = 1;
    public HashMap b0;

    public static final void w0(MenuIndustriFragment menuIndustriFragment, boolean z, boolean z2, boolean z3) {
        Objects.requireNonNull(menuIndustriFragment);
        if (z2) {
            ConstraintLayout constraintLayout = (ConstraintLayout) menuIndustriFragment.v0(2131361970);
            i.b(constraintLayout, "cl_item_home");
            Context h = menuIndustriFragment.h();
            if (h != null) {
                Object obj = s0.h.c.a.a;
                constraintLayout.setBackground(h.getDrawable(2131230825));
                ConstraintLayout constraintLayout2 = (ConstraintLayout) menuIndustriFragment.v0(2131361971);
                i.b(constraintLayout2, "cl_item_job");
                constraintLayout2.setBackground(null);
            } else {
                throw new q("null cannot be cast to non-null type android.content.Context");
            }
        } else if (z) {
            ConstraintLayout constraintLayout3 = (ConstraintLayout) menuIndustriFragment.v0(2131361970);
            i.b(constraintLayout3, "cl_item_home");
            constraintLayout3.setBackground(null);
            ConstraintLayout constraintLayout4 = (ConstraintLayout) menuIndustriFragment.v0(2131361971);
            i.b(constraintLayout4, "cl_item_job");
            Context h2 = menuIndustriFragment.h();
            if (h2 != null) {
                Object obj2 = s0.h.c.a.a;
                constraintLayout4.setBackground(h2.getDrawable(2131230825));
            } else {
                throw new q("null cannot be cast to non-null type android.content.Context");
            }
        } else if (z3) {
            ConstraintLayout constraintLayout5 = (ConstraintLayout) menuIndustriFragment.v0(2131361970);
            i.b(constraintLayout5, "cl_item_home");
            constraintLayout5.setBackground(null);
            ConstraintLayout constraintLayout6 = (ConstraintLayout) menuIndustriFragment.v0(2131361971);
            i.b(constraintLayout6, "cl_item_job");
            constraintLayout6.setBackground(null);
            ConstraintLayout constraintLayout7 = (ConstraintLayout) menuIndustriFragment.v0(2131361972);
            i.b(constraintLayout7, "cl_item_test");
            Context h3 = menuIndustriFragment.h();
            if (h3 != null) {
                Object obj3 = s0.h.c.a.a;
                constraintLayout7.setBackground(h3.getDrawable(2131230825));
                return;
            }
            throw new q("null cannot be cast to non-null type android.content.Context");
        } else {
            return;
        }
        ConstraintLayout constraintLayout8 = (ConstraintLayout) menuIndustriFragment.v0(2131361972);
        i.b(constraintLayout8, "cl_item_test");
        constraintLayout8.setBackground(null);
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(2131558497, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment, m0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.b0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.b0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void u0() {
        int i = this.a0;
        if (i == 0) {
            e e = e();
            if (e != null) {
                s0.q.a.a.a((MainIndustriActivity) e).c(new Intent("jobtalent"));
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
            }
        } else if (i == 1) {
            e e2 = e();
            if (e2 != null) {
                s0.q.a.a.a((MainIndustriActivity) e2).c(new Intent("hometalent"));
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
            }
        } else if (i == 2) {
            e e3 = e();
            if (e3 != null) {
                s0.q.a.a.a((MainIndustriActivity) e3).c(new Intent("testtalent"));
            } else {
                throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
            }
        }
        ArrayList<Fragment> arrayList = new ArrayList<>(new c(new Fragment[]{new m0.a.a.d.g.a(), new m0.a.a.d.f.a(), new b()}, true));
        this.Z = arrayList;
        s0.l.b.q g = g();
        i.b(g, "childFragmentManager");
        k kVar = this.S;
        i.b(kVar, "lifecycle");
        this.Y = new a(arrayList, g, kVar);
        ViewPager2 viewPager2 = (ViewPager2) v0(2131362633);
        i.b(viewPager2, "vp_main_industri");
        a aVar = this.Y;
        if (aVar != null) {
            viewPager2.setAdapter(aVar);
            ViewPager2 viewPager22 = (ViewPager2) v0(2131362633);
            i.b(viewPager22, "vp_main_industri");
            viewPager22.setUserInputEnabled(false);
            ((ViewPager2) v0(2131362633)).c(1, false);
            ((ConstraintLayout) v0(2131361973)).setOnClickListener(new v(0, this));
            ((ConstraintLayout) v0(2131361967)).setOnClickListener(new v(1, this));
            ((ConstraintLayout) v0(2131361996)).setOnClickListener(new v(2, this));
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
