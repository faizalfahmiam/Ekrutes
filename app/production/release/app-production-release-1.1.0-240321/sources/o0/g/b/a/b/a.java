package o0.g.b.a.b;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import o0.g.b.a.c.e;
import o0.g.b.a.c.h;
import o0.g.b.a.d.b;
import o0.g.b.a.d.c;
import o0.g.b.a.g.a.d;
import o0.g.b.a.j.f;

public abstract class a<T extends b<? extends d<? extends c>>> extends ViewGroup {
    public float A = 0.0f;
    public float B = 0.0f;
    public float C = 0.0f;
    public float D = 0.0f;
    public boolean E = false;
    public o0.g.b.a.f.b[] F;
    public float G = 0.0f;
    public boolean H = true;
    public o0.g.b.a.c.d I;
    public ArrayList<Runnable> J = new ArrayList<>();
    public boolean K = false;
    public boolean f = false;
    public T g = null;
    public boolean h = true;
    public boolean i = true;
    public float j = 0.9f;
    public o0.g.b.a.e.b k = new o0.g.b.a.e.b(0);
    public Paint l;
    public Paint m;
    public h n;
    public boolean o = true;
    public o0.g.b.a.c.c p;
    public e q;
    public o0.g.b.a.h.c r;
    public o0.g.b.a.h.a s;
    public String t = "No chart data available.";
    public o0.g.b.a.h.b u;
    public o0.g.b.a.i.d v;
    public o0.g.b.a.i.c w;
    public o0.g.b.a.f.c x;
    public f y = new f();
    public o0.g.b.a.a.a z;

    /* renamed from: o0.g.b.a.b.a$a  reason: collision with other inner class name */
    public class C0063a implements ValueAnimator.AnimatorUpdateListener {
        public C0063a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            a.this.postInvalidate();
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f();
    }

    public abstract void a();

    public void b(Canvas canvas) {
        o0.g.b.a.c.c cVar = this.p;
        if (cVar != null) {
            Objects.requireNonNull(cVar);
            Paint paint = this.l;
            Objects.requireNonNull(this.p);
            paint.setTypeface(null);
            this.l.setTextSize(this.p.c);
            this.l.setColor(this.p.d);
            this.l.setTextAlign(this.p.f);
            f fVar = this.y;
            f fVar2 = this.y;
            o0.g.b.a.c.c cVar2 = this.p;
            canvas.drawText(cVar2.e, (((float) getWidth()) - (fVar.b - fVar.a.right)) - this.p.a, (((float) getHeight()) - (fVar2.c - fVar2.a.bottom)) - cVar2.b, this.l);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ac A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(android.graphics.Canvas r13) {
        /*
        // Method dump skipped, instructions count: 177
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.g.b.a.b.a.c(android.graphics.Canvas):void");
    }

    public float[] d(o0.g.b.a.f.b bVar) {
        return new float[]{bVar.d, bVar.e};
    }

    public void e(o0.g.b.a.f.b bVar, boolean z2) {
        c cVar = null;
        if (bVar == null) {
            this.F = null;
        } else {
            if (this.f) {
                StringBuilder s2 = o0.b.a.a.a.s("Highlighted: ");
                s2.append(bVar.toString());
                Log.i("MPAndroidChart", s2.toString());
            }
            c d = this.g.d(bVar);
            if (d == null) {
                this.F = null;
                bVar = null;
            } else {
                this.F = new o0.g.b.a.f.b[]{bVar};
            }
            cVar = d;
        }
        setLastHighlighted(this.F);
        if (z2 && this.r != null) {
            if (!i()) {
                this.r.b();
            } else {
                this.r.a(cVar, bVar);
            }
        }
        invalidate();
    }

    public void f() {
        setWillNotDraw(false);
        this.z = new o0.g.b.a.a.a(new C0063a());
        Context context = getContext();
        DisplayMetrics displayMetrics = o0.g.b.a.j.e.a;
        if (context == null) {
            ViewConfiguration.getMinimumFlingVelocity();
            ViewConfiguration.getMaximumFlingVelocity();
            Log.e("MPChartLib-Utils", "Utils.init(...) PROVIDED CONTEXT OBJECT IS NULL");
        } else {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            viewConfiguration.getScaledMinimumFlingVelocity();
            viewConfiguration.getScaledMaximumFlingVelocity();
            o0.g.b.a.j.e.a = context.getResources().getDisplayMetrics();
        }
        this.G = o0.g.b.a.j.e.d(500.0f);
        this.p = new o0.g.b.a.c.c();
        e eVar = new e();
        this.q = eVar;
        this.v = new o0.g.b.a.i.d(this.y, eVar);
        this.n = new h();
        this.l = new Paint(1);
        Paint paint = new Paint(1);
        this.m = paint;
        paint.setColor(Color.rgb(247, 189, 51));
        this.m.setTextAlign(Paint.Align.CENTER);
        this.m.setTextSize(o0.g.b.a.j.e.d(12.0f));
        if (this.f) {
            Log.i(BuildConfig.FLAVOR, "Chart.init()");
        }
    }

    public abstract void g();

    public o0.g.b.a.a.a getAnimator() {
        return this.z;
    }

    public o0.g.b.a.j.c getCenter() {
        return o0.g.b.a.j.c.b(((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f);
    }

    public o0.g.b.a.j.c getCenterOfView() {
        return getCenter();
    }

    public o0.g.b.a.j.c getCenterOffsets() {
        f fVar = this.y;
        return o0.g.b.a.j.c.b(fVar.a.centerX(), fVar.a.centerY());
    }

    public Bitmap getChartBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Drawable background = getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        draw(canvas);
        return createBitmap;
    }

    public RectF getContentRect() {
        return this.y.a;
    }

    public T getData() {
        return this.g;
    }

    public o0.g.b.a.e.c getDefaultValueFormatter() {
        return this.k;
    }

    public o0.g.b.a.c.c getDescription() {
        return this.p;
    }

    public float getDragDecelerationFrictionCoef() {
        return this.j;
    }

    public float getExtraBottomOffset() {
        return this.C;
    }

    public float getExtraLeftOffset() {
        return this.D;
    }

    public float getExtraRightOffset() {
        return this.B;
    }

    public float getExtraTopOffset() {
        return this.A;
    }

    public o0.g.b.a.f.b[] getHighlighted() {
        return this.F;
    }

    public o0.g.b.a.f.c getHighlighter() {
        return this.x;
    }

    public ArrayList<Runnable> getJobs() {
        return this.J;
    }

    public e getLegend() {
        return this.q;
    }

    public o0.g.b.a.i.d getLegendRenderer() {
        return this.v;
    }

    public o0.g.b.a.c.d getMarker() {
        return this.I;
    }

    @Deprecated
    public o0.g.b.a.c.d getMarkerView() {
        return getMarker();
    }

    public float getMaxHighlightDistance() {
        return this.G;
    }

    public abstract /* synthetic */ int getMaxVisibleCount();

    public o0.g.b.a.h.b getOnChartGestureListener() {
        return this.u;
    }

    public o0.g.b.a.h.a getOnTouchListener() {
        return this.s;
    }

    public o0.g.b.a.i.c getRenderer() {
        return this.w;
    }

    public f getViewPortHandler() {
        return this.y;
    }

    public h getXAxis() {
        return this.n;
    }

    public float getXChartMax() {
        return this.n.n;
    }

    public float getXChartMin() {
        return this.n.o;
    }

    public float getXRange() {
        return this.n.p;
    }

    public abstract /* synthetic */ float getYChartMax();

    public abstract /* synthetic */ float getYChartMin();

    public float getYMax() {
        Objects.requireNonNull(this.g);
        return -3.4028235E38f;
    }

    public float getYMin() {
        Objects.requireNonNull(this.g);
        return Float.MAX_VALUE;
    }

    public final void h(View view) {
        if (view.getBackground() != null) {
            view.getBackground().setCallback(null);
        }
        if (view instanceof ViewGroup) {
            int i2 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 < viewGroup.getChildCount()) {
                    h(viewGroup.getChildAt(i2));
                    i2++;
                } else {
                    viewGroup.removeAllViews();
                    return;
                }
            }
        }
    }

    public boolean i() {
        o0.g.b.a.f.b[] bVarArr = this.F;
        return (bVarArr == null || bVarArr.length <= 0 || bVarArr[0] == null) ? false : true;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.K) {
            h(this);
        }
    }

    public void onDraw(Canvas canvas) {
        if (this.g == null) {
            if (!TextUtils.isEmpty(this.t)) {
                o0.g.b.a.j.c center = getCenter();
                canvas.drawText(this.t, center.b, center.c, this.m);
            }
        } else if (!this.E) {
            a();
            this.E = true;
        }
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            getChildAt(i6).layout(i2, i3, i4, i5);
        }
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        int d = (int) o0.g.b.a.j.e.d(50.0f);
        setMeasuredDimension(Math.max(getSuggestedMinimumWidth(), ViewGroup.resolveSize(d, i2)), Math.max(getSuggestedMinimumHeight(), ViewGroup.resolveSize(d, i3)));
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        if (this.f) {
            Log.i("MPAndroidChart", "OnSizeChanged()");
        }
        if (i2 > 0 && i3 > 0 && i2 < 10000 && i3 < 10000) {
            if (this.f) {
                Log.i("MPAndroidChart", "Setting chart dimens, width: " + i2 + ", height: " + i3);
            }
            f fVar = this.y;
            float f2 = (float) i2;
            float f3 = (float) i3;
            RectF rectF = fVar.a;
            float f4 = rectF.left;
            float f5 = rectF.top;
            float f6 = fVar.b - rectF.right;
            fVar.c = f3;
            fVar.b = f2;
            rectF.set(f4, f5, f2 - f6, f3 - (fVar.c - rectF.bottom));
        } else if (this.f) {
            Log.w("MPAndroidChart", "*Avoiding* setting chart dimens! width: " + i2 + ", height: " + i3);
        }
        g();
        Iterator<Runnable> it = this.J.iterator();
        while (it.hasNext()) {
            post(it.next());
        }
        this.J.clear();
        super.onSizeChanged(i2, i3, i4, i5);
    }

    public void setData(T t2) {
        this.g = t2;
        int i2 = 0;
        this.E = false;
        if (t2 != null) {
            float i3 = o0.g.b.a.j.e.i((double) ((t2 == null || t2.c() < 2) ? Math.max(Math.abs(Float.MAX_VALUE), Math.abs(-3.4028235E38f)) : Math.abs(Float.NEGATIVE_INFINITY)));
            if (!Float.isInfinite(i3)) {
                i2 = ((int) Math.ceil(-Math.log10((double) i3))) + 2;
            }
            this.k.a(i2);
            for (T t3 : this.g.a) {
                if (t3.f() || t3.Q() == this.k) {
                    t3.p(this.k);
                }
            }
            g();
            if (this.f) {
                Log.i("MPAndroidChart", "Data is set.");
            }
        }
    }

    public void setDescription(o0.g.b.a.c.c cVar) {
        this.p = cVar;
    }

    public void setDragDecelerationEnabled(boolean z2) {
        this.i = z2;
    }

    public void setDragDecelerationFrictionCoef(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 >= 1.0f) {
            f2 = 0.999f;
        }
        this.j = f2;
    }

    @Deprecated
    public void setDrawMarkerViews(boolean z2) {
        setDrawMarkers(z2);
    }

    public void setDrawMarkers(boolean z2) {
        this.H = z2;
    }

    public void setExtraBottomOffset(float f2) {
        this.C = o0.g.b.a.j.e.d(f2);
    }

    public void setExtraLeftOffset(float f2) {
        this.D = o0.g.b.a.j.e.d(f2);
    }

    public void setExtraRightOffset(float f2) {
        this.B = o0.g.b.a.j.e.d(f2);
    }

    public void setExtraTopOffset(float f2) {
        this.A = o0.g.b.a.j.e.d(f2);
    }

    public void setHardwareAccelerationEnabled(boolean z2) {
        setLayerType(z2 ? 2 : 1, null);
    }

    public void setHighlightPerTapEnabled(boolean z2) {
        this.h = z2;
    }

    public void setHighlighter(o0.g.b.a.f.a aVar) {
        this.x = aVar;
    }

    public void setLastHighlighted(o0.g.b.a.f.b[] bVarArr) {
        if (bVarArr == null || bVarArr.length <= 0 || bVarArr[0] == null) {
            this.s.h = null;
            return;
        }
        this.s.h = bVarArr[0];
    }

    public void setLogEnabled(boolean z2) {
        this.f = z2;
    }

    public void setMarker(o0.g.b.a.c.d dVar) {
        this.I = dVar;
    }

    @Deprecated
    public void setMarkerView(o0.g.b.a.c.d dVar) {
        setMarker(dVar);
    }

    public void setMaxHighlightDistance(float f2) {
        this.G = o0.g.b.a.j.e.d(f2);
    }

    public void setNoDataText(String str) {
        this.t = str;
    }

    public void setNoDataTextColor(int i2) {
        this.m.setColor(i2);
    }

    public void setNoDataTextTypeface(Typeface typeface) {
        this.m.setTypeface(typeface);
    }

    public void setOnChartGestureListener(o0.g.b.a.h.b bVar) {
        this.u = bVar;
    }

    public void setOnChartValueSelectedListener(o0.g.b.a.h.c cVar) {
        this.r = cVar;
    }

    public void setOnTouchListener(o0.g.b.a.h.a aVar) {
        this.s = aVar;
    }

    public void setRenderer(o0.g.b.a.i.c cVar) {
        if (cVar != null) {
            this.w = cVar;
        }
    }

    public void setTouchEnabled(boolean z2) {
        this.o = z2;
    }

    public void setUnbindEnabled(boolean z2) {
        this.K = z2;
    }
}
