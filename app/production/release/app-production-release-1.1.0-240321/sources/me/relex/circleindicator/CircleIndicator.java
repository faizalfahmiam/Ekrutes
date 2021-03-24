package me.relex.circleindicator;

import android.animation.Animator;
import android.content.Context;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.List;
import java.util.Objects;
import z0.b.a.a;

public class CircleIndicator extends z0.b.a.a {
    public ViewPager q;
    public final ViewPager.h r = new a();
    public final DataSetObserver s = new b();

    public class a implements ViewPager.h {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void b(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void c(int i) {
            View childAt;
            if (CircleIndicator.this.q.getAdapter() != null && CircleIndicator.this.q.getAdapter().b() > 0) {
                CircleIndicator circleIndicator = CircleIndicator.this;
                if (circleIndicator.o != i) {
                    if (circleIndicator.l.isRunning()) {
                        circleIndicator.l.end();
                        circleIndicator.l.cancel();
                    }
                    if (circleIndicator.k.isRunning()) {
                        circleIndicator.k.end();
                        circleIndicator.k.cancel();
                    }
                    int i2 = circleIndicator.o;
                    if (i2 >= 0 && (childAt = circleIndicator.getChildAt(i2)) != null) {
                        childAt.setBackgroundResource(circleIndicator.j);
                        circleIndicator.l.setTarget(childAt);
                        circleIndicator.l.start();
                    }
                    View childAt2 = circleIndicator.getChildAt(i);
                    if (childAt2 != null) {
                        childAt2.setBackgroundResource(circleIndicator.i);
                        circleIndicator.k.setTarget(childAt2);
                        circleIndicator.k.start();
                    }
                    circleIndicator.o = i;
                }
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        public void onChanged() {
            super.onChanged();
            ViewPager viewPager = CircleIndicator.this.q;
            if (viewPager != null) {
                u0.a0.a.a adapter = viewPager.getAdapter();
                int b = adapter != null ? adapter.b() : 0;
                if (b != CircleIndicator.this.getChildCount()) {
                    CircleIndicator circleIndicator = CircleIndicator.this;
                    circleIndicator.o = circleIndicator.o < b ? circleIndicator.q.getCurrentItem() : -1;
                    CircleIndicator.this.a();
                }
            }
        }
    }

    public CircleIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a() {
        Animator animator;
        u0.a0.a.a adapter = this.q.getAdapter();
        int b2 = adapter == null ? 0 : adapter.b();
        int currentItem = this.q.getCurrentItem();
        if (this.m.isRunning()) {
            this.m.end();
            this.m.cancel();
        }
        if (this.n.isRunning()) {
            this.n.end();
            this.n.cancel();
        }
        int childCount = getChildCount();
        if (b2 < childCount) {
            removeViews(b2, childCount - b2);
        } else if (b2 > childCount) {
            int i = b2 - childCount;
            int orientation = getOrientation();
            for (int i2 = 0; i2 < i; i2++) {
                View view = new View(getContext());
                LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
                generateDefaultLayoutParams.width = this.g;
                generateDefaultLayoutParams.height = this.h;
                int i3 = this.f;
                if (orientation == 0) {
                    generateDefaultLayoutParams.leftMargin = i3;
                    generateDefaultLayoutParams.rightMargin = i3;
                } else {
                    generateDefaultLayoutParams.topMargin = i3;
                    generateDefaultLayoutParams.bottomMargin = i3;
                }
                addView(view, generateDefaultLayoutParams);
            }
        }
        for (int i4 = 0; i4 < b2; i4++) {
            View childAt = getChildAt(i4);
            if (currentItem == i4) {
                childAt.setBackgroundResource(this.i);
                this.m.setTarget(childAt);
                this.m.start();
                animator = this.m;
            } else {
                childAt.setBackgroundResource(this.j);
                this.n.setTarget(childAt);
                this.n.start();
                animator = this.n;
            }
            animator.end();
            a.AbstractC0266a aVar = this.p;
            if (aVar != null) {
                aVar.a(childAt, i4);
            }
        }
        this.o = currentItem;
    }

    public DataSetObserver getDataSetObserver() {
        return this.s;
    }

    @Override // z0.b.a.a
    public /* bridge */ /* synthetic */ void setIndicatorCreatedListener(a.AbstractC0266a aVar) {
        super.setIndicatorCreatedListener(aVar);
    }

    @Deprecated
    public void setOnPageChangeListener(ViewPager.h hVar) {
        ViewPager viewPager = this.q;
        Objects.requireNonNull(viewPager, "can not find Viewpager , setViewPager first");
        List<ViewPager.h> list = viewPager.W;
        if (list != null) {
            list.remove(hVar);
        }
        this.q.b(hVar);
    }

    public void setViewPager(ViewPager viewPager) {
        this.q = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            this.o = -1;
            a();
            ViewPager viewPager2 = this.q;
            ViewPager.h hVar = this.r;
            List<ViewPager.h> list = viewPager2.W;
            if (list != null) {
                list.remove(hVar);
            }
            this.q.b(this.r);
            this.r.c(this.q.getCurrentItem());
        }
    }
}
