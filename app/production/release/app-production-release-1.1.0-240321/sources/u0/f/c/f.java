package u0.f.c;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Objects;
import u0.f.c.e;

public class f extends ViewGroup {
    public e f;

    public static class a extends ConstraintLayout.a {
        public float m0;
        public boolean n0;

        /* renamed from: o0  reason: collision with root package name */
        public float f61o0;

        /* renamed from: p0  reason: collision with root package name */
        public float f62p0;
        public float q0;
        public float r0;

        /* renamed from: s0  reason: collision with root package name */
        public float f63s0;

        /* renamed from: t0  reason: collision with root package name */
        public float f64t0;

        /* renamed from: u0  reason: collision with root package name */
        public float f65u0;

        /* renamed from: v0  reason: collision with root package name */
        public float f66v0;

        /* renamed from: w0  reason: collision with root package name */
        public float f67w0;

        /* renamed from: x0  reason: collision with root package name */
        public float f68x0;

        /* renamed from: y0  reason: collision with root package name */
        public float f69y0;

        public a(int i, int i2) {
            super(i, i2);
            this.m0 = 1.0f;
            this.n0 = false;
            this.f61o0 = 0.0f;
            this.f62p0 = 0.0f;
            this.q0 = 0.0f;
            this.r0 = 0.0f;
            this.f63s0 = 1.0f;
            this.f64t0 = 1.0f;
            this.f65u0 = 0.0f;
            this.f66v0 = 0.0f;
            this.f67w0 = 0.0f;
            this.f68x0 = 0.0f;
            this.f69y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.m0 = 1.0f;
            this.n0 = false;
            this.f61o0 = 0.0f;
            this.f62p0 = 0.0f;
            this.q0 = 0.0f;
            this.r0 = 0.0f;
            this.f63s0 = 1.0f;
            this.f64t0 = 1.0f;
            this.f65u0 = 0.0f;
            this.f66v0 = 0.0f;
            this.f67w0 = 0.0f;
            this.f68x0 = 0.0f;
            this.f69y0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.c);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 15) {
                    this.m0 = obtainStyledAttributes.getFloat(index, this.m0);
                } else if (index == 28) {
                    this.f61o0 = obtainStyledAttributes.getFloat(index, this.f61o0);
                    this.n0 = true;
                } else if (index == 23) {
                    this.q0 = obtainStyledAttributes.getFloat(index, this.q0);
                } else if (index == 24) {
                    this.r0 = obtainStyledAttributes.getFloat(index, this.r0);
                } else if (index == 22) {
                    this.f62p0 = obtainStyledAttributes.getFloat(index, this.f62p0);
                } else if (index == 20) {
                    this.f63s0 = obtainStyledAttributes.getFloat(index, this.f63s0);
                } else if (index == 21) {
                    this.f64t0 = obtainStyledAttributes.getFloat(index, this.f64t0);
                } else if (index == 16) {
                    this.f65u0 = obtainStyledAttributes.getFloat(index, this.f65u0);
                } else if (index == 17) {
                    this.f66v0 = obtainStyledAttributes.getFloat(index, this.f66v0);
                } else if (index == 18) {
                    this.f67w0 = obtainStyledAttributes.getFloat(index, this.f67w0);
                } else if (index == 19) {
                    this.f68x0 = obtainStyledAttributes.getFloat(index, this.f68x0);
                } else if (index == 27) {
                    this.f69y0 = obtainStyledAttributes.getFloat(index, this.f69y0);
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
