package d1;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

public final class n {
    public final Method a;
    public final List<?> b;

    public n(Method method, List<?> list) {
        this.a = method;
        this.b = Collections.unmodifiableList(list);
    }

    public String toString() {
        return String.format("%s.%s() %s", this.a.getDeclaringClass().getName(), this.a.getName(), this.b);
    }
}
