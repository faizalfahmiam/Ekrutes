package u0.t.b;

import androidx.recyclerview.widget.RecyclerView;
import u0.t.b.k;

public abstract class w extends RecyclerView.l {
    public boolean g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean a(RecyclerView.d0 d0Var, RecyclerView.d0 d0Var2, RecyclerView.l.c cVar, RecyclerView.l.c cVar2) {
        int i;
        int i2;
        int i3 = cVar.a;
        int i4 = cVar.b;
        if (d0Var2.u()) {
            int i5 = cVar.a;
            i = cVar.b;
            i2 = i5;
        } else {
            i2 = cVar2.a;
            i = cVar2.b;
        }
        k kVar = (k) this;
        if (d0Var == d0Var2) {
            return kVar.i(d0Var, i3, i4, i2, i);
        }
        float translationX = d0Var.a.getTranslationX();
        float translationY = d0Var.a.getTranslationY();
        float alpha = d0Var.a.getAlpha();
        kVar.n(d0Var);
        d0Var.a.setTranslationX(translationX);
        d0Var.a.setTranslationY(translationY);
        d0Var.a.setAlpha(alpha);
        kVar.n(d0Var2);
        d0Var2.a.setTranslationX((float) (-((int) (((float) (i2 - i3)) - translationX))));
        d0Var2.a.setTranslationY((float) (-((int) (((float) (i - i4)) - translationY))));
        d0Var2.a.setAlpha(0.0f);
        kVar.k.add(new k.a(d0Var, d0Var2, i3, i4, i2, i));
        return true;
    }

    public abstract boolean i(RecyclerView.d0 d0Var, int i, int i2, int i3, int i4);
}
