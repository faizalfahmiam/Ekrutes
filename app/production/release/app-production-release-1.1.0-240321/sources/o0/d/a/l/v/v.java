package o0.d.a.l.v;

import o0.d.a.e;
import o0.d.a.l.o;
import o0.d.a.l.t.d;
import o0.d.a.l.v.n;

public class v<Model> implements n<Model, Model> {
    public static final v<?> a = new v<>();

    public static class a<Model> implements o<Model, Model> {
        public static final a<?> a = new a<>();

        @Override // o0.d.a.l.v.o
        public n<Model, Model> b(r rVar) {
            return v.a;
        }
    }

    public static class b<Model> implements d<Model> {
        public final Model f;

        public b(Model model) {
            this.f = model;
        }

        @Override // o0.d.a.l.t.d
        public Class<Model> a() {
            return (Class<Model>) this.f.getClass();
        }

        @Override // o0.d.a.l.t.d
        public void b() {
        }

        @Override // o0.d.a.l.t.d
        public void cancel() {
        }

        @Override // o0.d.a.l.t.d
        public o0.d.a.l.a e() {
            return o0.d.a.l.a.LOCAL;
        }

        @Override // o0.d.a.l.t.d
        public void f(e eVar, d.a<? super Model> aVar) {
            aVar.d(this.f);
        }
    }

    @Override // o0.d.a.l.v.n
    public n.a<Model> a(Model model, int i, int i2, o oVar) {
        return new n.a<>(new o0.d.a.q.d(model), new b(model));
    }

    @Override // o0.d.a.l.v.n
    public boolean b(Model model) {
        return true;
    }
}
