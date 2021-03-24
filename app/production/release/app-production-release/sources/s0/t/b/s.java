package s0.t.b;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

public final class s extends t {
    public s(RecyclerView.o oVar) {
        super(oVar, null);
    }

    @Override // s0.t.b.t
    public int b(View view) {
        return this.a.B(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
    }

    @Override // s0.t.b.t
    public int c(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.a.D(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // s0.t.b.t
    public int d(View view) {
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return this.a.E(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // s0.t.b.t
    public int e(View view) {
        return this.a.G(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
    }

    @Override // s0.t.b.t
    public int f() {
        return this.a.q;
    }

    @Override // s0.t.b.t
    public int g() {
        RecyclerView.o oVar = this.a;
        return oVar.q - oVar.M();
    }

    @Override // s0.t.b.t
    public int h() {
        return this.a.M();
    }

    @Override // s0.t.b.t
    public int i() {
        return this.a.o;
    }

    @Override // s0.t.b.t
    public int j() {
        return this.a.n;
    }

    @Override // s0.t.b.t
    public int k() {
        return this.a.P();
    }

    @Override // s0.t.b.t
    public int l() {
        RecyclerView.o oVar = this.a;
        return (oVar.q - oVar.P()) - this.a.M();
    }

    @Override // s0.t.b.t
    public int n(View view) {
        this.a.U(view, true, this.c);
        return this.c.bottom;
    }

    @Override // s0.t.b.t
    public int o(View view) {
        this.a.U(view, true, this.c);
        return this.c.top;
    }

    @Override // s0.t.b.t
    public void p(int i) {
        this.a.b0(i);
    }
}
