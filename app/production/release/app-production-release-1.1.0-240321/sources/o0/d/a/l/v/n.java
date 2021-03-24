package o0.d.a.l.v;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import o0.d.a.l.m;
import o0.d.a.l.o;
import o0.d.a.l.t.d;

public interface n<Model, Data> {

    public static class a<Data> {
        public final m a;
        public final List<m> b;
        public final d<Data> c;

        public a(m mVar, d<Data> dVar) {
            List<m> emptyList = Collections.emptyList();
            Objects.requireNonNull(mVar, "Argument must not be null");
            this.a = mVar;
            Objects.requireNonNull(emptyList, "Argument must not be null");
            this.b = emptyList;
            Objects.requireNonNull(dVar, "Argument must not be null");
            this.c = dVar;
        }
    }

    a<Data> a(Model model, int i, int i2, o oVar);

    boolean b(Model model);
}
