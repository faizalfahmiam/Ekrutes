package s0.f.b.h;

import java.util.ArrayList;
import s0.d.a;
import s0.f.b.h.l.n;

public class h extends d implements g {
    public d[] l0 = new d[4];

    /* renamed from: m0  reason: collision with root package name */
    public int f76m0 = 0;

    public void P(ArrayList<n> arrayList, int i, n nVar) {
        for (int i2 = 0; i2 < this.f76m0; i2++) {
            nVar.a(this.l0[i2]);
        }
        for (int i3 = 0; i3 < this.f76m0; i3++) {
            a.b(this.l0[i3], i, arrayList, nVar);
        }
    }

    @Override // s0.f.b.h.g
    public void a(e eVar) {
    }
}
