package u0.f.b.h.l;

import java.util.ArrayList;
import java.util.Iterator;
import o0.b.a.a.a;
import u0.f.b.h.d;

public class c extends o {
    public ArrayList<o> k = new ArrayList<>();
    public int l;

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003d, code lost:
        if (r2 == 1) goto L_0x003f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0099  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c(u0.f.b.h.d r4, int r5) {
        /*
        // Method dump skipped, instructions count: 160
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.h.l.c.<init>(u0.f.b.h.d, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00dd  */
    @Override // u0.f.b.h.l.o, u0.f.b.h.l.d
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(u0.f.b.h.l.d r27) {
        /*
        // Method dump skipped, instructions count: 999
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.h.l.c.a(u0.f.b.h.l.d):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0076, code lost:
        if (r1 != null) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00c4, code lost:
        if (r1 != null) goto L_0x0078;
     */
    @Override // u0.f.b.h.l.o
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
        // Method dump skipped, instructions count: 208
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.f.b.h.l.c.d():void");
    }

    @Override // u0.f.b.h.l.o
    public void e() {
        for (int i = 0; i < this.k.size(); i++) {
            this.k.get(i).e();
        }
    }

    @Override // u0.f.b.h.l.o
    public void f() {
        this.c = null;
        Iterator<o> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // u0.f.b.h.l.o
    public long j() {
        int size = this.k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            o oVar = this.k.get(i);
            j = ((long) oVar.i.f) + oVar.j() + j + ((long) oVar.h.f);
        }
        return j;
    }

    @Override // u0.f.b.h.l.o
    public boolean k() {
        int size = this.k.size();
        for (int i = 0; i < size; i++) {
            if (!this.k.get(i).k()) {
                return false;
            }
        }
        return true;
    }

    public final d m() {
        for (int i = 0; i < this.k.size(); i++) {
            d dVar = this.k.get(i).b;
            if (dVar.c0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final d n() {
        for (int size = this.k.size() - 1; size >= 0; size--) {
            d dVar = this.k.get(size).b;
            if (dVar.c0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder s = a.s("ChainRun ");
        s.append(this.f == 0 ? "horizontal : " : "vertical : ");
        String sb = s.toString();
        Iterator<o> it = this.k.iterator();
        while (it.hasNext()) {
            String h = a.h(sb, "<");
            sb = a.h(h + it.next(), "> ");
        }
        return sb;
    }
}
