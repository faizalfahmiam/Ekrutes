package s0.f.b.h;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import s0.f.b.g;
import s0.f.b.h.l.n;

public class c {
    public HashSet<c> a = null;
    public int b;
    public boolean c;
    public final d d;
    public final a e;
    public c f;
    public int g = 0;
    public int h = -1;
    public g i;

    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, a aVar) {
        this.d = dVar;
        this.e = aVar;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        if (r6.d.y == false) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003c, code lost:
        if (r4 != r10) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0056, code lost:
        if (r4 != r10) goto L_0x0040;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x006f, code lost:
        if (r4 != r2) goto L_0x0040;
     */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0074 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(s0.f.b.h.c r7, int r8, int r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 172
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.f.b.h.c.a(s0.f.b.h.c, int, int, boolean):boolean");
    }

    public void b(int i2, ArrayList<n> arrayList, n nVar) {
        HashSet<c> hashSet = this.a;
        if (hashSet != null) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                s0.d.a.b(it.next().d, i2, arrayList, nVar);
            }
        }
    }

    public int c() {
        if (!this.c) {
            return 0;
        }
        return this.b;
    }

    public int d() {
        c cVar;
        if (this.d.c0 == 8) {
            return 0;
        }
        int i2 = this.h;
        if (i2 <= -1 || (cVar = this.f) == null || cVar.d.c0 != 8) {
            return this.g;
        }
        return i2;
    }

    public boolean e() {
        c cVar;
        HashSet<c> hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator<c> it = hashSet.iterator();
        while (it.hasNext()) {
            c next = it.next();
            switch (next.e.ordinal()) {
                case 0:
                case 5:
                case 6:
                case 7:
                case 8:
                    cVar = null;
                    break;
                case 1:
                    cVar = next.d.F;
                    break;
                case 2:
                    cVar = next.d.G;
                    break;
                case 3:
                    cVar = next.d.D;
                    break;
                case 4:
                    cVar = next.d.E;
                    break;
                default:
                    throw new AssertionError(next.e.name());
            }
            if (cVar.g()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        HashSet<c> hashSet = this.a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean g() {
        return this.f != null;
    }

    public void h() {
        HashSet<c> hashSet;
        c cVar = this.f;
        if (!(cVar == null || (hashSet = cVar.a) == null)) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = -1;
        this.c = false;
        this.b = 0;
    }

    public void i() {
        g gVar = this.i;
        if (gVar == null) {
            this.i = new g(g.a.UNRESTRICTED);
        } else {
            gVar.c();
        }
    }

    public void j(int i2) {
        this.b = i2;
        this.c = true;
    }

    public String toString() {
        return this.d.d0 + ":" + this.e.toString();
    }
}
