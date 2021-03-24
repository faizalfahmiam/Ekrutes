package d1;

import a1.e0;
import a1.h0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

public interface j<F, T> {

    public static abstract class a {
        @Nullable
        public j<?, e0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, c0 c0Var) {
            return null;
        }

        @Nullable
        public j<h0, ?> b(Type type, Annotation[] annotationArr, c0 c0Var) {
            return null;
        }
    }

    @Nullable
    T a(F f);
}
