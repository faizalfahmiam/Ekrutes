package u0.f.b.h.l;

import u0.f.b.h.l.f;

public class g extends f {
    public int m;

    public g(o oVar) {
        super(oVar);
        this.e = oVar instanceof k ? f.a.HORIZONTAL_DIMENSION : f.a.VERTICAL_DIMENSION;
    }

    @Override // u0.f.b.h.l.f
    public void c(int i) {
        if (!this.j) {
            this.j = true;
            this.g = i;
            for (d dVar : this.k) {
                dVar.a(dVar);
            }
        }
    }
}
