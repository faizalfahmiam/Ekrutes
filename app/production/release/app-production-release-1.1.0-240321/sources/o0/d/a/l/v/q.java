package o0.d.a.l.v;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import o0.d.a.e;
import o0.d.a.l.m;
import o0.d.a.l.o;
import o0.d.a.l.t.d;
import o0.d.a.l.u.r;
import o0.d.a.l.v.n;
import u0.h.i.c;

public class q<Model, Data> implements n<Model, Data> {
    public final List<n<Model, Data>> a;
    public final c<List<Throwable>> b;

    public static class a<Data> implements d<Data>, d.a<Data> {
        public final List<d<Data>> f;
        public final c<List<Throwable>> g;
        public int h;
        public e i;
        public d.a<? super Data> j;
        public List<Throwable> k;
        public boolean l;

        public a(List<d<Data>> list, c<List<Throwable>> cVar) {
            this.g = cVar;
            if (!list.isEmpty()) {
                this.f = list;
                this.h = 0;
                return;
            }
            throw new IllegalArgumentException("Must not be empty.");
        }

        @Override // o0.d.a.l.t.d
        public Class<Data> a() {
            return this.f.get(0).a();
        }

        @Override // o0.d.a.l.t.d
        public void b() {
            List<Throwable> list = this.k;
            if (list != null) {
                this.g.a(list);
            }
            this.k = null;
            for (d<Data> dVar : this.f) {
                dVar.b();
            }
        }

        @Override // o0.d.a.l.t.d.a
        public void c(Exception exc) {
            List<Throwable> list = this.k;
            Objects.requireNonNull(list, "Argument must not be null");
            list.add(exc);
            g();
        }

        @Override // o0.d.a.l.t.d
        public void cancel() {
            this.l = true;
            for (d<Data> dVar : this.f) {
                dVar.cancel();
            }
        }

        @Override // o0.d.a.l.t.d.a
        public void d(Data data) {
            if (data != null) {
                this.j.d(data);
            } else {
                g();
            }
        }

        @Override // o0.d.a.l.t.d
        public o0.d.a.l.a e() {
            return this.f.get(0).e();
        }

        @Override // o0.d.a.l.t.d
        public void f(e eVar, d.a<? super Data> aVar) {
            this.i = eVar;
            this.j = aVar;
            this.k = this.g.b();
            this.f.get(this.h).f(eVar, this);
            if (this.l) {
                cancel();
            }
        }

        public final void g() {
            if (!this.l) {
                if (this.h < this.f.size() - 1) {
                    this.h++;
                    f(this.i, this.j);
                    return;
                }
                Objects.requireNonNull(this.k, "Argument must not be null");
                this.j.c(new r("Fetch failed", new ArrayList(this.k)));
            }
        }
    }

    public q(List<n<Model, Data>> list, c<List<Throwable>> cVar) {
        this.a = list;
        this.b = cVar;
    }

    @Override // o0.d.a.l.v.n
    public n.a<Data> a(Model model, int i, int i2, o oVar) {
        n.a<Data> a2;
        int size = this.a.size();
        ArrayList arrayList = new ArrayList(size);
        m mVar = null;
        for (int i3 = 0; i3 < size; i3++) {
            n<Model, Data> nVar = this.a.get(i3);
            if (nVar.b(model) && (a2 = nVar.a(model, i, i2, oVar)) != null) {
                mVar = a2.a;
                arrayList.add(a2.c);
            }
        }
        if (arrayList.isEmpty() || mVar == null) {
            return null;
        }
        return new n.a<>(mVar, new a(arrayList, this.b));
    }

    @Override // o0.d.a.l.v.n
    public boolean b(Model model) {
        for (n<Model, Data> nVar : this.a) {
            if (nVar.b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder s = o0.b.a.a.a.s("MultiModelLoader{modelLoaders=");
        s.append(Arrays.toString(this.a.toArray()));
        s.append('}');
        return s.toString();
    }
}
