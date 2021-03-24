package u0.b.h;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import u0.b.b;
import u0.h.c.c.g;

public class x {
    public final TextView a;
    public t0 b;
    public t0 c;
    public t0 d;
    public t0 e;
    public t0 f;
    public t0 g;
    public t0 h;
    public final y i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public class a extends g {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ WeakReference c;

        public a(int i, int i2, WeakReference weakReference) {
            this.a = i;
            this.b = i2;
            this.c = weakReference;
        }

        @Override // u0.h.c.c.g
        public void c(int i) {
        }

        @Override // u0.h.c.c.g
        public void d(Typeface typeface) {
            int i;
            if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
                typeface = Typeface.create(typeface, i, (this.b & 2) != 0);
            }
            x xVar = x.this;
            WeakReference weakReference = this.c;
            if (xVar.m) {
                xVar.l = typeface;
                TextView textView = (TextView) weakReference.get();
                if (textView != null) {
                    textView.setTypeface(typeface, xVar.j);
                }
            }
        }
    }

    public x(TextView textView) {
        this.a = textView;
        this.i = new y(textView);
    }

    public static t0 c(Context context, j jVar, int i2) {
        ColorStateList d2 = jVar.d(context, i2);
        if (d2 == null) {
            return null;
        }
        t0 t0Var = new t0();
        t0Var.d = true;
        t0Var.a = d2;
        return t0Var;
    }

    public final void a(Drawable drawable, t0 t0Var) {
        if (drawable != null && t0Var != null) {
            j.f(drawable, t0Var, this.a.getDrawableState());
        }
    }

    public void b() {
        if (!(this.b == null && this.c == null && this.d == null && this.e == null)) {
            Drawable[] compoundDrawables = this.a.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f != null || this.g != null) {
            Drawable[] compoundDrawablesRelative = this.a.getCompoundDrawablesRelative();
            a(compoundDrawablesRelative[0], this.f);
            a(compoundDrawablesRelative[2], this.g);
        }
    }

    public boolean d() {
        y yVar = this.i;
        return yVar.i() && yVar.a != 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:111:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0257  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x025c  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0265  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0274  */
    /* JADX WARNING: Removed duplicated region for block: B:123:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x02f9  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0300  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0349  */
    /* JADX WARNING: Removed duplicated region for block: B:170:0x0350  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x035b  */
    /* JADX WARNING: Removed duplicated region for block: B:174:0x0360  */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0369  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x036e  */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0376  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x037b  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0384  */
    /* JADX WARNING: Removed duplicated region for block: B:186:0x0389  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x0391  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0396  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x03f9  */
    /* JADX WARNING: Removed duplicated region for block: B:222:0x0400  */
    /* JADX WARNING: Removed duplicated region for block: B:224:0x0405  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x040b  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x0419  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x044f  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x0485  */
    /* JADX WARNING: Removed duplicated region for block: B:255:0x048c  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0493  */
    /* JADX WARNING: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x010e  */
    @android.annotation.SuppressLint({"NewApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(android.util.AttributeSet r28, int r29) {
        /*
        // Method dump skipped, instructions count: 1177
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.b.h.x.e(android.util.AttributeSet, int):void");
    }

    public void f(Context context, int i2) {
        String m2;
        ColorStateList c2;
        v0 v0Var = new v0(context, context.obtainStyledAttributes(i2, b.w));
        if (v0Var.o(14)) {
            this.a.setAllCaps(v0Var.a(14, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 23 && v0Var.o(3) && (c2 = v0Var.c(3)) != null) {
            this.a.setTextColor(c2);
        }
        if (v0Var.o(0) && v0Var.f(0, -1) == 0) {
            this.a.setTextSize(0, 0.0f);
        }
        l(context, v0Var);
        if (i3 >= 26 && v0Var.o(13) && (m2 = v0Var.m(13)) != null) {
            this.a.setFontVariationSettings(m2);
        }
        v0Var.b.recycle();
        Typeface typeface = this.l;
        if (typeface != null) {
            this.a.setTypeface(typeface, this.j);
        }
    }

    public void g(int i2, int i3, int i4, int i5) {
        y yVar = this.i;
        if (yVar.i()) {
            DisplayMetrics displayMetrics = yVar.j.getResources().getDisplayMetrics();
            yVar.j(TypedValue.applyDimension(i5, (float) i2, displayMetrics), TypedValue.applyDimension(i5, (float) i3, displayMetrics), TypedValue.applyDimension(i5, (float) i4, displayMetrics));
            if (yVar.g()) {
                yVar.a();
            }
        }
    }

    public void h(int[] iArr, int i2) {
        y yVar = this.i;
        if (yVar.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i2 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = yVar.j.getResources().getDisplayMetrics();
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr2[i3] = Math.round(TypedValue.applyDimension(i2, (float) iArr[i3], displayMetrics));
                    }
                }
                yVar.f = yVar.b(iArr2);
                if (!yVar.h()) {
                    StringBuilder s = o0.b.a.a.a.s("None of the preset sizes is valid: ");
                    s.append(Arrays.toString(iArr));
                    throw new IllegalArgumentException(s.toString());
                }
            } else {
                yVar.g = false;
            }
            if (yVar.g()) {
                yVar.a();
            }
        }
    }

    public void i(int i2) {
        y yVar = this.i;
        if (!yVar.i()) {
            return;
        }
        if (i2 == 0) {
            yVar.a = 0;
            yVar.d = -1.0f;
            yVar.e = -1.0f;
            yVar.c = -1.0f;
            yVar.f = new int[0];
            yVar.b = false;
        } else if (i2 == 1) {
            DisplayMetrics displayMetrics = yVar.j.getResources().getDisplayMetrics();
            yVar.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (yVar.g()) {
                yVar.a();
            }
        } else {
            throw new IllegalArgumentException(o0.b.a.a.a.c("Unknown auto-size text type: ", i2));
        }
    }

    public void j(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new t0();
        }
        t0 t0Var = this.h;
        t0Var.a = colorStateList;
        t0Var.d = colorStateList != null;
        this.b = t0Var;
        this.c = t0Var;
        this.d = t0Var;
        this.e = t0Var;
        this.f = t0Var;
        this.g = t0Var;
    }

    public void k(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new t0();
        }
        t0 t0Var = this.h;
        t0Var.b = mode;
        t0Var.c = mode != null;
        this.b = t0Var;
        this.c = t0Var;
        this.d = t0Var;
        this.e = t0Var;
        this.f = t0Var;
        this.g = t0Var;
    }

    public final void l(Context context, v0 v0Var) {
        String m2;
        Typeface typeface;
        Typeface typeface2;
        int i2 = Build.VERSION.SDK_INT;
        this.j = v0Var.j(2, this.j);
        boolean z = false;
        if (i2 >= 28) {
            int j2 = v0Var.j(11, -1);
            this.k = j2;
            if (j2 != -1) {
                this.j = (this.j & 2) | 0;
            }
        }
        int i3 = 10;
        if (v0Var.o(10) || v0Var.o(12)) {
            this.l = null;
            if (v0Var.o(12)) {
                i3 = 12;
            }
            int i4 = this.k;
            int i5 = this.j;
            if (!context.isRestricted()) {
                try {
                    Typeface i6 = v0Var.i(i3, this.j, new a(i4, i5, new WeakReference(this.a)));
                    if (i6 != null) {
                        if (i2 >= 28 && this.k != -1) {
                            i6 = Typeface.create(Typeface.create(i6, 0), this.k, (this.j & 2) != 0);
                        }
                        this.l = i6;
                    }
                    this.m = this.l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.l == null && (m2 = v0Var.m(i3)) != null) {
                if (i2 < 28 || this.k == -1) {
                    typeface = Typeface.create(m2, this.j);
                } else {
                    Typeface create = Typeface.create(m2, 0);
                    int i7 = this.k;
                    if ((this.j & 2) != 0) {
                        z = true;
                    }
                    typeface = Typeface.create(create, i7, z);
                }
                this.l = typeface;
            }
        } else if (v0Var.o(1)) {
            this.m = false;
            int j3 = v0Var.j(1, 1);
            if (j3 == 1) {
                typeface2 = Typeface.SANS_SERIF;
            } else if (j3 == 2) {
                typeface2 = Typeface.SERIF;
            } else if (j3 == 3) {
                typeface2 = Typeface.MONOSPACE;
            } else {
                return;
            }
            this.l = typeface2;
        }
    }
}
