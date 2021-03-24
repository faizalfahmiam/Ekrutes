package d1;

import a1.e0;
import a1.h0;
import d1.j;
import d1.j0.w;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import p0.t;

public final class a extends j.a {
    public boolean a = true;

    /* renamed from: d1.a$a  reason: collision with other inner class name */
    public static final class C0022a implements j<h0, h0> {
        public static final C0022a a = new C0022a();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // d1.j
        public h0 a(h0 h0Var) {
            h0 h0Var2 = h0Var;
            try {
                return g0.a(h0Var2);
            } finally {
                h0Var2.close();
            }
        }
    }

    public static final class b implements j<e0, e0> {
        public static final b a = new b();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // d1.j
        public e0 a(e0 e0Var) {
            return e0Var;
        }
    }

    public static final class c implements j<h0, h0> {
        public static final c a = new c();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // d1.j
        public h0 a(h0 h0Var) {
            return h0Var;
        }
    }

    public static final class d implements j<Object, String> {
        public static final d a = new d();

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // d1.j
        public String a(Object obj) {
            return obj.toString();
        }
    }

    public static final class e implements j<h0, t> {
        public static final e a = new e();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // d1.j
        public t a(h0 h0Var) {
            h0Var.close();
            return t.a;
        }
    }

    public static final class f implements j<h0, Void> {
        public static final f a = new f();

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // d1.j
        public Void a(h0 h0Var) {
            h0Var.close();
            return null;
        }
    }

    @Override // d1.j.a
    @Nullable
    public j<?, e0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, c0 c0Var) {
        if (e0.class.isAssignableFrom(g0.f(type))) {
            return b.a;
        }
        return null;
    }

    @Override // d1.j.a
    @Nullable
    public j<h0, ?> b(Type type, Annotation[] annotationArr, c0 c0Var) {
        if (type == h0.class) {
            return g0.i(annotationArr, w.class) ? c.a : C0022a.a;
        }
        if (type == Void.class) {
            return f.a;
        }
        if (!this.a || type != t.class) {
            return null;
        }
        try {
            return e.a;
        } catch (NoClassDefFoundError unused) {
            this.a = false;
            return null;
        }
    }
}
