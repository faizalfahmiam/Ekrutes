package o0.h.a.c.q;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import o0.h.a.c.w.j;
import u0.h.j.l;

public class i {
    public static final int[] A = {16842919, 16842910};
    public static final int[] B = {16843623, 16842908, 16842910};
    public static final int[] C = {16842908, 16842910};
    public static final int[] D = {16843623, 16842910};
    public static final int[] E = {16842910};
    public static final int[] F = new int[0];
    public static final TimeInterpolator z = o0.h.a.c.c.a.c;
    public j a;
    public boolean b;
    public boolean c = true;
    public float d;
    public float e;
    public float f;
    public final o0.h.a.c.r.g g;
    public o0.h.a.c.c.g h;
    public o0.h.a.c.c.g i;
    public Animator j;
    public o0.h.a.c.c.g k;
    public o0.h.a.c.c.g l;
    public float m;
    public float n = 1.0f;
    public int o = 0;
    public ArrayList<Animator.AnimatorListener> p;
    public ArrayList<Animator.AnimatorListener> q;
    public ArrayList<e> r;
    public final FloatingActionButton s;
    public final o0.h.a.c.v.b t;
    public final Rect u = new Rect();
    public final RectF v = new RectF();
    public final RectF w = new RectF();
    public final Matrix x = new Matrix();
    public ViewTreeObserver.OnPreDrawListener y;

    public class a extends o0.h.a.c.c.f {
        public a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
        @Override // android.animation.TypeEvaluator
        public Matrix evaluate(float f, Matrix matrix, Matrix matrix2) {
            i.this.n = f;
            matrix.getValues(this.a);
            matrix2.getValues(this.b);
            for (int i = 0; i < 9; i++) {
                float[] fArr = this.b;
                float f2 = fArr[i];
                float[] fArr2 = this.a;
                fArr[i] = ((f2 - fArr2[i]) * f) + fArr2[i];
            }
            this.c.setValues(this.b);
            return this.c;
        }
    }

    public class b extends h {
        public b(i iVar) {
            super(null);
        }

        @Override // o0.h.a.c.q.i.h
        public float a() {
            return 0.0f;
        }
    }

    public class c extends h {
        public c() {
            super(null);
        }

        @Override // o0.h.a.c.q.i.h
        public float a() {
            i iVar = i.this;
            return iVar.d + iVar.e;
        }
    }

    public class d extends h {
        public d() {
            super(null);
        }

        @Override // o0.h.a.c.q.i.h
        public float a() {
            i iVar = i.this;
            return iVar.d + iVar.f;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
    }

    public class g extends h {
        public g() {
            super(null);
        }

        @Override // o0.h.a.c.q.i.h
        public float a() {
            return i.this.d;
        }
    }

    public abstract class h extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        public boolean a;
        public float b;

        public h(g gVar) {
        }

        public abstract float a();

        public void onAnimationEnd(Animator animator) {
            Objects.requireNonNull(i.this);
            this.a = false;
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.a) {
                Objects.requireNonNull(i.this);
                this.b = a();
                this.a = true;
            }
            i iVar = i.this;
            valueAnimator.getAnimatedFraction();
            Objects.requireNonNull(iVar);
        }
    }

    public i(FloatingActionButton floatingActionButton, o0.h.a.c.v.b bVar) {
        this.s = floatingActionButton;
        this.t = bVar;
        o0.h.a.c.r.g gVar = new o0.h.a.c.r.g();
        this.g = gVar;
        gVar.a(A, b(new d()));
        gVar.a(B, b(new c()));
        gVar.a(C, b(new c()));
        gVar.a(D, b(new c()));
        gVar.a(E, b(new g()));
        gVar.a(F, b(new b(this)));
        this.m = floatingActionButton.getRotation();
    }

    public final AnimatorSet a(o0.h.a.c.c.g gVar, float f2, float f3, float f4) {
        ArrayList arrayList = new ArrayList();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.s, View.ALPHA, f2);
        gVar.f("opacity").a(ofFloat);
        arrayList.add(ofFloat);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.s, View.SCALE_X, f3);
        gVar.f("scale").a(ofFloat2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 26) {
            ofFloat2.setEvaluator(new j(this));
        }
        arrayList.add(ofFloat2);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.s, View.SCALE_Y, f3);
        gVar.f("scale").a(ofFloat3);
        if (i2 == 26) {
            ofFloat3.setEvaluator(new j(this));
        }
        arrayList.add(ofFloat3);
        this.x.reset();
        this.s.getDrawable();
        ObjectAnimator ofObject = ObjectAnimator.ofObject(this.s, new o0.h.a.c.c.e(), new a(), new Matrix(this.x));
        gVar.f("iconScale").a(ofObject);
        arrayList.add(ofObject);
        AnimatorSet animatorSet = new AnimatorSet();
        o0.h.a.c.a.u(animatorSet, arrayList);
        return animatorSet;
    }

    public final ValueAnimator b(h hVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(z);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(hVar);
        valueAnimator.addUpdateListener(hVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public float c() {
        throw null;
    }

    public void d(Rect rect) {
        int i2 = 0;
        if (this.b) {
            i2 = (0 - this.s.getSizeDimension()) / 2;
        }
        float c2 = this.c ? c() + this.f : 0.0f;
        int max = Math.max(i2, (int) Math.ceil((double) c2));
        int max2 = Math.max(i2, (int) Math.ceil((double) (c2 * 1.5f)));
        rect.set(max, max2, max, max2);
    }

    public boolean e() {
        return this.s.getVisibility() == 0 ? this.o == 1 : this.o != 2;
    }

    public boolean f() {
        return this.s.getVisibility() != 0 ? this.o == 2 : this.o != 1;
    }

    public void g() {
        throw null;
    }

    public void h() {
        throw null;
    }

    public void i(int[] iArr) {
        throw null;
    }

    public void j(float f2, float f3, float f4) {
        throw null;
    }

    public void k() {
        ArrayList<e> arrayList = this.r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void l() {
        ArrayList<e> arrayList = this.r;
        if (arrayList != null) {
            Iterator<e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public boolean m() {
        throw null;
    }

    public final void n(float f2) {
        this.n = f2;
        Matrix matrix = this.x;
        matrix.reset();
        this.s.getDrawable();
        this.s.setImageMatrix(matrix);
    }

    public void o(ColorStateList colorStateList) {
        throw null;
    }

    public boolean p() {
        throw null;
    }

    public final boolean q() {
        FloatingActionButton floatingActionButton = this.s;
        AtomicInteger atomicInteger = l.a;
        return floatingActionButton.isLaidOut() && !this.s.isInEditMode();
    }

    public final boolean r() {
        return !this.b || this.s.getSizeDimension() >= 0;
    }

    public void s() {
        throw null;
    }

    public final void t() {
        Rect rect = this.u;
        d(rect);
        u0.h.b.c.f(null, "Didn't initialize content background");
        if (p()) {
            InsetDrawable insetDrawable = new InsetDrawable((Drawable) null, rect.left, rect.top, rect.right, rect.bottom);
            FloatingActionButton.b bVar = (FloatingActionButton.b) this.t;
            Objects.requireNonNull(bVar);
            i.super.setBackgroundDrawable(insetDrawable);
        } else {
            Objects.requireNonNull((FloatingActionButton.b) this.t);
        }
        o0.h.a.c.v.b bVar2 = this.t;
        int i2 = rect.left;
        Objects.requireNonNull(FloatingActionButton.this);
        throw null;
    }
}
