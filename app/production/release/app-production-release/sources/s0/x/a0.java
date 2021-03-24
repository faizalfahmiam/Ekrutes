package s0.x;

import android.view.View;
import android.view.ViewGroup;

public class a0 extends l {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;
    public final /* synthetic */ b0 d;

    public a0(b0 b0Var, ViewGroup viewGroup, View view, View view2) {
        this.d = b0Var;
        this.a = viewGroup;
        this.b = view;
        this.c = view2;
    }

    @Override // s0.x.i.d, s0.x.l
    public void c(i iVar) {
        this.a.getOverlay().remove(this.b);
    }

    @Override // s0.x.i.d, s0.x.l
    public void d(i iVar) {
        if (this.b.getParent() == null) {
            this.a.getOverlay().add(this.b);
        } else {
            this.d.cancel();
        }
    }

    @Override // s0.x.i.d
    public void e(i iVar) {
        this.c.setTag(2131362367, null);
        this.a.getOverlay().remove(this.b);
        iVar.C(this);
    }
}
