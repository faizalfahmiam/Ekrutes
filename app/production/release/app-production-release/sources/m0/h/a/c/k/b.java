package m0.h.a.c.k;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import m0.h.a.c.r.i;
import m0.h.a.c.t.d;
import m0.h.a.c.w.g;
import m0.h.a.c.w.j;
import s0.h.b.c;

public class b extends g implements s0.h.d.l.a, Drawable.Callback, i.b {
    public static final int[] M0 = {16842910};
    public static final ShapeDrawable N0 = new ShapeDrawable(new OvalShape());
    public ColorFilter A0;
    public PorterDuffColorFilter B0;
    public ColorStateList C0;
    public ColorStateList D;
    public PorterDuff.Mode D0 = PorterDuff.Mode.SRC_IN;
    public ColorStateList E;
    public int[] E0;
    public float F;
    public boolean F0;
    public float G = -1.0f;
    public ColorStateList G0;
    public ColorStateList H;
    public WeakReference<a> H0 = new WeakReference<>(null);
    public float I;
    public TextUtils.TruncateAt I0;
    public ColorStateList J;
    public boolean J0;
    public CharSequence K;
    public int K0;
    public boolean L;
    public boolean L0;
    public Drawable M;
    public ColorStateList N;
    public float O;
    public boolean P;
    public boolean Q;
    public Drawable R;
    public Drawable S;
    public ColorStateList T;
    public float U;
    public CharSequence V;
    public boolean W;
    public boolean X;
    public Drawable Y;
    public ColorStateList Z;
    public m0.h.a.c.c.g a0;
    public m0.h.a.c.c.g b0;
    public float c0;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public final Context k0;
    public final Paint l0 = new Paint(1);

    /* renamed from: m0  reason: collision with root package name */
    public final Paint.FontMetrics f35m0 = new Paint.FontMetrics();

    /* renamed from: n0  reason: collision with root package name */
    public final RectF f36n0 = new RectF();
    public final PointF o0 = new PointF();
    public final Path p0 = new Path();

    /* renamed from: q0  reason: collision with root package name */
    public final i f37q0;

    /* renamed from: r0  reason: collision with root package name */
    public int f38r0;

    /* renamed from: s0  reason: collision with root package name */
    public int f39s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f40t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f41u0;

    /* renamed from: v0  reason: collision with root package name */
    public int f42v0;

    /* renamed from: w0  reason: collision with root package name */
    public int f43w0;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f44x0;

    /* renamed from: y0  reason: collision with root package name */
    public int f45y0;

    /* renamed from: z0  reason: collision with root package name */
    public int f46z0 = 255;

    public interface a {
        void a();
    }

    public b(Context context, AttributeSet attributeSet, int i, int i2) {
        super(j.b(context, attributeSet, i, i2, new m0.h.a.c.w.a((float) 0)).a());
        this.f.b = new m0.h.a.c.o.a(context);
        w();
        this.k0 = context;
        i iVar = new i(this);
        this.f37q0 = iVar;
        this.K = BuildConfig.FLAVOR;
        iVar.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = M0;
        setState(iArr);
        d0(iArr);
        this.J0 = true;
        int[] iArr2 = m0.h.a.c.u.a.a;
        N0.setTint(-1);
    }

    public static boolean G(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean H(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final void A(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (q0()) {
            float f = this.j0 + this.i0;
            if (c.y(this) == 0) {
                float f2 = ((float) rect.right) - f;
                rectF.right = f2;
                rectF.left = f2 - this.U;
            } else {
                float f3 = ((float) rect.left) + f;
                rectF.left = f3;
                rectF.right = f3 + this.U;
            }
            float exactCenterY = rect.exactCenterY();
            float f4 = this.U;
            float f5 = exactCenterY - (f4 / 2.0f);
            rectF.top = f5;
            rectF.bottom = f5 + f4;
        }
    }

    public final void B(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (q0()) {
            float f = this.j0 + this.i0 + this.U + this.h0 + this.g0;
            if (c.y(this) == 0) {
                float f2 = (float) rect.right;
                rectF.right = f2;
                rectF.left = f2 - f;
            } else {
                int i = rect.left;
                rectF.left = (float) i;
                rectF.right = ((float) i) + f;
            }
            rectF.top = (float) rect.top;
            rectF.bottom = (float) rect.bottom;
        }
    }

    public float C() {
        if (q0()) {
            return this.h0 + this.U + this.i0;
        }
        return 0.0f;
    }

    public float D() {
        return this.L0 ? l() : this.G;
    }

    public Drawable E() {
        Drawable drawable = this.R;
        if (drawable != null) {
            return drawable instanceof s0.h.d.l.b ? ((s0.h.d.l.b) drawable).b() : drawable;
        }
        return null;
    }

    public final float F() {
        Drawable drawable = this.f44x0 ? this.Y : this.M;
        float f = this.O;
        return (f > 0.0f || drawable == null) ? f : (float) drawable.getIntrinsicWidth();
    }

    public void I() {
        a aVar = this.H0.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0140  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0145  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean J(int[] r9, int[] r10) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.c.k.b.J(int[], int[]):boolean");
    }

    public void K(boolean z) {
        if (this.W != z) {
            this.W = z;
            float z2 = z();
            if (!z && this.f44x0) {
                this.f44x0 = false;
            }
            float z3 = z();
            invalidateSelf();
            if (z2 != z3) {
                I();
            }
        }
    }

    public void L(Drawable drawable) {
        if (this.Y != drawable) {
            float z = z();
            this.Y = drawable;
            float z2 = z();
            r0(this.Y);
            x(this.Y);
            invalidateSelf();
            if (z != z2) {
                I();
            }
        }
    }

    public void M(ColorStateList colorStateList) {
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (this.X && this.Y != null && this.W) {
                this.Y.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void N(boolean z) {
        if (this.X != z) {
            boolean o02 = o0();
            this.X = z;
            boolean o03 = o0();
            if (o02 != o03) {
                if (o03) {
                    x(this.Y);
                } else {
                    r0(this.Y);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void O(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            onStateChange(getState());
        }
    }

    @Deprecated
    public void P(float f) {
        if (this.G != f) {
            this.G = f;
            this.f.a = this.f.a.e(f);
            invalidateSelf();
        }
    }

    public void Q(float f) {
        if (this.j0 != f) {
            this.j0 = f;
            invalidateSelf();
            I();
        }
    }

    public void R(Drawable drawable) {
        Drawable drawable2 = this.M;
        Drawable drawable3 = null;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (drawable2 instanceof s0.h.d.l.b) {
            drawable2 = ((s0.h.d.l.b) drawable2).b();
        }
        if (drawable2 != drawable) {
            float z = z();
            if (drawable != null) {
                drawable3 = c.d0(drawable).mutate();
            }
            this.M = drawable3;
            float z2 = z();
            r0(drawable2);
            if (p0()) {
                x(this.M);
            }
            invalidateSelf();
            if (z != z2) {
                I();
            }
        }
    }

    public void S(float f) {
        if (this.O != f) {
            float z = z();
            this.O = f;
            float z2 = z();
            invalidateSelf();
            if (z != z2) {
                I();
            }
        }
    }

    public void T(ColorStateList colorStateList) {
        this.P = true;
        if (this.N != colorStateList) {
            this.N = colorStateList;
            if (p0()) {
                this.M.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void U(boolean z) {
        if (this.L != z) {
            boolean p02 = p0();
            this.L = z;
            boolean p03 = p0();
            if (p02 != p03) {
                if (p03) {
                    x(this.M);
                } else {
                    r0(this.M);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void V(float f) {
        if (this.F != f) {
            this.F = f;
            invalidateSelf();
            I();
        }
    }

    public void W(float f) {
        if (this.c0 != f) {
            this.c0 = f;
            invalidateSelf();
            I();
        }
    }

    public void X(ColorStateList colorStateList) {
        if (this.H != colorStateList) {
            this.H = colorStateList;
            if (this.L0) {
                t(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Y(float f) {
        if (this.I != f) {
            this.I = f;
            this.l0.setStrokeWidth(f);
            if (this.L0) {
                this.f.l = f;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    public void Z(Drawable drawable) {
        Drawable E2 = E();
        if (E2 != drawable) {
            float C = C();
            this.R = drawable != null ? c.d0(drawable).mutate() : null;
            int[] iArr = m0.h.a.c.u.a.a;
            this.S = new RippleDrawable(m0.h.a.c.u.a.a(this.J), this.R, N0);
            float C2 = C();
            r0(E2);
            if (q0()) {
                x(this.R);
            }
            invalidateSelf();
            if (C != C2) {
                I();
            }
        }
    }

    @Override // m0.h.a.c.r.i.b
    public void a() {
        I();
        invalidateSelf();
    }

    public void a0(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            invalidateSelf();
            if (q0()) {
                I();
            }
        }
    }

    public void b0(float f) {
        if (this.U != f) {
            this.U = f;
            invalidateSelf();
            if (q0()) {
                I();
            }
        }
    }

    public void c0(float f) {
        if (this.h0 != f) {
            this.h0 = f;
            invalidateSelf();
            if (q0()) {
                I();
            }
        }
    }

    public boolean d0(int[] iArr) {
        if (Arrays.equals(this.E0, iArr)) {
            return false;
        }
        this.E0 = iArr;
        if (q0()) {
            return J(getState(), iArr);
        }
        return false;
    }

    @Override // m0.h.a.c.w.g
    public void draw(Canvas canvas) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && (i = this.f46z0) != 0) {
            if (i < 255) {
                float f2 = (float) bounds.left;
                float f3 = (float) bounds.top;
                float f4 = (float) bounds.right;
                float f5 = (float) bounds.bottom;
                i2 = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f2, f3, f4, f5, i) : canvas.saveLayerAlpha(f2, f3, f4, f5, i, 31);
            } else {
                i2 = 0;
            }
            if (!this.L0) {
                this.l0.setColor(this.f38r0);
                this.l0.setStyle(Paint.Style.FILL);
                this.f36n0.set(bounds);
                canvas.drawRoundRect(this.f36n0, D(), D(), this.l0);
            }
            if (!this.L0) {
                this.l0.setColor(this.f39s0);
                this.l0.setStyle(Paint.Style.FILL);
                Paint paint = this.l0;
                ColorFilter colorFilter = this.A0;
                if (colorFilter == null) {
                    colorFilter = this.B0;
                }
                paint.setColorFilter(colorFilter);
                this.f36n0.set(bounds);
                canvas.drawRoundRect(this.f36n0, D(), D(), this.l0);
            }
            if (this.L0) {
                super.draw(canvas);
            }
            if (this.I > 0.0f && !this.L0) {
                this.l0.setColor(this.f41u0);
                this.l0.setStyle(Paint.Style.STROKE);
                if (!this.L0) {
                    Paint paint2 = this.l0;
                    ColorFilter colorFilter2 = this.A0;
                    if (colorFilter2 == null) {
                        colorFilter2 = this.B0;
                    }
                    paint2.setColorFilter(colorFilter2);
                }
                RectF rectF = this.f36n0;
                float f6 = this.I / 2.0f;
                rectF.set(((float) bounds.left) + f6, ((float) bounds.top) + f6, ((float) bounds.right) - f6, ((float) bounds.bottom) - f6);
                float f7 = this.G - (this.I / 2.0f);
                canvas.drawRoundRect(this.f36n0, f7, f7, this.l0);
            }
            this.l0.setColor(this.f42v0);
            this.l0.setStyle(Paint.Style.FILL);
            this.f36n0.set(bounds);
            if (!this.L0) {
                canvas.drawRoundRect(this.f36n0, D(), D(), this.l0);
                i3 = 0;
            } else {
                c(new RectF(bounds), this.p0);
                i3 = 0;
                g(canvas, this.l0, this.p0, this.f.a, h());
            }
            if (p0()) {
                y(bounds, this.f36n0);
                RectF rectF2 = this.f36n0;
                float f8 = rectF2.left;
                float f9 = rectF2.top;
                canvas.translate(f8, f9);
                this.M.setBounds(i3, i3, (int) this.f36n0.width(), (int) this.f36n0.height());
                this.M.draw(canvas);
                canvas.translate(-f8, -f9);
            }
            if (o0()) {
                y(bounds, this.f36n0);
                RectF rectF3 = this.f36n0;
                float f10 = rectF3.left;
                float f11 = rectF3.top;
                canvas.translate(f10, f11);
                this.Y.setBounds(i3, i3, (int) this.f36n0.width(), (int) this.f36n0.height());
                this.Y.draw(canvas);
                canvas.translate(-f10, -f11);
            }
            if (!this.J0 || this.K == null) {
                i6 = i2;
                i5 = 255;
                i4 = 0;
            } else {
                PointF pointF = this.o0;
                pointF.set(0.0f, 0.0f);
                Paint.Align align = Paint.Align.LEFT;
                if (this.K != null) {
                    float z = z() + this.c0 + this.f0;
                    if (c.y(this) == 0) {
                        pointF.x = ((float) bounds.left) + z;
                        align = Paint.Align.LEFT;
                    } else {
                        pointF.x = ((float) bounds.right) - z;
                        align = Paint.Align.RIGHT;
                    }
                    this.f37q0.a.getFontMetrics(this.f35m0);
                    Paint.FontMetrics fontMetrics = this.f35m0;
                    pointF.y = ((float) bounds.centerY()) - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
                }
                RectF rectF4 = this.f36n0;
                rectF4.setEmpty();
                if (this.K != null) {
                    float z2 = z() + this.c0 + this.f0;
                    float C = C() + this.j0 + this.g0;
                    if (c.y(this) == 0) {
                        rectF4.left = ((float) bounds.left) + z2;
                        f = ((float) bounds.right) - C;
                    } else {
                        rectF4.left = ((float) bounds.left) + C;
                        f = ((float) bounds.right) - z2;
                    }
                    rectF4.right = f;
                    rectF4.top = (float) bounds.top;
                    rectF4.bottom = (float) bounds.bottom;
                }
                i iVar = this.f37q0;
                if (iVar.f != null) {
                    iVar.a.drawableState = getState();
                    i iVar2 = this.f37q0;
                    iVar2.f.c(this.k0, iVar2.a, iVar2.b);
                }
                this.f37q0.a.setTextAlign(align);
                boolean z3 = Math.round(this.f37q0.a(this.K.toString())) > Math.round(this.f36n0.width());
                if (z3) {
                    i7 = canvas.save();
                    canvas.clipRect(this.f36n0);
                } else {
                    i7 = 0;
                }
                CharSequence charSequence = this.K;
                if (z3 && this.I0 != null) {
                    charSequence = TextUtils.ellipsize(charSequence, this.f37q0.a, this.f36n0.width(), this.I0);
                }
                int length = charSequence.length();
                PointF pointF2 = this.o0;
                i4 = 0;
                i5 = 255;
                i6 = i2;
                canvas.drawText(charSequence, 0, length, pointF2.x, pointF2.y, this.f37q0.a);
                if (z3) {
                    canvas.restoreToCount(i7);
                }
            }
            if (q0()) {
                A(bounds, this.f36n0);
                RectF rectF5 = this.f36n0;
                float f12 = rectF5.left;
                float f13 = rectF5.top;
                canvas.translate(f12, f13);
                this.R.setBounds(i4, i4, (int) this.f36n0.width(), (int) this.f36n0.height());
                int[] iArr = m0.h.a.c.u.a.a;
                this.S.setBounds(this.R.getBounds());
                this.S.jumpToCurrentState();
                this.S.draw(canvas);
                canvas.translate(-f12, -f13);
            }
            if (this.f46z0 < i5) {
                canvas.restoreToCount(i6);
            }
        }
    }

    public void e0(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (q0()) {
                this.R.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void f0(boolean z) {
        if (this.Q != z) {
            boolean q02 = q0();
            this.Q = z;
            boolean q03 = q0();
            if (q02 != q03) {
                if (q03) {
                    x(this.R);
                } else {
                    r0(this.R);
                }
                invalidateSelf();
                I();
            }
        }
    }

    public void g0(float f) {
        if (this.e0 != f) {
            float z = z();
            this.e0 = f;
            float z2 = z();
            invalidateSelf();
            if (z != z2) {
                I();
            }
        }
    }

    public int getAlpha() {
        return this.f46z0;
    }

    public ColorFilter getColorFilter() {
        return this.A0;
    }

    public int getIntrinsicHeight() {
        return (int) this.F;
    }

    public int getIntrinsicWidth() {
        return Math.min(Math.round(C() + this.f37q0.a(this.K.toString()) + z() + this.c0 + this.f0 + this.g0 + this.j0), this.K0);
    }

    @Override // m0.h.a.c.w.g
    public int getOpacity() {
        return -3;
    }

    @Override // m0.h.a.c.w.g
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.G);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.F, this.G);
        }
        outline.setAlpha(((float) this.f46z0) / 255.0f);
    }

    public void h0(float f) {
        if (this.d0 != f) {
            float z = z();
            this.d0 = f;
            float z2 = z();
            invalidateSelf();
            if (z != z2) {
                I();
            }
        }
    }

    public void i0(ColorStateList colorStateList) {
        if (this.J != colorStateList) {
            this.J = colorStateList;
            this.G0 = this.F0 ? m0.h.a.c.u.a.a(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // m0.h.a.c.w.g
    public boolean isStateful() {
        ColorStateList colorStateList;
        if (G(this.D) || G(this.E) || G(this.H)) {
            return true;
        }
        if (this.F0 && G(this.G0)) {
            return true;
        }
        m0.h.a.c.t.b bVar = this.f37q0.f;
        if ((bVar == null || (colorStateList = bVar.b) == null || !colorStateList.isStateful()) ? false : true) {
            return true;
        }
        if ((this.X && this.Y != null && this.W) || H(this.M) || H(this.Y) || G(this.C0)) {
            return true;
        }
        return false;
    }

    public void j0(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        if (!TextUtils.equals(this.K, charSequence)) {
            this.K = charSequence;
            this.f37q0.d = true;
            invalidateSelf();
            I();
        }
    }

    public void k0(m0.h.a.c.t.b bVar) {
        i iVar = this.f37q0;
        Context context = this.k0;
        if (iVar.f != bVar) {
            iVar.f = bVar;
            if (bVar != null) {
                TextPaint textPaint = iVar.a;
                d dVar = iVar.b;
                bVar.a();
                bVar.d(textPaint, bVar.l);
                bVar.b(context, new m0.h.a.c.t.c(bVar, textPaint, dVar));
                i.b bVar2 = iVar.e.get();
                if (bVar2 != null) {
                    iVar.a.drawableState = bVar2.getState();
                }
                bVar.c(context, iVar.a, iVar.b);
                iVar.d = true;
            }
            i.b bVar3 = iVar.e.get();
            if (bVar3 != null) {
                bVar3.a();
                bVar3.onStateChange(bVar3.getState());
            }
        }
    }

    public void l0(float f) {
        if (this.g0 != f) {
            this.g0 = f;
            invalidateSelf();
            I();
        }
    }

    public void m0(float f) {
        if (this.f0 != f) {
            this.f0 = f;
            invalidateSelf();
            I();
        }
    }

    public void n0(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            this.G0 = z ? m0.h.a.c.u.a.a(this.J) : null;
            onStateChange(getState());
        }
    }

    public final boolean o0() {
        return this.X && this.Y != null && this.f44x0;
    }

    public boolean onLayoutDirectionChanged(int i) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (p0()) {
            onLayoutDirectionChanged |= c.S(this.M, i);
        }
        if (o0()) {
            onLayoutDirectionChanged |= c.S(this.Y, i);
        }
        if (q0()) {
            onLayoutDirectionChanged |= c.S(this.R, i);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    public boolean onLevelChange(int i) {
        boolean onLevelChange = super.onLevelChange(i);
        if (p0()) {
            onLevelChange |= this.M.setLevel(i);
        }
        if (o0()) {
            onLevelChange |= this.Y.setLevel(i);
        }
        if (q0()) {
            onLevelChange |= this.R.setLevel(i);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    @Override // m0.h.a.c.w.g, m0.h.a.c.r.i.b
    public boolean onStateChange(int[] iArr) {
        if (this.L0) {
            super.onStateChange(iArr);
        }
        return J(iArr, this.E0);
    }

    public final boolean p0() {
        return this.L && this.M != null;
    }

    public final boolean q0() {
        return this.Q && this.R != null;
    }

    public final void r0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // m0.h.a.c.w.g
    public void setAlpha(int i) {
        if (this.f46z0 != i) {
            this.f46z0 = i;
            invalidateSelf();
        }
    }

    @Override // m0.h.a.c.w.g
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.A0 != colorFilter) {
            this.A0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // m0.h.a.c.w.g
    public void setTintList(ColorStateList colorStateList) {
        if (this.C0 != colorStateList) {
            this.C0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // m0.h.a.c.w.g
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.D0 != mode) {
            this.D0 = mode;
            this.B0 = m0.h.a.c.a.C(this, this.C0, mode);
            invalidateSelf();
        }
    }

    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (p0()) {
            visible |= this.M.setVisible(z, z2);
        }
        if (o0()) {
            visible |= this.Y.setVisible(z, z2);
        }
        if (q0()) {
            visible |= this.R.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void x(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            c.S(drawable, c.y(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.R) {
                if (drawable.isStateful()) {
                    drawable.setState(this.E0);
                }
                drawable.setTintList(this.T);
                return;
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
            Drawable drawable2 = this.M;
            if (drawable == drawable2 && this.P) {
                drawable2.setTintList(this.N);
            }
        }
    }

    public final void y(Rect rect, RectF rectF) {
        float f;
        rectF.setEmpty();
        if (p0() || o0()) {
            float f2 = this.c0 + this.d0;
            float F2 = F();
            if (c.y(this) == 0) {
                float f3 = ((float) rect.left) + f2;
                rectF.left = f3;
                rectF.right = f3 + F2;
            } else {
                float f4 = ((float) rect.right) - f2;
                rectF.right = f4;
                rectF.left = f4 - F2;
            }
            Drawable drawable = this.f44x0 ? this.Y : this.M;
            float f5 = this.O;
            if (f5 <= 0.0f && drawable != null) {
                f5 = (float) Math.ceil((double) TypedValue.applyDimension(1, (float) 24, this.k0.getResources().getDisplayMetrics()));
                if (((float) drawable.getIntrinsicHeight()) <= f5) {
                    f = (float) drawable.getIntrinsicHeight();
                    float exactCenterY = rect.exactCenterY() - (f / 2.0f);
                    rectF.top = exactCenterY;
                    rectF.bottom = exactCenterY + f;
                }
            }
            f = f5;
            float exactCenterY2 = rect.exactCenterY() - (f / 2.0f);
            rectF.top = exactCenterY2;
            rectF.bottom = exactCenterY2 + f;
        }
    }

    public float z() {
        if (!p0() && !o0()) {
            return 0.0f;
        }
        return F() + this.d0 + this.e0;
    }
}
