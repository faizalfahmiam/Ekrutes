package u0.b.h;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatImageView;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Objects;
import u0.b.g.i.g;
import u0.b.g.i.i;
import u0.b.g.i.k;
import u0.b.g.i.l;
import u0.b.g.i.m;
import u0.b.g.i.n;
import u0.b.g.i.p;
import u0.b.g.i.r;

public class c extends u0.b.g.i.b {
    public RunnableC0220c A;
    public b B;
    public final f C = new f();
    public d n;
    public Drawable o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public int w;
    public final SparseBooleanArray x = new SparseBooleanArray();
    public e y;
    public a z;

    public class a extends l {
        public a(Context context, r rVar, View view) {
            super(context, rVar, view, false, R.attr.actionOverflowMenuStyle, 0);
            if (!rVar.A.g()) {
                View view2 = c.this.n;
                this.f = view2 == null ? (View) c.this.m : view2;
            }
            d(c.this.C);
        }

        @Override // u0.b.g.i.l
        public void c() {
            c cVar = c.this;
            cVar.z = null;
            Objects.requireNonNull(cVar);
            super.c();
        }
    }

    public class b extends ActionMenuItemView.b {
        public b() {
        }
    }

    /* renamed from: u0.b.h.c$c  reason: collision with other inner class name */
    public class RunnableC0220c implements Runnable {
        public e f;

        public RunnableC0220c(e eVar) {
            this.f = eVar;
        }

        public void run() {
            g.a aVar;
            g gVar = c.this.h;
            if (!(gVar == null || (aVar = gVar.e) == null)) {
                aVar.b(gVar);
            }
            View view = (View) c.this.m;
            if (!(view == null || view.getWindowToken() == null || !this.f.f())) {
                c.this.y = this.f;
            }
            c.this.A = null;
        }
    }

    public class d extends AppCompatImageView implements ActionMenuView.a {

        public class a extends f0 {
            public a(View view, c cVar) {
                super(view);
            }

            @Override // u0.b.h.f0
            public p b() {
                e eVar = c.this.y;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // u0.b.h.f0
            public boolean c() {
                c.this.n();
                return true;
            }

            @Override // u0.b.h.f0
            public boolean d() {
                c cVar = c.this;
                if (cVar.A != null) {
                    return false;
                }
                cVar.g();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            u0.b.a.c(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.n();
            return true;
        }

        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    public class e extends l {
        public e(Context context, g gVar, View view, boolean z) {
            super(context, gVar, view, z, R.attr.actionOverflowMenuStyle, 0);
            this.g = 8388613;
            d(c.this.C);
        }

        @Override // u0.b.g.i.l
        public void c() {
            g gVar = c.this.h;
            if (gVar != null) {
                gVar.c(true);
            }
            c.this.y = null;
            super.c();
        }
    }

    public class f implements m.a {
        public f() {
        }

        @Override // u0.b.g.i.m.a
        public void b(g gVar, boolean z) {
            if (gVar instanceof r) {
                gVar.k().c(false);
            }
            m.a aVar = c.this.j;
            if (aVar != null) {
                aVar.b(gVar, z);
            }
        }

        @Override // u0.b.g.i.m.a
        public boolean c(g gVar) {
            c cVar = c.this;
            if (gVar == cVar.h) {
                return false;
            }
            int i = ((r) gVar).A.a;
            m.a aVar = cVar.j;
            if (aVar != null) {
                return aVar.c(gVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    public boolean a() {
        return g() | l();
    }

    @Override // u0.b.g.i.m
    public void b(g gVar, boolean z2) {
        a();
        m.a aVar = this.j;
        if (aVar != null) {
            aVar.b(gVar, z2);
        }
    }

    public View c(i iVar, View view, ViewGroup viewGroup) {
        n.a aVar;
        View actionView = iVar.getActionView();
        int i = 0;
        if (actionView == null || iVar.f()) {
            if (view instanceof n.a) {
                aVar = (n.a) view;
            } else {
                aVar = (n.a) this.i.inflate(this.l, viewGroup, false);
            }
            aVar.d(iVar, 0);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.m);
            if (this.B == null) {
                this.B = new b();
            }
            actionMenuItemView.setPopupCallback(this.B);
            actionView = (View) aVar;
        }
        if (iVar.C) {
            i = 8;
        }
        actionView.setVisibility(i);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // u0.b.g.i.m
    public void d(Context context, g gVar) {
        this.g = context;
        LayoutInflater.from(context);
        this.h = gVar;
        Resources resources = context.getResources();
        if (!this.r) {
            this.q = true;
        }
        int i = 2;
        this.s = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.u = i;
        int i4 = this.s;
        if (this.q) {
            if (this.n == null) {
                d dVar = new d(this.f);
                this.n = dVar;
                if (this.p) {
                    dVar.setImageDrawable(this.o);
                    this.o = null;
                    this.p = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.n.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.n.getMeasuredWidth();
        } else {
            this.n = null;
        }
        this.t = i4;
        this.w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // u0.b.g.i.m
    public boolean e(r rVar) {
        boolean z2 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        r rVar2 = rVar;
        while (true) {
            g gVar = rVar2.z;
            if (gVar == this.h) {
                break;
            }
            rVar2 = (r) gVar;
        }
        i iVar = rVar2.A;
        ViewGroup viewGroup = (ViewGroup) this.m;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == iVar) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        int i2 = rVar.A.a;
        int size = rVar.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
            i3++;
        }
        a aVar = new a(this.g, rVar, view);
        this.z = aVar;
        aVar.h = z2;
        k kVar = aVar.j;
        if (kVar != null) {
            kVar.p(z2);
        }
        if (this.z.f()) {
            m.a aVar2 = this.j;
            if (aVar2 != null) {
                aVar2.c(rVar);
            }
            return true;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    @Override // u0.b.g.i.m
    public void f(boolean z2) {
        n nVar;
        int i;
        boolean z3;
        ViewGroup viewGroup = (ViewGroup) this.m;
        ArrayList<i> arrayList = null;
        boolean z4 = false;
        if (viewGroup != null) {
            g gVar = this.h;
            if (gVar != null) {
                gVar.i();
                ArrayList<i> l = this.h.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i iVar = l.get(i2);
                    if (iVar.g()) {
                        View childAt = viewGroup.getChildAt(i);
                        i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                        View c = c(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            c.setPressed(false);
                            c.jumpDrawablesToCurrentState();
                        }
                        if (c != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) c.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(c);
                            }
                            ((ViewGroup) this.m).addView(c, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.n) {
                    z3 = false;
                } else {
                    viewGroup.removeViewAt(i);
                    z3 = true;
                }
                if (!z3) {
                    i++;
                }
            }
        }
        ((View) this.m).requestLayout();
        g gVar2 = this.h;
        if (gVar2 != null) {
            gVar2.i();
            ArrayList<i> arrayList2 = gVar2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                u0.h.j.b bVar = arrayList2.get(i3).A;
            }
        }
        g gVar3 = this.h;
        if (gVar3 != null) {
            gVar3.i();
            arrayList = gVar3.j;
        }
        if (this.q && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z4 = !arrayList.get(0).C;
            } else if (size3 > 0) {
                z4 = true;
            }
        }
        d dVar = this.n;
        if (z4) {
            if (dVar == null) {
                this.n = new d(this.f);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.n.getParent();
            if (viewGroup3 != this.m) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.n);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.m;
                d dVar2 = this.n;
                ActionMenuView.c q2 = actionMenuView.h();
                q2.c = true;
                actionMenuView.addView(dVar2, q2);
            }
        } else if (dVar != null && dVar.getParent() == (nVar = this.m)) {
            ((ViewGroup) nVar).removeView(this.n);
        }
        ((ActionMenuView) this.m).setOverflowReserved(this.q);
    }

    public boolean g() {
        n nVar;
        RunnableC0220c cVar = this.A;
        if (cVar == null || (nVar = this.m) == null) {
            e eVar = this.y;
            if (eVar == null) {
                return false;
            }
            if (eVar.b()) {
                eVar.j.dismiss();
            }
            return true;
        }
        ((View) nVar).removeCallbacks(cVar);
        this.A = null;
        return true;
    }

    @Override // u0.b.g.i.m
    public boolean h() {
        int i;
        ArrayList<i> arrayList;
        int i2;
        boolean z2;
        g gVar = this.h;
        if (gVar != null) {
            arrayList = gVar.l();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.u;
        int i4 = this.t;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.m;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z2 = true;
            if (i5 >= i) {
                break;
            }
            i iVar = arrayList.get(i5);
            int i8 = iVar.y;
            if ((i8 & 2) == 2) {
                i7++;
            } else if ((i8 & 1) == 1) {
                i6++;
            } else {
                z3 = true;
            }
            if (this.v && iVar.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.q && (z3 || i6 + i7 > i3)) {
            i3--;
        }
        int i9 = i3 - i7;
        SparseBooleanArray sparseBooleanArray = this.x;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            i iVar2 = arrayList.get(i10);
            int i12 = iVar2.y;
            if ((i12 & 2) == i2) {
                View c = c(iVar2, null, viewGroup);
                c.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = c.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                int i13 = iVar2.b;
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z2);
                }
                iVar2.k(z2);
            } else if ((i12 & 1) == z2) {
                int i14 = iVar2.b;
                boolean z4 = sparseBooleanArray.get(i14);
                boolean z5 = (i9 > 0 || z4) && i4 > 0;
                if (z5) {
                    View c2 = c(iVar2, null, viewGroup);
                    c2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = c2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z5 &= i4 + i11 > 0;
                }
                if (z5 && i14 != 0) {
                    sparseBooleanArray.put(i14, true);
                } else if (z4) {
                    sparseBooleanArray.put(i14, false);
                    for (int i15 = 0; i15 < i10; i15++) {
                        i iVar3 = arrayList.get(i15);
                        if (iVar3.b == i14) {
                            if (iVar3.g()) {
                                i9++;
                            }
                            iVar3.k(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                iVar2.k(z5);
            } else {
                iVar2.k(false);
                i10++;
                i2 = 2;
                z2 = true;
            }
            i10++;
            i2 = 2;
            z2 = true;
        }
        return true;
    }

    public boolean l() {
        a aVar = this.z;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b()) {
            return true;
        }
        aVar.j.dismiss();
        return true;
    }

    public boolean m() {
        e eVar = this.y;
        return eVar != null && eVar.b();
    }

    public boolean n() {
        g gVar;
        if (!this.q || m() || (gVar = this.h) == null || this.m == null || this.A != null) {
            return false;
        }
        gVar.i();
        if (gVar.j.isEmpty()) {
            return false;
        }
        RunnableC0220c cVar = new RunnableC0220c(new e(this.g, this.h, this.n, true));
        this.A = cVar;
        ((View) this.m).post(cVar);
        return true;
    }
}
