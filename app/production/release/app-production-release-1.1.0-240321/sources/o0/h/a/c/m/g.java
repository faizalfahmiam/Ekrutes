package o0.h.a.c.m;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.karumi.dexter.R;
import u0.h.j.l;
import u0.t.b.p;

public final class g<S> extends x<S> {
    public static final /* synthetic */ int j0 = 0;
    public int Z;
    public d<S> a0;
    public a b0;
    public s c0;
    public e d0;
    public c e0;
    public RecyclerView f0;
    public RecyclerView g0;
    public View h0;
    public View i0;

    public class a implements Runnable {
        public final /* synthetic */ int f;

        public a(int i) {
            this.f = i;
        }

        public void run() {
            g.this.g0.smoothScrollToPosition(this.f);
        }
    }

    public class b extends u0.h.j.a {
        public b(g gVar) {
        }

        @Override // u0.h.j.a
        public void d(View view, u0.h.j.v.b bVar) {
            this.a.onInitializeAccessibilityNodeInfo(view, bVar.a);
            bVar.i(null);
        }
    }

    public class c extends y {
        public final /* synthetic */ int G;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.G = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void Z0(RecyclerView.a0 a0Var, int[] iArr) {
            if (this.G == 0) {
                iArr[0] = g.this.g0.getWidth();
                iArr[1] = g.this.g0.getWidth();
                return;
            }
            iArr[0] = g.this.g0.getHeight();
            iArr[1] = g.this.g0.getHeight();
        }
    }

    public class d implements f {
        public d() {
        }
    }

    public enum e {
        DAY,
        YEAR
    }

    public interface f {
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Bundle bundle) {
        super.I(bundle);
        if (bundle == null) {
            bundle = this.j;
        }
        this.Z = bundle.getInt("THEME_RES_ID_KEY");
        this.a0 = (d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.b0 = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.c0 = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(h(), this.Z);
        this.e0 = new c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        s sVar = this.b0.f;
        if (o.y0(contextThemeWrapper)) {
            i2 = R.layout.mtrl_calendar_vertical;
            i = 1;
        } else {
            i2 = R.layout.mtrl_calendar_horizontal;
            i = 0;
        }
        View inflate = cloneInContext.inflate(i2, viewGroup, false);
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        l.q(gridView, new b(this));
        gridView.setAdapter((ListAdapter) new f());
        gridView.setNumColumns(sVar.j);
        gridView.setEnabled(false);
        this.g0 = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        this.g0.setLayoutManager(new c(h(), i, false, i));
        this.g0.setTag("MONTHS_VIEW_GROUP_TAG");
        v vVar = new v(contextThemeWrapper, this.a0, this.b0, new d());
        this.g0.setAdapter(vVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f0.setAdapter(new c0(this));
            this.f0.addItemDecoration(new h(this));
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            l.q(materialButton, new i(this));
            MaterialButton materialButton2 = (MaterialButton) inflate.findViewById(R.id.month_navigation_previous);
            materialButton2.setTag("NAVIGATION_PREV_TAG");
            MaterialButton materialButton3 = (MaterialButton) inflate.findViewById(R.id.month_navigation_next);
            materialButton3.setTag("NAVIGATION_NEXT_TAG");
            this.h0 = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.i0 = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            w0(e.DAY);
            materialButton.setText(this.c0.g);
            this.g0.addOnScrollListener(new j(this, vVar, materialButton));
            materialButton.setOnClickListener(new k(this));
            materialButton3.setOnClickListener(new l(this, vVar));
            materialButton2.setOnClickListener(new m(this, vVar));
        }
        if (!o.y0(contextThemeWrapper)) {
            new p().b(this.g0);
        }
        this.g0.scrollToPosition(vVar.m(this.c0));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void Y(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.Z);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.a0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.b0);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.c0);
    }

    public LinearLayoutManager t0() {
        return (LinearLayoutManager) this.g0.getLayoutManager();
    }

    public final void u0(int i) {
        this.g0.post(new a(i));
    }

    public void v0(s sVar) {
        RecyclerView recyclerView;
        int i;
        v vVar = (v) this.g0.getAdapter();
        int C = vVar.c.f.C(sVar);
        int m = C - vVar.m(this.c0);
        boolean z = true;
        boolean z2 = Math.abs(m) > 3;
        if (m <= 0) {
            z = false;
        }
        this.c0 = sVar;
        if (!z2 || !z) {
            if (z2) {
                recyclerView = this.g0;
                i = C + 3;
            }
            u0(C);
        }
        recyclerView = this.g0;
        i = C - 3;
        recyclerView.scrollToPosition(i);
        u0(C);
    }

    public void w0(e eVar) {
        this.d0 = eVar;
        if (eVar == e.YEAR) {
            this.f0.getLayoutManager().M0(((c0) this.f0.getAdapter()).l(this.c0.i));
            this.h0.setVisibility(0);
            this.i0.setVisibility(8);
        } else if (eVar == e.DAY) {
            this.h0.setVisibility(8);
            this.i0.setVisibility(0);
            v0(this.c0);
        }
    }
}
