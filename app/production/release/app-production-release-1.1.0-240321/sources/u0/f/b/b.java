package u0.f.b;

import java.util.ArrayList;
import u0.f.b.d;
import u0.f.b.g;

public class b implements d.a {
    public g a = null;
    public float b = 0.0f;
    public ArrayList<g> c = new ArrayList<>();
    public a d;
    public boolean e = false;

    public interface a {
        float a(int i);

        void b(g gVar, float f, boolean z);

        float c(g gVar);

        void clear();

        boolean d(g gVar);

        int e();

        float f(b bVar, boolean z);

        void g(g gVar, float f);

        float h(g gVar, boolean z);

        g i(int i);

        void j(float f);

        void k();
    }

    public b() {
    }

    public b(c cVar) {
        this.d = new a(this, cVar);
    }

    @Override // u0.f.b.d.a
    public void a(g gVar) {
        float f;
        int i = gVar.d;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
            this.d.g(gVar, f);
        }
        f = 1.0f;
        this.d.g(gVar, f);
    }

    @Override // u0.f.b.d.a
    public g b(d dVar, boolean[] zArr) {
        return i(zArr, null);
    }

    public b c(d dVar, int i) {
        this.d.g(dVar.k(i, "ep"), 1.0f);
        this.d.g(dVar.k(i, "em"), -1.0f);
        return this;
    }

    @Override // u0.f.b.d.a
    public void clear() {
        this.d.clear();
        this.a = null;
        this.b = 0.0f;
    }

    public b d(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.d.g(gVar, -1.0f);
        this.d.g(gVar2, 1.0f);
        this.d.g(gVar3, f);
        this.d.g(gVar4, -f);
        return this;
    }

    public b e(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = (float) i;
        }
        if (!z) {
            this.d.g(gVar, -1.0f);
            this.d.g(gVar2, 1.0f);
            this.d.g(gVar3, 1.0f);
        } else {
            this.d.g(gVar, 1.0f);
            this.d.g(gVar2, -1.0f);
            this.d.g(gVar3, -1.0f);
        }
        return this;
    }

    public b f(g gVar, g gVar2, g gVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = (float) i;
        }
        if (!z) {
            this.d.g(gVar, -1.0f);
            this.d.g(gVar2, 1.0f);
            this.d.g(gVar3, -1.0f);
        } else {
            this.d.g(gVar, 1.0f);
            this.d.g(gVar2, -1.0f);
            this.d.g(gVar3, 1.0f);
        }
        return this;
    }

    public b g(g gVar, g gVar2, g gVar3, g gVar4, float f) {
        this.d.g(gVar3, 0.5f);
        this.d.g(gVar4, 0.5f);
        this.d.g(gVar, -0.5f);
        this.d.g(gVar2, -0.5f);
        this.b = -f;
        return this;
    }

    public final boolean h(g gVar) {
        return gVar.l <= 1;
    }

    public final g i(boolean[] zArr, g gVar) {
        g.a aVar;
        int e2 = this.d.e();
        g gVar2 = null;
        float f = 0.0f;
        for (int i = 0; i < e2; i++) {
            float a2 = this.d.a(i);
            if (a2 < 0.0f) {
                g i2 = this.d.i(i);
                if ((zArr == null || !zArr[i2.b]) && i2 != gVar && (((aVar = i2.i) == g.a.SLACK || aVar == g.a.ERROR) && a2 < f)) {
                    f = a2;
                    gVar2 = i2;
                }
            }
        }
        return gVar2;
    }

    @Override // u0.f.b.d.a
    public boolean isEmpty() {
        return this.a == null && this.b == 0.0f && this.d.e() == 0;
    }

    public void j(g gVar) {
        g gVar2 = this.a;
        if (gVar2 != null) {
            this.d.g(gVar2, -1.0f);
            this.a.c = -1;
            this.a = null;
        }
        float h = this.d.h(gVar, true) * -1.0f;
        this.a = gVar;
        if (h != 1.0f) {
            this.b /= h;
            this.d.j(h);
        }
    }

    public void k(d dVar, g gVar, boolean z) {
        if (gVar.f) {
            float c2 = this.d.c(gVar);
            this.b = (gVar.e * c2) + this.b;
            this.d.h(gVar, z);
            if (z) {
                gVar.b(this);
            }
            if (this.d.e() == 0) {
                this.e = true;
                dVar.a = true;
            }
        }
    }

    public void l(d dVar, b bVar, boolean z) {
        float f = this.d.f(bVar, z);
        this.b = (bVar.b * f) + this.b;
        if (z) {
            bVar.a.b(this);
        }
        if (this.a != null && this.d.e() == 0) {
            this.e = true;
            dVar.a = true;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String toString() {
        /*
        // Method dump skipped, instructions count: 168
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.b.toString():java.lang.String");
    }
}
