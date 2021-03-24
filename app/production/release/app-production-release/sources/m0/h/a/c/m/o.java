package m0.h.a.c.m;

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
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicInteger;
import m0.h.a.c.m.a;
import m0.h.a.c.w.g;
import m0.h.a.c.w.j;
import s0.h.j.l;

public final class o<S> extends s0.l.b.c {
    public static final /* synthetic */ int D0 = 0;
    public CheckableImageButton A0;
    public g B0;
    public Button C0;

    /* renamed from: m0  reason: collision with root package name */
    public final LinkedHashSet<q<? super S>> f47m0 = new LinkedHashSet<>();

    /* renamed from: n0  reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f48n0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnCancelListener> o0 = new LinkedHashSet<>();
    public final LinkedHashSet<DialogInterface.OnDismissListener> p0 = new LinkedHashSet<>();

    /* renamed from: q0  reason: collision with root package name */
    public int f49q0;

    /* renamed from: r0  reason: collision with root package name */
    public d<S> f50r0;

    /* renamed from: s0  reason: collision with root package name */
    public x<S> f51s0;

    /* renamed from: t0  reason: collision with root package name */
    public a f52t0;

    /* renamed from: u0  reason: collision with root package name */
    public g<S> f53u0;

    /* renamed from: v0  reason: collision with root package name */
    public int f54v0;

    /* renamed from: w0  reason: collision with root package name */
    public CharSequence f55w0;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f56x0;

    /* renamed from: y0  reason: collision with root package name */
    public int f57y0;

    /* renamed from: z0  reason: collision with root package name */
    public TextView f58z0;

    public class a implements View.OnClickListener {
        public a() {
        }

        public void onClick(View view) {
            Iterator<q<? super S>> it = o.this.f47m0.iterator();
            while (it.hasNext()) {
                it.next().a(o.this.f50r0.t());
            }
            o.this.t0(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        public void onClick(View view) {
            Iterator<View.OnClickListener> it = o.this.f48n0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            o.this.t0(false, false);
        }
    }

    public class c extends w<S> {
        public c() {
        }

        @Override // m0.h.a.c.m.w
        public void a(S s) {
            o oVar = o.this;
            int i = o.D0;
            oVar.A0();
            o oVar2 = o.this;
            oVar2.C0.setEnabled(oVar2.f50r0.n());
        }
    }

    public static int x0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166148);
        int i = s.z().j;
        int dimensionPixelSize = resources.getDimensionPixelSize(2131166154) * i;
        return ((i - 1) * resources.getDimensionPixelOffset(2131166168)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean y0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(m0.h.a.c.a.x(context, 2130969189, g.class.getCanonicalName()), new int[]{16843277});
        boolean z = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    public final void A0() {
        String f = this.f50r0.f(h());
        this.f58z0.setContentDescription(String.format(w(2131886168), f));
        this.f58z0.setText(f);
    }

    public final void B0(CheckableImageButton checkableImageButton) {
        this.A0.setContentDescription(checkableImageButton.getContext().getString(this.A0.isChecked() ? 2131886193 : 2131886195));
    }

    @Override // androidx.fragment.app.Fragment, s0.l.b.c
    public final void I(Bundle bundle) {
        super.I(bundle);
        if (bundle == null) {
            bundle = this.j;
        }
        this.f49q0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f50r0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f52t0 = (a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f54v0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f55w0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f57y0 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f56x0 ? 2131558521 : 2131558520, viewGroup);
        Context context = inflate.getContext();
        if (this.f56x0) {
            inflate.findViewById(2131362272).setLayoutParams(new LinearLayout.LayoutParams(x0(context), -2));
        } else {
            View findViewById = inflate.findViewById(2131362273);
            View findViewById2 = inflate.findViewById(2131362272);
            findViewById.setLayoutParams(new LinearLayout.LayoutParams(x0(context), -1));
            Resources resources = h0().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(2131166170) + resources.getDimensionPixelOffset(2131166172) + resources.getDimensionPixelSize(2131166171);
            int dimensionPixelSize = resources.getDimensionPixelSize(2131166155);
            int i = t.j;
            findViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(2131166169) * (i - 1)) + (resources.getDimensionPixelSize(2131166150) * i) + resources.getDimensionPixelOffset(2131166147));
        }
        TextView textView = (TextView) inflate.findViewById(2131362284);
        this.f58z0 = textView;
        AtomicInteger atomicInteger = l.a;
        textView.setAccessibilityLiveRegion(1);
        this.A0 = (CheckableImageButton) inflate.findViewById(2131362286);
        TextView textView2 = (TextView) inflate.findViewById(2131362290);
        CharSequence charSequence = this.f55w0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f54v0);
        }
        this.A0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.A0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842912}, s0.b.d.a.a.b(context, 2131230991));
        stateListDrawable.addState(new int[0], s0.b.d.a.a.b(context, 2131230993));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.A0.setChecked(this.f57y0 != 0);
        l.q(this.A0, null);
        B0(this.A0);
        this.A0.setOnClickListener(new p(this));
        this.C0 = (Button) inflate.findViewById(2131362005);
        if (this.f50r0.n()) {
            this.C0.setEnabled(true);
        } else {
            this.C0.setEnabled(false);
        }
        this.C0.setTag("CONFIRM_BUTTON_TAG");
        this.C0.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(2131361924);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment, s0.l.b.c
    public final void Y(Bundle bundle) {
        super.Y(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f49q0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f50r0);
        a.b bVar = new a.b(this.f52t0);
        s sVar = this.f53u0.c0;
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
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f54v0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f55w0);
    }

    @Override // androidx.fragment.app.Fragment, s0.l.b.c
    public void Z() {
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            this.j0 = false;
            dialog.show();
        }
        Window window = v0().getWindow();
        if (this.f56x0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.B0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = r().getDimensionPixelOffset(2131166156);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.B0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new m0.h.a.c.n.a(v0(), rect));
        }
        z0();
    }

    @Override // androidx.fragment.app.Fragment, s0.l.b.c
    public void a0() {
        this.f51s0.Y.clear();
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // s0.l.b.c
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.o0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // s0.l.b.c
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.p0.iterator();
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

    @Override // s0.l.b.c
    public final Dialog u0(Bundle bundle) {
        Context h0 = h0();
        Context h02 = h0();
        int i = this.f49q0;
        if (i == 0) {
            i = this.f50r0.j(h02);
        }
        Dialog dialog = new Dialog(h0, i);
        Context context = dialog.getContext();
        this.f56x0 = y0(context);
        int x = m0.h.a.c.a.x(context, 2130968788, o.class.getCanonicalName());
        g gVar = new g(j.b(context, null, 2130969189, 2131952280, new m0.h.a.c.w.a((float) 0)).a());
        this.B0 = gVar;
        gVar.f.b = new m0.h.a.c.o.a(context);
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
        d<S> dVar = this.f50r0;
        Context h0 = h0();
        int i = this.f49q0;
        if (i == 0) {
            i = this.f50r0.j(h0);
        }
        a aVar = this.f52t0;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.h);
        gVar.m0(bundle);
        this.f53u0 = gVar;
        if (this.A0.isChecked()) {
            d<S> dVar2 = this.f50r0;
            a aVar2 = this.f52t0;
            xVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            xVar.m0(bundle2);
        } else {
            xVar = this.f53u0;
        }
        this.f51s0 = xVar;
        A0();
        s0.l.b.a aVar3 = new s0.l.b.a(g());
        aVar3.g(2131362272, this.f51s0, null, 2);
        aVar3.d();
        x<S> xVar2 = this.f51s0;
        xVar2.Y.add(new c());
    }
}
