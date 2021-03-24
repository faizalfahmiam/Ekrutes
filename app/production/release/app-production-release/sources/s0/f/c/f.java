package s0.f.c;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Objects;
import s0.f.c.e;

public class f extends ViewGroup {
    public e f;

    public static class a extends ConstraintLayout.a {

        /* renamed from: m0  reason: collision with root package name */
        public float f77m0;

        /* renamed from: n0  reason: collision with root package name */
        public boolean f78n0;
        public float o0;
        public float p0;

        /* renamed from: q0  reason: collision with root package name */
        public float f79q0;

        /* renamed from: r0  reason: collision with root package name */
        public float f80r0;

        /* renamed from: s0  reason: collision with root package name */
        public float f81s0;

        /* renamed from: t0  reason: collision with root package name */
        public float f82t0;

        /* renamed from: u0  reason: collision with root package name */
        public float f83u0;

        /* renamed from: v0  reason: collision with root package name */
        public float f84v0;

        /* renamed from: w0  reason: collision with root package name */
        public float f85w0;

        /* renamed from: x0  reason: collision with root package name */
        public float f86x0;

        /* renamed from: y0  reason: collision with root package name */
        public float f87y0;

        public a(int i, int i2) {
            super(i, i2);
            this.f77m0 = 1.0f;
            this.f78n0 = false;
            this.o0 = 0.0f;
            this.p0 = 0.0f;
            this.f79q0 = 0.0f;
            this.f80r0 = 0.0f;
            this.f81s0 = 1.0f;
            this.f82t0 = 1.0f;
            this.f83u0 = 0.0f;
            this.f84v0 = 0.0f;
            this.f85w0 = 0.0f;
            this.f86x0 = 0.0f;
            this.f87y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f77m0 = 1.0f;
            this.f78n0 = false;
            this.o0 = 0.0f;
            this.p0 = 0.0f;
            this.f79q0 = 0.0f;
            this.f80r0 = 0.0f;
            this.f81s0 = 1.0f;
            this.f82t0 = 1.0f;
            this.f83u0 = 0.0f;
            this.f84v0 = 0.0f;
            this.f85w0 = 0.0f;
            this.f86x0 = 0.0f;
            this.f87y0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 15) {
                    this.f77m0 = obtainStyledAttributes.getFloat(index, this.f77m0);
                } else if (index == 28) {
                    this.o0 = obtainStyledAttributes.getFloat(index, this.o0);
                    this.f78n0 = true;
                } else if (index == 23) {
                    this.f79q0 = obtainStyledAttributes.getFloat(index, this.f79q0);
                } else if (index == 24) {
                    this.f80r0 = obtainStyledAttributes.getFloat(index, this.f80r0);
                } else if (index == 22) {
                    this.p0 = obtainStyledAttributes.getFloat(index, this.p0);
                } else if (index == 20) {
                    this.f81s0 = obtainStyledAttributes.getFloat(index, this.f81s0);
                } else if (index == 21) {
                    this.f82t0 = obtainStyledAttributes.getFloat(index, this.f82t0);
                } else if (index == 16) {
                    this.f83u0 = obtainStyledAttributes.getFloat(index, this.f83u0);
                } else if (index == 17) {
                    this.f84v0 = obtainStyledAttributes.getFloat(index, this.f84v0);
                } else if (index == 18) {
                    this.f85w0 = obtainStyledAttributes.getFloat(index, this.f85w0);
                } else if (index == 19) {
                    this.f86x0 = obtainStyledAttributes.getFloat(index, this.f86x0);
                } else if (index == 27) {
                    this.f87y0 = obtainStyledAttributes.getFloat(index, this.f87y0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public e getConstraintSet() {
        if (this.f == null) {
            this.f = new e();
        }
        e eVar = this.f;
        Objects.requireNonNull(eVar);
        int childCount = getChildCount();
        eVar.c.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            a aVar = (a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (!eVar.b || id != -1) {
                if (!eVar.c.containsKey(Integer.valueOf(id))) {
                    eVar.c.put(Integer.valueOf(id), new e.a());
                }
                e.a aVar2 = eVar.c.get(Integer.valueOf(id));
                if (childAt instanceof c) {
                    c cVar = (c) childAt;
                    aVar2.c(id, aVar);
                    if (cVar instanceof a) {
                        e.b bVar = aVar2.d;
                        bVar.d0 = 1;
                        a aVar3 = (a) cVar;
                        bVar.b0 = aVar3.getType();
                        aVar2.d.e0 = aVar3.getReferencedIds();
                        aVar2.d.c0 = aVar3.getMargin();
                    }
                }
                aVar2.c(id, aVar);
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
        return this.f;
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
