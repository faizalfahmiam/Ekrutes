package u0.t.b;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

public class p extends x {
    public t d;
    public t e;

    @Override // u0.t.b.x
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (oVar.e()) {
            iArr[0] = h(view, k(oVar));
        } else {
            iArr[0] = 0;
        }
        if (oVar.f()) {
            iArr[1] = h(view, l(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // u0.t.b.x
    public View e(RecyclerView.o oVar) {
        t tVar;
        if (oVar.f()) {
            tVar = l(oVar);
        } else if (!oVar.e()) {
            return null;
        } else {
            tVar = k(oVar);
        }
        return j(oVar, tVar);
    }

    @Override // u0.t.b.x
    public int f(RecyclerView.o oVar, int i, int i2) {
        int I;
        View e2;
        int Q;
        int i3;
        PointF a;
        int i4;
        int i5;
        if (!(oVar instanceof RecyclerView.z.b) || (I = oVar.I()) == 0 || (e2 = e(oVar)) == null || (Q = oVar.Q(e2)) == -1 || (a = ((RecyclerView.z.b) oVar).a(I - 1)) == null) {
            return -1;
        }
        int i6 = 0;
        if (oVar.e()) {
            i4 = i(oVar, k(oVar), i, 0);
            if (a.x < 0.0f) {
                i4 = -i4;
            }
        } else {
            i4 = 0;
        }
        if (oVar.f()) {
            i5 = i(oVar, l(oVar), 0, i2);
            if (a.y < 0.0f) {
                i5 = -i5;
            }
        } else {
            i5 = 0;
        }
        if (oVar.f()) {
            i4 = i5;
        }
        if (i4 == 0) {
            return -1;
        }
        int i7 = Q + i4;
        if (i7 >= 0) {
            i6 = i7;
        }
        return i6 >= I ? i3 : i6;
    }

    public final int h(View view, t tVar) {
        return ((tVar.c(view) / 2) + tVar.e(view)) - ((tVar.l() / 2) + tVar.k());
    }

    public final int i(RecyclerView.o oVar, t tVar, int i, int i2) {
        int max;
        this.b.fling(0, 0, i, i2, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE, RecyclerView.UNDEFINED_DURATION, Integer.MAX_VALUE);
        int[] iArr = {this.b.getFinalX(), this.b.getFinalY()};
        int y = oVar.y();
        float f = 1.0f;
        if (y != 0) {
            View view = null;
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            int i4 = RecyclerView.UNDEFINED_DURATION;
            for (int i5 = 0; i5 < y; i5++) {
                View x = oVar.x(i5);
                int Q = oVar.Q(x);
                if (Q != -1) {
                    if (Q < i3) {
                        view = x;
                        i3 = Q;
                    }
                    if (Q > i4) {
                        view2 = x;
                        i4 = Q;
                    }
                }
            }
            if (!(view == null || view2 == null || (max = Math.max(tVar.b(view), tVar.b(view2)) - Math.min(tVar.e(view), tVar.e(view2))) == 0)) {
                f = (((float) max) * 1.0f) / ((float) ((i4 - i3) + 1));
            }
        }
        if (f <= 0.0f) {
            return 0;
        }
        return Math.round(((float) (Math.abs(iArr[0]) > Math.abs(iArr[1]) ? iArr[0] : iArr[1])) / f);
    }

    public final View j(RecyclerView.o oVar, t tVar) {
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

    public final t k(RecyclerView.o oVar) {
        t tVar = this.e;
        if (tVar == null || tVar.a != oVar) {
            this.e = new r(oVar);
        }
        return this.e;
    }

    public final t l(RecyclerView.o oVar) {
        t tVar = this.d;
        if (tVar == null || tVar.a != oVar) {
            this.d = new s(oVar);
        }
        return this.d;
    }
}
