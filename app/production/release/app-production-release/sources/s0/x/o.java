package s0.x;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import s0.x.i;

public class o extends i {
    public ArrayList<i> C = new ArrayList<>();
    public boolean D = true;
    public int E;
    public boolean F = false;
    public int G = 0;

    public class a extends l {
        public final /* synthetic */ i a;

        public a(o oVar, i iVar) {
            this.a = iVar;
        }

        @Override // s0.x.i.d
        public void e(i iVar) {
            this.a.G();
            iVar.C(this);
        }
    }

    public static class b extends l {
        public o a;

        public b(o oVar) {
            this.a = oVar;
        }

        @Override // s0.x.i.d, s0.x.l
        public void a(i iVar) {
            o oVar = this.a;
            if (!oVar.F) {
                oVar.O();
                this.a.F = true;
            }
        }

        @Override // s0.x.i.d
        public void e(i iVar) {
            o oVar = this.a;
            int i = oVar.E - 1;
            oVar.E = i;
            if (i == 0) {
                oVar.F = false;
                oVar.s();
            }
            iVar.C(this);
        }
    }

    @Override // s0.x.i
    public void B(View view) {
        super.B(view);
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            this.C.get(i).B(view);
        }
    }

    @Override // s0.x.i
    public i C(i.d dVar) {
        super.C(dVar);
        return this;
    }

    @Override // s0.x.i
    public i E(View view) {
        for (int i = 0; i < this.C.size(); i++) {
            this.C.get(i).E(view);
        }
        this.k.remove(view);
        return this;
    }

    @Override // s0.x.i
    public void F(View view) {
        super.F(view);
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            this.C.get(i).F(view);
        }
    }

    @Override // s0.x.i
    public void G() {
        if (this.C.isEmpty()) {
            O();
            s();
            return;
        }
        b bVar = new b(this);
        Iterator<i> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().b(bVar);
        }
        this.E = this.C.size();
        if (!this.D) {
            for (int i = 1; i < this.C.size(); i++) {
                this.C.get(i - 1).b(new a(this, this.C.get(i)));
            }
            i iVar = this.C.get(0);
            if (iVar != null) {
                iVar.G();
                return;
            }
            return;
        }
        Iterator<i> it2 = this.C.iterator();
        while (it2.hasNext()) {
            it2.next().G();
        }
    }

    @Override // s0.x.i
    public i H(long j) {
        ArrayList<i> arrayList;
        this.h = j;
        if (j >= 0 && (arrayList = this.C) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.C.get(i).H(j);
            }
        }
        return this;
    }

    @Override // s0.x.i
    public void I(i.c cVar) {
        this.x = cVar;
        this.G |= 8;
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            this.C.get(i).I(cVar);
        }
    }

    @Override // s0.x.i
    public i J(TimeInterpolator timeInterpolator) {
        this.G |= 1;
        ArrayList<i> arrayList = this.C;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.C.get(i).J(timeInterpolator);
            }
        }
        this.i = timeInterpolator;
        return this;
    }

    @Override // s0.x.i
    public void K(e eVar) {
        this.y = eVar == null ? i.A : eVar;
        this.G |= 4;
        if (this.C != null) {
            for (int i = 0; i < this.C.size(); i++) {
                this.C.get(i).K(eVar);
            }
        }
    }

    @Override // s0.x.i
    public void L(n nVar) {
        this.G |= 2;
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            this.C.get(i).L(nVar);
        }
    }

    @Override // s0.x.i
    public i M(long j) {
        this.g = j;
        return this;
    }

    @Override // s0.x.i
    public String P(String str) {
        String P = super.P(str);
        for (int i = 0; i < this.C.size(); i++) {
            StringBuilder v = m0.b.a.a.a.v(P, "\n");
            v.append(this.C.get(i).P(str + "  "));
            P = v.toString();
        }
        return P;
    }

    public o Q(i iVar) {
        this.C.add(iVar);
        iVar.n = this;
        long j = this.h;
        if (j >= 0) {
            iVar.H(j);
        }
        if ((this.G & 1) != 0) {
            iVar.J(this.i);
        }
        if ((this.G & 2) != 0) {
            iVar.L(null);
        }
        if ((this.G & 4) != 0) {
            iVar.K(this.y);
        }
        if ((this.G & 8) != 0) {
            iVar.I(this.x);
        }
        return this;
    }

    public i R(int i) {
        if (i < 0 || i >= this.C.size()) {
            return null;
        }
        return this.C.get(i);
    }

    public o S(int i) {
        if (i == 0) {
            this.D = true;
        } else if (i == 1) {
            this.D = false;
        } else {
            throw new AndroidRuntimeException(m0.b.a.a.a.c("Invalid parameter for TransitionSet ordering: ", i));
        }
        return this;
    }

    @Override // s0.x.i
    public i b(i.d dVar) {
        super.b(dVar);
        return this;
    }

    @Override // s0.x.i
    public i c(View view) {
        for (int i = 0; i < this.C.size(); i++) {
            this.C.get(i).c(view);
        }
        this.k.add(view);
        return this;
    }

    @Override // s0.x.i
    public void cancel() {
        super.cancel();
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            this.C.get(i).cancel();
        }
    }

    @Override // s0.x.i
    public void e(q qVar) {
        if (z(qVar.b)) {
            Iterator<i> it = this.C.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (next.z(qVar.b)) {
                    next.e(qVar);
                    qVar.c.add(next);
                }
            }
        }
    }

    @Override // s0.x.i
    public void k(q qVar) {
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            this.C.get(i).k(qVar);
        }
    }

    @Override // s0.x.i
    public void m(q qVar) {
        if (z(qVar.b)) {
            Iterator<i> it = this.C.iterator();
            while (it.hasNext()) {
                i next = it.next();
                if (next.z(qVar.b)) {
                    next.m(qVar);
                    qVar.c.add(next);
                }
            }
        }
    }

    @Override // s0.x.i
    /* renamed from: p */
    public i clone() {
        o oVar = (o) super.clone();
        oVar.C = new ArrayList<>();
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            i p = this.C.get(i).clone();
            oVar.C.add(p);
            p.n = oVar;
        }
        return oVar;
    }

    @Override // s0.x.i
    public void r(ViewGroup viewGroup, r rVar, r rVar2, ArrayList<q> arrayList, ArrayList<q> arrayList2) {
        long j = this.g;
        int size = this.C.size();
        for (int i = 0; i < size; i++) {
            i iVar = this.C.get(i);
            if (j > 0 && (this.D || i == 0)) {
                long j2 = iVar.g;
                if (j2 > 0) {
                    iVar.M(j2 + j);
                } else {
                    iVar.M(j);
                }
            }
            iVar.r(viewGroup, rVar, rVar2, arrayList, arrayList2);
        }
    }
}
