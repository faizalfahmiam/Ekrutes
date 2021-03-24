package s0.b.g.i;

import android.content.Context;
import android.view.LayoutInflater;
import s0.b.g.i.m;

public abstract class b implements m {
    public Context f;
    public Context g;
    public g h;
    public LayoutInflater i;
    public m.a j;
    public int k;
    public int l;
    public n m;

    public b(Context context, int i2, int i3) {
        this.f = context;
        this.i = LayoutInflater.from(context);
        this.k = i2;
        this.l = i3;
    }

    @Override // s0.b.g.i.m
    public boolean i(g gVar, i iVar) {
        return false;
    }

    @Override // s0.b.g.i.m
    public boolean j(g gVar, i iVar) {
        return false;
    }

    @Override // s0.b.g.i.m
    public void k(m.a aVar) {
        this.j = aVar;
    }
}
