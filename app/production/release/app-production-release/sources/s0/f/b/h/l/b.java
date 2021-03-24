package s0.f.b.h.l;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import s0.f.b.h.d;
import s0.f.b.h.e;

public class b {
    public final ArrayList<d> a = new ArrayList<>();
    public a b = new a();
    public e c;

    public static class a {
        public d.a a;
        public d.a b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* renamed from: s0.f.b.h.l.b$b  reason: collision with other inner class name */
    public interface AbstractC0210b {
    }

    public b(e eVar) {
        this.c = eVar;
    }

    public final boolean a(AbstractC0210b bVar, d dVar, int i) {
        d.a aVar = d.a.FIXED;
        this.b.a = dVar.m();
        this.b.b = dVar.q();
        this.b.c = dVar.r();
        this.b.d = dVar.l();
        a aVar2 = this.b;
        aVar2.i = false;
        aVar2.j = i;
        d.a aVar3 = aVar2.a;
        d.a aVar4 = d.a.MATCH_CONSTRAINT;
        boolean z = aVar3 == aVar4;
        boolean z2 = aVar2.b == aVar4;
        boolean z3 = z && dVar.S > 0.0f;
        boolean z4 = z2 && dVar.S > 0.0f;
        if (z3 && dVar.n[0] == 4) {
            aVar2.a = aVar;
        }
        if (z4 && dVar.n[1] == 4) {
            aVar2.b = aVar;
        }
        ((ConstraintLayout.b) bVar).b(dVar, aVar2);
        dVar.M(this.b.e);
        dVar.H(this.b.f);
        a aVar5 = this.b;
        dVar.y = aVar5.h;
        dVar.E(aVar5.g);
        a aVar6 = this.b;
        aVar6.j = 0;
        return aVar6.i;
    }

    public final void b(e eVar, int i, int i2) {
        int i3 = eVar.X;
        int i4 = eVar.Y;
        eVar.K(0);
        eVar.J(0);
        eVar.Q = i;
        int i5 = eVar.X;
        if (i < i5) {
            eVar.Q = i5;
        }
        eVar.R = i2;
        int i6 = eVar.Y;
        if (i2 < i6) {
            eVar.R = i6;
        }
        eVar.K(i3);
        eVar.J(i4);
        this.c.P();
    }

    public void c(e eVar) {
        this.a.clear();
        int size = eVar.l0.size();
        for (int i = 0; i < size; i++) {
            d dVar = eVar.l0.get(i);
            d.a m = dVar.m();
            d.a aVar = d.a.MATCH_CONSTRAINT;
            if (m == aVar || dVar.q() == aVar) {
                this.a.add(dVar);
            }
        }
        eVar.W();
    }
}
