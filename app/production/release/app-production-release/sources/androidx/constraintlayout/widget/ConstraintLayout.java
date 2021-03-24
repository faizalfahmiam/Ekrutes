package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import s0.f.b.h.e;
import s0.f.b.h.f;
import s0.f.b.h.g;
import s0.f.b.h.l.b;
import s0.f.c.c;
import s0.f.c.d;
import s0.f.c.e;
import s0.f.c.h;
import s0.f.c.i;
import s0.f.c.k;

public class ConstraintLayout extends ViewGroup {
    public SparseArray<View> f = new SparseArray<>();
    public ArrayList<c> g = new ArrayList<>(4);
    public e h = new e();
    public int i = 0;
    public int j = 0;
    public int k = Integer.MAX_VALUE;
    public int l = Integer.MAX_VALUE;
    public boolean m = true;
    public int n = 257;
    public s0.f.c.e o = null;
    public d p = null;
    public int q = -1;
    public HashMap<String, Integer> r = new HashMap<>();
    public int s = -1;
    public int t = -1;
    public SparseArray<s0.f.b.h.d> u = new SparseArray<>();
    public b v;
    public int w;
    public int x;

    public static class a extends ViewGroup.MarginLayoutParams {
        public float A = 0.5f;
        public String B = null;
        public int C = 1;
        public float D = -1.0f;
        public float E = -1.0f;
        public int F = 0;
        public int G = 0;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public float N = 1.0f;
        public float O = 1.0f;
        public int P = -1;
        public int Q = -1;
        public int R = -1;
        public boolean S = false;
        public boolean T = false;
        public String U = null;
        public boolean V = true;
        public boolean W = true;
        public boolean X = false;
        public boolean Y = false;
        public boolean Z = false;
        public int a = -1;
        public boolean a0 = false;
        public int b = -1;
        public int b0 = -1;
        public float c = -1.0f;
        public int c0 = -1;
        public int d = -1;
        public int d0 = -1;
        public int e = -1;
        public int e0 = -1;
        public int f = -1;
        public int f0 = -1;
        public int g = -1;
        public int g0 = -1;
        public int h = -1;
        public float h0 = 0.5f;
        public int i = -1;
        public int i0;
        public int j = -1;
        public int j0;
        public int k = -1;
        public float k0;
        public int l = -1;
        public s0.f.b.h.d l0 = new s0.f.b.h.d();
        public int m = -1;
        public int n = 0;
        public float o = 0.0f;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = -1;
        public int t = -1;
        public int u = -1;
        public int v = -1;
        public int w = -1;
        public int x = -1;
        public int y = -1;
        public float z = 0.5f;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a  reason: collision with other inner class name */
        public static class C0002a {
            public static final SparseIntArray a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                a = sparseIntArray;
                sparseIntArray.append(64, 8);
                sparseIntArray.append(65, 9);
                sparseIntArray.append(67, 10);
                sparseIntArray.append(68, 11);
                sparseIntArray.append(74, 12);
                sparseIntArray.append(73, 13);
                sparseIntArray.append(46, 14);
                sparseIntArray.append(45, 15);
                sparseIntArray.append(43, 16);
                sparseIntArray.append(47, 2);
                sparseIntArray.append(49, 3);
                sparseIntArray.append(48, 4);
                sparseIntArray.append(82, 49);
                sparseIntArray.append(83, 50);
                sparseIntArray.append(53, 5);
                sparseIntArray.append(54, 6);
                sparseIntArray.append(55, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(69, 17);
                sparseIntArray.append(70, 18);
                sparseIntArray.append(52, 19);
                sparseIntArray.append(51, 20);
                sparseIntArray.append(86, 21);
                sparseIntArray.append(89, 22);
                sparseIntArray.append(87, 23);
                sparseIntArray.append(84, 24);
                sparseIntArray.append(88, 25);
                sparseIntArray.append(85, 26);
                sparseIntArray.append(60, 29);
                sparseIntArray.append(75, 30);
                sparseIntArray.append(50, 44);
                sparseIntArray.append(62, 45);
                sparseIntArray.append(77, 46);
                sparseIntArray.append(61, 47);
                sparseIntArray.append(76, 48);
                sparseIntArray.append(41, 27);
                sparseIntArray.append(40, 28);
                sparseIntArray.append(78, 31);
                sparseIntArray.append(56, 32);
                sparseIntArray.append(80, 33);
                sparseIntArray.append(79, 34);
                sparseIntArray.append(81, 35);
                sparseIntArray.append(58, 36);
                sparseIntArray.append(57, 37);
                sparseIntArray.append(59, 38);
                sparseIntArray.append(63, 39);
                sparseIntArray.append(72, 40);
                sparseIntArray.append(66, 41);
                sparseIntArray.append(44, 42);
                sparseIntArray.append(42, 43);
                sparseIntArray.append(71, 51);
            }
        }

        public a(int i2, int i3) {
            super(i2, i3);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            int i2;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                int i4 = C0002a.a.get(index);
                switch (i4) {
                    case 1:
                        this.R = obtainStyledAttributes.getInt(index, this.R);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.m);
                        this.m = resourceId;
                        if (resourceId == -1) {
                            this.m = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 3:
                        this.n = obtainStyledAttributes.getDimensionPixelSize(index, this.n);
                        continue;
                    case 4:
                        float f2 = obtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        this.o = f2;
                        if (f2 < 0.0f) {
                            this.o = (360.0f - f2) % 360.0f;
                        } else {
                            continue;
                        }
                    case 5:
                        this.a = obtainStyledAttributes.getDimensionPixelOffset(index, this.a);
                        continue;
                    case 6:
                        this.b = obtainStyledAttributes.getDimensionPixelOffset(index, this.b);
                        continue;
                    case 7:
                        this.c = obtainStyledAttributes.getFloat(index, this.c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.d);
                        this.d = resourceId2;
                        if (resourceId2 == -1) {
                            this.d = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.e);
                        this.e = resourceId3;
                        if (resourceId3 == -1) {
                            this.e = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f);
                        this.f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId5;
                        if (resourceId5 == -1) {
                            this.g = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId6;
                        if (resourceId6 == -1) {
                            this.h = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.i);
                        this.i = resourceId7;
                        if (resourceId7 == -1) {
                            this.i = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.j);
                        this.j = resourceId8;
                        if (resourceId8 == -1) {
                            this.j = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.k);
                        this.k = resourceId9;
                        if (resourceId9 == -1) {
                            this.k = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId10;
                        if (resourceId10 == -1) {
                            this.l = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.p);
                        this.p = resourceId11;
                        if (resourceId11 == -1) {
                            this.p = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.q);
                        this.q = resourceId12;
                        if (resourceId12 == -1) {
                            this.q = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.r);
                        this.r = resourceId13;
                        if (resourceId13 == -1) {
                            this.r = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.s);
                        this.s = resourceId14;
                        if (resourceId14 == -1) {
                            this.s = obtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                    case 21:
                        this.t = obtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        continue;
                    case 22:
                        this.u = obtainStyledAttributes.getDimensionPixelSize(index, this.u);
                        continue;
                    case 23:
                        this.v = obtainStyledAttributes.getDimensionPixelSize(index, this.v);
                        continue;
                    case 24:
                        this.w = obtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        continue;
                    case 25:
                        this.x = obtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        continue;
                    case 26:
                        this.y = obtainStyledAttributes.getDimensionPixelSize(index, this.y);
                        continue;
                    case 27:
                        this.S = obtainStyledAttributes.getBoolean(index, this.S);
                        continue;
                    case 28:
                        this.T = obtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                    case 29:
                        this.z = obtainStyledAttributes.getFloat(index, this.z);
                        continue;
                    case 30:
                        this.A = obtainStyledAttributes.getFloat(index, this.A);
                        continue;
                    case 31:
                        int i5 = obtainStyledAttributes.getInt(index, 0);
                        this.H = i5;
                        if (i5 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 32:
                        int i6 = obtainStyledAttributes.getInt(index, 0);
                        this.I = i6;
                        if (i6 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            continue;
                        }
                    case 33:
                        try {
                            this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                    case 34:
                        try {
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                    case 35:
                        this.N = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        continue;
                    case 36:
                        try {
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                    case 37:
                        try {
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                    case 38:
                        this.O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                    default:
                        switch (i4) {
                            case 44:
                                String string = obtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string == null) {
                                    break;
                                } else {
                                    int length = string.length();
                                    int indexOf = this.B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i2 = 0;
                                    } else {
                                        String substring = this.B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i2 = indexOf + 1;
                                    }
                                    int indexOf2 = this.B.indexOf(58);
                                    if (indexOf2 >= 0 && indexOf2 < length - 1) {
                                        String substring2 = this.B.substring(i2, indexOf2);
                                        String substring3 = this.B.substring(indexOf2 + 1);
                                        if (substring2.length() > 0 && substring3.length() > 0) {
                                            try {
                                                float parseFloat = Float.parseFloat(substring2);
                                                float parseFloat2 = Float.parseFloat(substring3);
                                                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(parseFloat2 / parseFloat);
                                                        break;
                                                    } else {
                                                        Math.abs(parseFloat / parseFloat2);
                                                        break;
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String substring4 = this.B.substring(i2);
                                        if (substring4.length() <= 0) {
                                            break;
                                        } else {
                                            Float.parseFloat(substring4);
                                            continue;
                                            continue;
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                continue;
                            case 46:
                                this.E = obtainStyledAttributes.getFloat(index, this.E);
                                continue;
                            case 47:
                                this.F = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 48:
                                this.G = obtainStyledAttributes.getInt(index, 0);
                                continue;
                            case 49:
                                this.P = obtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                continue;
                            case 50:
                                this.Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                continue;
                            case 51:
                                this.U = obtainStyledAttributes.getString(index);
                                continue;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i2 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i2 == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i3 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i3 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.V = false;
                if (i2 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.W = false;
                if (i3 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.c != -1.0f || this.a != -1 || this.b != -1) {
                this.Y = true;
                this.V = true;
                this.W = true;
                if (!(this.l0 instanceof f)) {
                    this.l0 = new f();
                }
                ((f) this.l0).Q(this.R);
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:70:0x00ce, code lost:
            if (r1 > 0) goto L_0x00d0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:76:0x00dd, code lost:
            if (r1 > 0) goto L_0x00d0;
         */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x004c  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0053  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x0060  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x0066  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0078  */
        /* JADX WARNING: Removed duplicated region for block: B:35:0x0080  */
        /* JADX WARNING: Removed duplicated region for block: B:79:0x00e4  */
        /* JADX WARNING: Removed duplicated region for block: B:83:0x00ef  */
        @android.annotation.TargetApi(17)
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void resolveLayoutDirection(int r10) {
            /*
            // Method dump skipped, instructions count: 253
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a.resolveLayoutDirection(int):void");
        }
    }

    public class b implements b.AbstractC0210b {
        public ConstraintLayout a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public b(ConstraintLayout constraintLayout) {
            this.a = constraintLayout;
        }

        public final boolean a(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        /* JADX WARNING: Removed duplicated region for block: B:115:0x0195  */
        /* JADX WARNING: Removed duplicated region for block: B:120:0x01a6  */
        /* JADX WARNING: Removed duplicated region for block: B:124:0x01bb  */
        /* JADX WARNING: Removed duplicated region for block: B:125:0x01bd  */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x01c0  */
        /* JADX WARNING: Removed duplicated region for block: B:128:0x01c2  */
        /* JADX WARNING: Removed duplicated region for block: B:131:0x01c7 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:135:0x01cf A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x01d8  */
        /* JADX WARNING: Removed duplicated region for block: B:145:0x01e3  */
        /* JADX WARNING: Removed duplicated region for block: B:150:0x01ee A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:151:0x01ef  */
        /* JADX WARNING: Removed duplicated region for block: B:56:0x00c1  */
        /* JADX WARNING: Removed duplicated region for block: B:95:0x013a  */
        @android.annotation.SuppressLint({"WrongCall"})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(s0.f.b.h.d r18, s0.f.b.h.l.b.a r19) {
            /*
            // Method dump skipped, instructions count: 740
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.b(s0.f.b.h.d, s0.f.b.h.l.b$a):void");
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        this.v = bVar;
        this.w = 0;
        this.x = 0;
        e eVar = this.h;
        eVar.b0 = this;
        eVar.o0 = bVar;
        eVar.f62n0.f = bVar;
        this.f.put(getId(), this);
        this.o = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, k.b, 0, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == 9) {
                    this.i = obtainStyledAttributes.getDimensionPixelOffset(index, this.i);
                } else if (index == 10) {
                    this.j = obtainStyledAttributes.getDimensionPixelOffset(index, this.j);
                } else if (index == 7) {
                    this.k = obtainStyledAttributes.getDimensionPixelOffset(index, this.k);
                } else if (index == 8) {
                    this.l = obtainStyledAttributes.getDimensionPixelOffset(index, this.l);
                } else if (index == 90) {
                    this.n = obtainStyledAttributes.getInt(index, this.n);
                } else if (index == 39) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            this.p = new d(getContext(), this, resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.p = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        s0.f.c.e eVar2 = new s0.f.c.e();
                        this.o = eVar2;
                        eVar2.d(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.o = null;
                    }
                    this.q = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.h.Z(this.n);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    /* JADX WARNING: Removed duplicated region for block: B:155:0x0309  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00f4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0148  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(boolean r22, android.view.View r23, s0.f.b.h.d r24, androidx.constraintlayout.widget.ConstraintLayout.a r25, android.util.SparseArray<s0.f.b.h.d> r26) {
        /*
        // Method dump skipped, instructions count: 877
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a(boolean, android.view.View, s0.f.b.h.d, androidx.constraintlayout.widget.ConstraintLayout$a, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i2, layoutParams);
    }

    /* renamed from: b */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public Object c(int i2, Object obj) {
        if (i2 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.r;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.r.get(str);
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public View d(int i2) {
        return this.f.get(i2);
    }

    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<c> arrayList = this.g;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.g.get(i2).j();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = (float) getWidth();
            float height = (float) getHeight();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i4 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i5 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = (float) i4;
                        float f3 = (float) i5;
                        float f4 = (float) (i4 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float parseInt4 = (float) (i5 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        canvas.drawLine(f4, f3, f4, parseInt4, paint);
                        canvas.drawLine(f4, parseInt4, f2, parseInt4, paint);
                        canvas.drawLine(f2, parseInt4, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, parseInt4, paint);
                        canvas.drawLine(f2, parseInt4, f4, f3, paint);
                    }
                }
            }
        }
    }

    public final s0.f.b.h.d e(View view) {
        if (view == this) {
            return this.h;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).l0;
    }

    public boolean f() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    public void forceLayout() {
        this.m = true;
        this.s = -1;
        this.t = -1;
        super.forceLayout();
    }

    public void g(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        b bVar = this.v;
        int i6 = bVar.e;
        int resolveSizeAndState = ViewGroup.resolveSizeAndState(i4 + bVar.d, i2, 0);
        int min = Math.min(this.k, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.l, ViewGroup.resolveSizeAndState(i5 + i6, i3, 0) & 16777215);
        if (z) {
            min |= 16777216;
        }
        if (z2) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.s = min;
        this.t = min2;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public int getMaxHeight() {
        return this.l;
    }

    public int getMaxWidth() {
        return this.k;
    }

    public int getMinHeight() {
        return this.j;
    }

    public int getMinWidth() {
        return this.i;
    }

    public int getOptimizationLevel() {
        return this.h.f70x0;
    }

    public void h(int i2, Object obj, Object obj2) {
        if (i2 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.r == null) {
                this.r = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.r.put(str, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    public final boolean i() {
        int i2;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        String str;
        int e;
        int i4;
        boolean z4;
        boolean z5;
        int i5;
        int i6;
        NoSuchMethodException e2;
        IllegalAccessException e3;
        InvocationTargetException e4;
        String str2;
        s0.f.b.h.d dVar;
        int childCount = getChildCount();
        int i7 = 0;
        while (true) {
            i2 = 1;
            if (i7 >= childCount) {
                z = false;
                break;
            } else if (getChildAt(i7).isLayoutRequested()) {
                z = true;
                break;
            } else {
                i7++;
            }
        }
        if (!z) {
            return z;
        }
        boolean isInEditMode = isInEditMode();
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            s0.f.b.h.d e5 = e(getChildAt(i8));
            if (e5 != null) {
                e5.B();
            }
        }
        int i9 = -1;
        if (isInEditMode) {
            for (int i10 = 0; i10 < childCount2; i10++) {
                View childAt = getChildAt(i10);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    h(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    int id = childAt.getId();
                    if (id != 0) {
                        View view = this.f.get(id);
                        if (view == null && (view = findViewById(id)) != null && view != this && view.getParent() == this) {
                            onViewAdded(view);
                        }
                        if (view != this) {
                            dVar = view == null ? null : ((a) view.getLayoutParams()).l0;
                            dVar.d0 = resourceName;
                        }
                    }
                    dVar = this.h;
                    dVar.d0 = resourceName;
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.q != -1) {
            for (int i11 = 0; i11 < childCount2; i11++) {
                View childAt2 = getChildAt(i11);
                if (childAt2.getId() == this.q && (childAt2 instanceof s0.f.c.f)) {
                    this.o = ((s0.f.c.f) childAt2).getConstraintSet();
                }
            }
        }
        s0.f.c.e eVar = this.o;
        if (eVar != null) {
            int childCount3 = getChildCount();
            HashSet hashSet = new HashSet(eVar.c.keySet());
            int i12 = 0;
            while (i12 < childCount3) {
                View childAt3 = getChildAt(i12);
                int id2 = childAt3.getId();
                if (!eVar.c.containsKey(Integer.valueOf(id2))) {
                    StringBuilder s2 = m0.b.a.a.a.s("id unknown ");
                    try {
                        str2 = childAt3.getContext().getResources().getResourceEntryName(childAt3.getId());
                    } catch (Exception unused2) {
                        str2 = "UNKNOWN";
                    }
                    s2.append(str2);
                    Log.w("ConstraintSet", s2.toString());
                } else if (eVar.b && id2 == i9) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                } else if (id2 != i9) {
                    if (eVar.c.containsKey(Integer.valueOf(id2))) {
                        hashSet.remove(Integer.valueOf(id2));
                        e.a aVar = eVar.c.get(Integer.valueOf(id2));
                        if (childAt3 instanceof s0.f.c.a) {
                            aVar.d.d0 = i2;
                        }
                        int i13 = aVar.d.d0;
                        if (i13 != i9 && i13 == i2) {
                            s0.f.c.a aVar2 = (s0.f.c.a) childAt3;
                            aVar2.setId(id2);
                            aVar2.setType(aVar.d.b0);
                            aVar2.setMargin(aVar.d.c0);
                            aVar2.setAllowsGoneWidget(aVar.d.j0);
                            e.b bVar = aVar.d;
                            int[] iArr = bVar.e0;
                            if (iArr != null) {
                                aVar2.setReferencedIds(iArr);
                            } else {
                                String str3 = bVar.f0;
                                if (str3 != null) {
                                    bVar.e0 = eVar.b(aVar2, str3);
                                    aVar2.setReferencedIds(aVar.d.e0);
                                }
                            }
                        }
                        a aVar3 = (a) childAt3.getLayoutParams();
                        aVar3.a();
                        aVar.a(aVar3);
                        HashMap<String, s0.f.c.b> hashMap = aVar.f;
                        i5 = childCount3;
                        Class<?> cls = childAt3.getClass();
                        for (String str4 : hashMap.keySet()) {
                            s0.f.c.b bVar2 = hashMap.get(str4);
                            String h2 = m0.b.a.a.a.h("set", str4);
                            try {
                                switch (bVar2.b.ordinal()) {
                                    case 0:
                                        i6 = childCount2;
                                        cls.getMethod(h2, Integer.TYPE).invoke(childAt3, Integer.valueOf(bVar2.c));
                                        break;
                                    case 1:
                                        i6 = childCount2;
                                        cls.getMethod(h2, Float.TYPE).invoke(childAt3, Float.valueOf(bVar2.d));
                                        break;
                                    case 2:
                                        i6 = childCount2;
                                        cls.getMethod(h2, Integer.TYPE).invoke(childAt3, Integer.valueOf(bVar2.g));
                                        break;
                                    case 3:
                                        i6 = childCount2;
                                        Method method = cls.getMethod(h2, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(bVar2.g);
                                        method.invoke(childAt3, colorDrawable);
                                        break;
                                    case 4:
                                        i6 = childCount2;
                                        cls.getMethod(h2, CharSequence.class).invoke(childAt3, bVar2.e);
                                        break;
                                    case 5:
                                        i6 = childCount2;
                                        cls.getMethod(h2, Boolean.TYPE).invoke(childAt3, Boolean.valueOf(bVar2.f));
                                        break;
                                    case 6:
                                        i6 = childCount2;
                                        try {
                                            cls.getMethod(h2, Float.TYPE).invoke(childAt3, Float.valueOf(bVar2.d));
                                        } catch (NoSuchMethodException e6) {
                                            e2 = e6;
                                            Log.e("TransitionLayout", e2.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + str4 + "\" not found on " + cls.getName());
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(cls.getName());
                                            sb.append(" must have a method ");
                                            sb.append(h2);
                                            Log.e("TransitionLayout", sb.toString());
                                            z = z;
                                            hashMap = hashMap;
                                            isInEditMode = isInEditMode;
                                            childCount2 = i6;
                                        } catch (IllegalAccessException e7) {
                                            e3 = e7;
                                            StringBuilder w2 = m0.b.a.a.a.w(" Custom Attribute \"", str4, "\" not found on ");
                                            w2.append(cls.getName());
                                            Log.e("TransitionLayout", w2.toString());
                                            e3.printStackTrace();
                                            z = z;
                                            hashMap = hashMap;
                                            isInEditMode = isInEditMode;
                                            childCount2 = i6;
                                        } catch (InvocationTargetException e8) {
                                            e4 = e8;
                                            StringBuilder w3 = m0.b.a.a.a.w(" Custom Attribute \"", str4, "\" not found on ");
                                            w3.append(cls.getName());
                                            Log.e("TransitionLayout", w3.toString());
                                            e4.printStackTrace();
                                            z = z;
                                            hashMap = hashMap;
                                            isInEditMode = isInEditMode;
                                            childCount2 = i6;
                                        }
                                    default:
                                        i6 = childCount2;
                                        break;
                                }
                            } catch (NoSuchMethodException e9) {
                                e2 = e9;
                                i6 = childCount2;
                                Log.e("TransitionLayout", e2.getMessage());
                                Log.e("TransitionLayout", " Custom Attribute \"" + str4 + "\" not found on " + cls.getName());
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(cls.getName());
                                sb2.append(" must have a method ");
                                sb2.append(h2);
                                Log.e("TransitionLayout", sb2.toString());
                                z = z;
                                hashMap = hashMap;
                                isInEditMode = isInEditMode;
                                childCount2 = i6;
                            } catch (IllegalAccessException e10) {
                                e3 = e10;
                                i6 = childCount2;
                                StringBuilder w22 = m0.b.a.a.a.w(" Custom Attribute \"", str4, "\" not found on ");
                                w22.append(cls.getName());
                                Log.e("TransitionLayout", w22.toString());
                                e3.printStackTrace();
                                z = z;
                                hashMap = hashMap;
                                isInEditMode = isInEditMode;
                                childCount2 = i6;
                            } catch (InvocationTargetException e11) {
                                e4 = e11;
                                i6 = childCount2;
                                StringBuilder w32 = m0.b.a.a.a.w(" Custom Attribute \"", str4, "\" not found on ");
                                w32.append(cls.getName());
                                Log.e("TransitionLayout", w32.toString());
                                e4.printStackTrace();
                                z = z;
                                hashMap = hashMap;
                                isInEditMode = isInEditMode;
                                childCount2 = i6;
                            }
                            z = z;
                            hashMap = hashMap;
                            isInEditMode = isInEditMode;
                            childCount2 = i6;
                        }
                        z5 = z;
                        z4 = isInEditMode;
                        i4 = childCount2;
                        childAt3.setLayoutParams(aVar3);
                        e.d dVar2 = aVar.b;
                        if (dVar2.c == 0) {
                            childAt3.setVisibility(dVar2.b);
                        }
                        childAt3.setAlpha(aVar.b.d);
                        childAt3.setRotation(aVar.e.b);
                        childAt3.setRotationX(aVar.e.c);
                        childAt3.setRotationY(aVar.e.d);
                        childAt3.setScaleX(aVar.e.e);
                        childAt3.setScaleY(aVar.e.f);
                        if (!Float.isNaN(aVar.e.g)) {
                            childAt3.setPivotX(aVar.e.g);
                        }
                        if (!Float.isNaN(aVar.e.h)) {
                            childAt3.setPivotY(aVar.e.h);
                        }
                        childAt3.setTranslationX(aVar.e.i);
                        childAt3.setTranslationY(aVar.e.j);
                        childAt3.setTranslationZ(aVar.e.k);
                        e.C0211e eVar2 = aVar.e;
                        if (eVar2.l) {
                            childAt3.setElevation(eVar2.m);
                        }
                    } else {
                        i5 = childCount3;
                        z5 = z;
                        z4 = isInEditMode;
                        i4 = childCount2;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                    i12++;
                    i2 = 1;
                    i9 = -1;
                    childCount3 = i5;
                    z = z5;
                    isInEditMode = z4;
                    childCount2 = i4;
                }
                i5 = childCount3;
                z5 = z;
                z4 = isInEditMode;
                i4 = childCount2;
                i12++;
                i2 = 1;
                i9 = -1;
                childCount3 = i5;
                z = z5;
                isInEditMode = z4;
                childCount2 = i4;
            }
            z3 = z;
            z2 = isInEditMode;
            i3 = childCount2;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                e.a aVar4 = eVar.c.get(num);
                int i14 = aVar4.d.d0;
                if (i14 != -1 && i14 == 1) {
                    s0.f.c.a aVar5 = new s0.f.c.a(getContext());
                    aVar5.setId(num.intValue());
                    e.b bVar3 = aVar4.d;
                    int[] iArr2 = bVar3.e0;
                    if (iArr2 != null) {
                        aVar5.setReferencedIds(iArr2);
                    } else {
                        String str5 = bVar3.f0;
                        if (str5 != null) {
                            bVar3.e0 = eVar.b(aVar5, str5);
                            aVar5.setReferencedIds(aVar4.d.e0);
                        }
                    }
                    aVar5.setType(aVar4.d.b0);
                    aVar5.setMargin(aVar4.d.c0);
                    a b2 = generateDefaultLayoutParams();
                    aVar5.k();
                    aVar4.a(b2);
                    addView(aVar5, b2);
                }
                if (aVar4.d.a) {
                    View hVar = new h(getContext());
                    hVar.setId(num.intValue());
                    a b3 = generateDefaultLayoutParams();
                    aVar4.a(b3);
                    addView(hVar, b3);
                }
            }
        } else {
            z3 = z;
            z2 = isInEditMode;
            i3 = childCount2;
        }
        this.h.l0.clear();
        int size = this.g.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                c cVar = this.g.get(i15);
                if (cVar.isInEditMode()) {
                    cVar.setIds(cVar.j);
                }
                g gVar = cVar.i;
                if (gVar != null) {
                    s0.f.b.h.h hVar2 = (s0.f.b.h.h) gVar;
                    hVar2.f76m0 = 0;
                    Arrays.fill(hVar2.l0, (Object) null);
                    for (int i16 = 0; i16 < cVar.g; i16++) {
                        int i17 = cVar.f[i16];
                        View d = d(i17);
                        if (d == null && (e = cVar.e(this, (str = cVar.l.get(Integer.valueOf(i17))))) != 0) {
                            cVar.f[i16] = e;
                            cVar.l.put(Integer.valueOf(e), str);
                            d = d(e);
                        }
                        if (d != null) {
                            g gVar2 = cVar.i;
                            s0.f.b.h.d e12 = e(d);
                            s0.f.b.h.h hVar3 = (s0.f.b.h.h) gVar2;
                            Objects.requireNonNull(hVar3);
                            if (!(e12 == hVar3 || e12 == null)) {
                                int i18 = hVar3.f76m0 + 1;
                                s0.f.b.h.d[] dVarArr = hVar3.l0;
                                if (i18 > dVarArr.length) {
                                    hVar3.l0 = (s0.f.b.h.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                }
                                s0.f.b.h.d[] dVarArr2 = hVar3.l0;
                                int i19 = hVar3.f76m0;
                                dVarArr2[i19] = e12;
                                hVar3.f76m0 = i19 + 1;
                            }
                        }
                    }
                    cVar.i.a(this.h);
                }
            }
        }
        for (int i20 = 0; i20 < i3; i20++) {
            View childAt4 = getChildAt(i20);
            if (childAt4 instanceof i) {
                i iVar = (i) childAt4;
                if (iVar.f == -1 && !iVar.isInEditMode()) {
                    iVar.setVisibility(iVar.h);
                }
                View findViewById = findViewById(iVar.f);
                iVar.g = findViewById;
                if (findViewById != null) {
                    ((a) findViewById.getLayoutParams()).a0 = true;
                    iVar.g.setVisibility(0);
                    iVar.setVisibility(0);
                }
            }
        }
        this.u.clear();
        this.u.put(0, this.h);
        this.u.put(getId(), this.h);
        for (int i21 = 0; i21 < i3; i21++) {
            View childAt5 = getChildAt(i21);
            this.u.put(childAt5.getId(), e(childAt5));
        }
        for (int i22 = 0; i22 < i3; i22++) {
            View childAt6 = getChildAt(i22);
            s0.f.b.h.d e13 = e(childAt6);
            if (e13 != null) {
                a aVar6 = (a) childAt6.getLayoutParams();
                s0.f.b.h.e eVar3 = this.h;
                eVar3.l0.add(e13);
                s0.f.b.h.d dVar3 = e13.P;
                if (dVar3 != null) {
                    ((s0.f.b.h.k) dVar3).l0.remove(e13);
                    e13.B();
                }
                e13.P = eVar3;
                a(z2, childAt6, e13, aVar6, this.u);
            }
        }
        return z3;
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            a aVar = (a) childAt.getLayoutParams();
            s0.f.b.h.d dVar = aVar.l0;
            if ((childAt.getVisibility() != 8 || aVar.Y || aVar.Z || isInEditMode) && !aVar.a0) {
                int s2 = dVar.s();
                int t2 = dVar.t();
                int r2 = dVar.r() + s2;
                int l2 = dVar.l() + t2;
                childAt.layout(s2, t2, r2, l2);
                if ((childAt instanceof i) && (content = ((i) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(s2, t2, r2, l2);
                }
            }
        }
        int size = this.g.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.g.get(i7).h();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x0259 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x052b  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0544  */
    /* JADX WARNING: Removed duplicated region for block: B:286:0x05dc  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x0622  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x0633  */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x0638  */
    /* JADX WARNING: Removed duplicated region for block: B:431:0x05e0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01f6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r31, int r32) {
        /*
        // Method dump skipped, instructions count: 2105
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        s0.f.b.h.d e = e(view);
        if ((view instanceof h) && !(e instanceof f)) {
            a aVar = (a) view.getLayoutParams();
            f fVar = new f();
            aVar.l0 = fVar;
            aVar.Y = true;
            fVar.Q(aVar.R);
        }
        if (view instanceof c) {
            c cVar = (c) view;
            cVar.k();
            ((a) view.getLayoutParams()).Z = true;
            if (!this.g.contains(cVar)) {
                this.g.add(cVar);
            }
        }
        this.f.put(view.getId(), view);
        this.m = true;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f.remove(view.getId());
        s0.f.b.h.d e = e(view);
        this.h.l0.remove(e);
        e.B();
        this.g.remove(view);
        this.m = true;
    }

    public void removeView(View view) {
        super.removeView(view);
    }

    public void requestLayout() {
        this.m = true;
        this.s = -1;
        this.t = -1;
        super.requestLayout();
    }

    public void setConstraintSet(s0.f.c.e eVar) {
        this.o = eVar;
    }

    public void setId(int i2) {
        this.f.remove(getId());
        super.setId(i2);
        this.f.put(getId(), this);
    }

    public void setMaxHeight(int i2) {
        if (i2 != this.l) {
            this.l = i2;
            requestLayout();
        }
    }

    public void setMaxWidth(int i2) {
        if (i2 != this.k) {
            this.k = i2;
            requestLayout();
        }
    }

    public void setMinHeight(int i2) {
        if (i2 != this.j) {
            this.j = i2;
            requestLayout();
        }
    }

    public void setMinWidth(int i2) {
        if (i2 != this.i) {
            this.i = i2;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(s0.f.c.g gVar) {
        d dVar = this.p;
        if (dVar != null) {
            Objects.requireNonNull(dVar);
        }
    }

    public void setOptimizationLevel(int i2) {
        this.n = i2;
        s0.f.b.h.e eVar = this.h;
        eVar.f70x0 = i2;
        s0.f.b.d.p = eVar.Y(512);
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
