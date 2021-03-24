package s0.t.b;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class u extends x {
    public t d;
    public t e;

    public class a extends o {
        public a(Context context) {
            super(context);
        }

        @Override // s0.t.b.o, androidx.recyclerview.widget.RecyclerView.z
        public void c(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
            u uVar = u.this;
            int[] b = uVar.b(uVar.a.getLayoutManager(), view);
            int i = b[0];
            int i2 = b[1];
            int g = g(Math.max(Math.abs(i), Math.abs(i2)));
            if (g > 0) {
                aVar.b(i, i2, g, this.j);
            }
        }

        @Override // s0.t.b.o
        public float f(DisplayMetrics displayMetrics) {
            return 100.0f / ((float) displayMetrics.densityDpi);
        }

        @Override // s0.t.b.o
        public int h(int i) {
            return Math.min(100, super.h(i));
        }
    }

    @Override // s0.t.b.x
    public int[] b(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.e()) {
            iArr[0] = g(view, i(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.f()) {
            iArr[1] = g(view, j(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // s0.t.b.x
    public o c(RecyclerView.o oVar) {
        if (!(oVar instanceof RecyclerView.z.b)) {
            return null;
        }
        return new a(this.a.getContext());
    }

    @Override // s0.t.b.x
    public View d(RecyclerView.o oVar) {
        throw null;
    }

    @Override // s0.t.b.x
    public int e(RecyclerView.o oVar, int i, int i2) {
        PointF a2;
        int I = oVar.I();
        if (I == 0) {
            return -1;
        }
        View view = null;
        t j = oVar.f() ? j(oVar) : oVar.e() ? i(oVar) : null;
        if (j == null) {
            return -1;
        }
        int y = oVar.y();
        boolean z = false;
        View view2 = null;
        int i3 = RecyclerView.UNDEFINED_DURATION;
        int i4 = Integer.MAX_VALUE;
        for (int i5 = 0; i5 < y; i5++) {
            View x = oVar.x(i5);
            if (x != null) {
                int g = g(x, j);
                if (g <= 0 && g > i3) {
                    view2 = x;
                    i3 = g;
                }
                if (g >= 0 && g < i4) {
                    view = x;
                    i4 = g;
                }
            }
        }
        int i6 = 1;
        boolean z2 = !oVar.e() ? i2 > 0 : i > 0;
        if (z2 && view != null) {
            return oVar.Q(view);
        }
        if (!(z2 || view2 == null)) {
            return oVar.Q(view2);
        }
        if (z2) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int Q = oVar.Q(view);
        int I2 = oVar.I();
        if ((oVar instanceof RecyclerView.z.b) && (a2 = ((RecyclerView.z.b) oVar).a(I2 - 1)) != null && (a2.x < 0.0f || a2.y < 0.0f)) {
            z = true;
        }
        if (z == z2) {
            i6 = -1;
        }
        int i7 = Q + i6;
        if (i7 < 0 || i7 >= I) {
            return -1;
        }
        return i7;
    }

    public final int g(View view, t tVar) {
        return ((tVar.c(view) / 2) + tVar.e(view)) - ((tVar.l() / 2) + tVar.k());
    }

    public final View h(RecyclerView.o oVar, t tVar) {
        int y = oVar.y();
        View view = null;
        if (y == 0) {
            return null;
        }
        int l = (tVar.l() / 2) + tVar.k();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < y; i2++) {
            View x = oVar.x(i2);
            int abs = Math.abs(((tVar.c(x) / 2) + tVar.e(x)) - l);
            if (abs < i) {
                view = x;
                i = abs;
            }
        }
        return view;
    }

    public final t i(RecyclerView.o oVar) {
        t tVar = this.e;
        if (tVar == null || tVar.a != oVar) {
            this.e = new r(oVar);
        }
        return this.e;
    }

    public final t j(RecyclerView.o oVar) {
        t tVar = this.d;
        if (tVar == null || tVar.a != oVar) {
            this.d = new s(oVar);
        }
        return this.d;
    }
}
