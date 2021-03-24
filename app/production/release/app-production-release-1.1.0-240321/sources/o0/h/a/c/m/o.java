package o0.h.a.c.m;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import com.karumi.dexter.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.c.m.a;
import o0.h.a.c.w.g;
import o0.h.a.c.w.j;
import u0.h.j.l;

public final class o<S> extends u0.l.b.c {
    public static final /* synthetic */ int D0 = 0;
    public CheckableImageButton A0;
    public g B0;
    public Button C0;
    public final LinkedHashSet<q<? super S>> m0 = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> n0 = new LinkedHashSet<>();

    /* renamed from: o0  reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f37o0 = new LinkedHashSet<>();

    /* renamed from: p0  reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f38p0 = new LinkedHashSet<>();
    public int q0;
    public d<S> r0;

    /* renamed from: s0  reason: collision with root package name */
    public x<S> f39s0;

    /* renamed from: t0  reason: collision with root package name */
    public a f40t0;

    /* renamed from: u0  reason: collision with root package name */
    public g<S> f41u0;

    /* renamed from: v0  reason: collision with root package name */
    public int f42v0;

    /* renamed from: w0  reason: collision with root package name */
    public CharSequence f43w0;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f44x0;

    /* renamed from: y0  reason: collision with root package name */
    public int f45y0;

    /* renamed from: z0  reason: collision with root package name */
    public TextView f46z0;

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            Iterator<q<? super S>> it = o.this.m0.iterator();
            while (it.hasNext()) {
                it.next().a(o.this.r0.t());
            }
            o.this.t0(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            Iterator<View.OnClickListener> it = o.this.n0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            o.this.t0(false, false);
        }
    }

    public class c extends w<S> {
        public c() {
        }

        @Override // o0.h.a.c.m.w
        public void a(S s) {
            o oVar = o.this;
            int i = o.D0;
            oVar.A0();
            o oVar2 = o.this;
            oVar2.C0.setEnabled(oVar2.r0.n());
        }
    }

    public static int x0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        int i = s.z().j;
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * i;
        return ((i - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean y0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(o0.h.a.c.a.x(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), new int[]{16843277});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    public final void A0() {
        String f = this.r0.f(h());
        this.f46z0.setContentDescription(String.format(w(R.string.mtrl_picker_announce_current_selection), f));
        this.f46z0.setText(f);
    }

    public final void B0(CheckableImageButton checkableImageButton) {
        this.A0.setContentDescription(checkableImageButton.getContext().getString(this.A0.isChecked() ? R.string.mtrl_picker_toggle_to_calendar_input_mode : R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.Fragment, u0.l.b.c
    public final void I(Bundle bundle) {
        super.I(bundle);
        if (bundle == null) {
            bundle = this.j;
        }
        this.q0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.r0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f40t0 = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f42v0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f43w0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f45y0 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f44x0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = inflate.getContext();
        if (this.f44x0) {
            inflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(x0(context), -2));
        } else {
            View findViewById = inflate.findViewById(R.id.mtrl_calendar_main_pane);
            View findViewById2 = inflate.findViewById(R.id.mtrl_calendar_frame);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(x0(context), -1));
            Resources resources = h0().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
            int i = t.j;
            findViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) inflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f46z0 = textView;
        AtomicInteger atomicInteger = l.a;
        textView.setAccessibilityLiveRegion(1);
        this.A0 = (CheckableImageButton) inflate.findViewById(R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) inflate.findViewById(R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.f43w0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f42v0);
        }
        this.A0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.A0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, u0.b.d.a.a.b(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], u0.b.d.a.a.b(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.A0.setChecked(this.f45y0 != 0);
        l.q(this.A0, null);
        B0(this.A0);
        this.A0.setOnClickListener(new p(this));
        this.C0 = (Button) inflate.findViewById(R.id.confirm_button);
        if (this.r0.n()) {
            this.C0.setEnabled(true);
        } else {
            this.C0.setEnabled(false);
        }
        this.C0.setTag("CONFIRM_BUTTON_TAG");
        this.C0.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment, u0.l.b.c
    public final void Y(Bundle bundle) {
        super.Y(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.q0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.r0);
        a.b bVar = new a.b(this.f40t0);
        s sVar = this.f41u0.c0;
        if (sVar != null) {
            bVar.c = Long.valueOf(sVar.l);
        }
        if (bVar.c == null) {
            long j = s.z().l;
            long j2 = bVar.a;
            if (j2 > j || j > bVar.b) {
                j = j2;
            }
            bVar.c = Long.valueOf(j);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.d);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new a(s.y(bVar.a), s.y(bVar.b), s.y(bVar.c.longValue()), (a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY"), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f42v0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f43w0);
    }

    @Override // androidx.fragment.app.Fragment, u0.l.b.c
    public void Z() {
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            this.j0 = false;
            dialog.show();
        }
        Window window = v0().getWindow();
        if (this.f44x0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.B0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = r().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.B0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new o0.h.a.c.n.a(v0(), rect));
        }
        z0();
    }

    @Override // androidx.fragment.app.Fragment, u0.l.b.c
    public void a0() {
        this.f39s0.Y.clear();
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // u0.l.b.c
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f37o0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // u0.l.b.c
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f38p0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.I;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        if (!this.j0) {
            t0(true, true);
        }
    }

    @Override // u0.l.b.c
    public final Dialog u0(Bundle bundle) {
        Context h0 = h0();
        Context h02 = h0();
        int i = this.q0;
        if (i == 0) {
            i = this.r0.j(h02);
        }
        Dialog dialog = new Dialog(h0, i);
        Context context = dialog.getContext();
        this.f44x0 = y0(context);
        int x = o0.h.a.c.a.x(context, R.attr.colorSurface, o.class.getCanonicalName());
        g gVar = new g(j.b(context, null, R.attr.materialCalendarStyle, 2131952280, new o0.h.a.c.w.a((float) 0)).a());
        this.B0 = gVar;
        gVar.f.b = new o0.h.a.c.o.a(context);
        gVar.w();
        this.B0.p(ColorStateList.valueOf(x));
        g gVar2 = this.B0;
        View decorView = dialog.getWindow().getDecorView();
        AtomicInteger atomicInteger = l.a;
        gVar2.o(decorView.getElevation());
        return dialog;
    }

    public final void z0() {
        x<S> xVar;
        d<S> dVar = this.r0;
        Context h0 = h0();
        int i = this.q0;
        if (i == 0) {
            i = this.r0.j(h0);
        }
        a aVar = this.f40t0;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.h);
        gVar.m0(bundle);
        this.f41u0 = gVar;
        if (this.A0.isChecked()) {
            d<S> dVar2 = this.r0;
            a aVar2 = this.f40t0;
            xVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            xVar.m0(bundle2);
        } else {
            xVar = this.f41u0;
        }
        this.f39s0 = xVar;
        A0();
        u0.l.b.a aVar3 = new u0.l.b.a(g());
        aVar3.g(R.id.mtrl_calendar_frame, this.f39s0, null, 2);
        aVar3.d();
        x<S> xVar2 = this.f39s0;
        xVar2.Y.add(new c());
    }
}
