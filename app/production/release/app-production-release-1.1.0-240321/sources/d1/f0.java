package d1;

import java.lang.annotation.Annotation;
import o0.b.a.a.a;

public final class f0 implements e0 {
    public static final e0 a = new f0();

    @Override // java.lang.annotation.Annotation
    public Class<? extends Annotation> annotationType() {
        return e0.class;
    }

    public boolean equals(Object obj) {
        return obj instanceof e0;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        StringBuilder s = a.s("@");
        s.append(e0.class.getName());
        s.append("()");
        return s.toString();
    }
}
