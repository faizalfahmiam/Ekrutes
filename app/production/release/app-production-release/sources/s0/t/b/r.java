package s0.t.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

public final class r extends t {
    public r(RecyclerView.o oVar) {
        super(oVar, null);
    }

    @Override // s0.t.b.t
    public int b(View view) {
        return this.a.F(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
    }

    @Override // s0.t.b.t
    public int c(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.a.E(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // s0.t.b.t
    public int d(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.a.D(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // s0.t.b.t
    public int e(View view) {
        return this.a.C(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
    }

    @Override // s0.t.b.t
    public int f() {
        return this.a.p;
    }

    @Override // s0.t.b.t
    public int g() {
        RecyclerView.o oVar = this.a;
        return oVar.p - oVar.O();
    }

    @Override // s0.t.b.t
    public int h() {
        return this.a.O();
    }

    @Override // s0.t.b.t
    public int i() {
        return this.a.n;
    }

    @Override // s0.t.b.t
    public int j() {
        return this.a.o;
    }

    @Override // s0.t.b.t
    public int k() {
        return this.a.N();
    }

    @Override // s0.t.b.t
    public int l() {
        RecyclerView.o oVar = this.a;
        return (oVar.p - oVar.N()) - this.a.O();
    }

    @Override // s0.t.b.t
    public int n(View view) {
        this.a.U(view, true, this.c);
        return this.c.right;
    }

    @Override // s0.t.b.t
    public int o(View view) {
        this.a.U(view, true, this.c);
        return this.c.left;
    }

    @Override // s0.t.b.t
    public void p(int i) {
        this.a.a0(i);
    }
}
