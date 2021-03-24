package defpackage;

import android.content.Intent;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.csdev.ekrutes.industriui.menuindustri.MenuIndustriFragment;
import com.karumi.dexter.R;
import p0.q;
import u0.l.b.e;
import u0.q.a.a;

/* renamed from: v  reason: default package */
/* compiled from: java-style lambda group */
public final class v implements View.OnClickListener {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public v(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    public final void onClick(View view) {
        int i = this.f;
        if (i == 0) {
            MenuIndustriFragment menuIndustriFragment = (MenuIndustriFragment) this.g;
            menuIndustriFragment.a0 = 0;
            e e = menuIndustriFragment.e();
            if (e != null) {
                a.a((MainIndustriActivity) e).c(new Intent("jobtalent"));
                ((ViewPager2) ((MenuIndustriFragment) this.g).v0(R.id.vp_main_industri)).c(0, false);
                MenuIndustriFragment.w0((MenuIndustriFragment) this.g, true, false, false);
                return;
            }
            throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
        } else if (i == 1) {
            MenuIndustriFragment menuIndustriFragment2 = (MenuIndustriFragment) this.g;
            menuIndustriFragment2.a0 = 1;
            e e2 = menuIndustriFragment2.e();
            if (e2 != null) {
                a.a((MainIndustriActivity) e2).c(new Intent("hometalent"));
                ((ViewPager2) ((MenuIndustriFragment) this.g).v0(R.id.vp_main_industri)).c(1, false);
                MenuIndustriFragment.w0((MenuIndustriFragment) this.g, false, true, false);
                return;
            }
            throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
        } else if (i == 2) {
            MenuIndustriFragment menuIndustriFragment3 = (MenuIndustriFragment) this.g;
            menuIndustriFragment3.a0 = 2;
            e e3 = menuIndustriFragment3.e();
            if (e3 != null) {
                a.a((MainIndustriActivity) e3).c(new Intent("testtalent"));
                ((ViewPager2) ((MenuIndustriFragment) this.g).v0(R.id.vp_main_industri)).c(2, false);
                MenuIndustriFragment.w0((MenuIndustriFragment) this.g, false, false, true);
                return;
            }
            throw new q("null cannot be cast to non-null type com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity");
        } else {
            throw null;
        }
    }
}
