package b1;

import b1.j;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import y0.h0;

@IgnoreJRERequirement
public final class t extends j.a {
    public static final j.a a = new t();

    @IgnoreJRERequirement
    public static final class a<T> implements j<h0, Optional<T>> {
        public final j<h0, T> a;

        public a(j<h0, T> jVar) {
            this.a = jVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // b1.j
        public Object a(h0 h0Var) {
            return Optional.ofNullable(this.a.a(h0Var));
        }
    }

    @Override // b1.j.a
    @Nullable
    public j<h0, ?> b(Type type, Annotation[] annotationArr, c0 c0Var) {
        if (g0.f(type) != Optional.class) {
            return null;
        }
        return new a(c0Var.d(g0.e(0, (ParameterizedType) type), annotationArr));
    }
}
