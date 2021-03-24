package o0.h.a.b.b.m;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class l {
    public final List<String> a = new ArrayList();
    public final Object b;

    public l(Object obj, b0 b0Var) {
        Objects.requireNonNull(obj, "null reference");
        this.b = obj;
    }

    public final l a(String str, Object obj) {
        List<String> list = this.a;
        String valueOf = String.valueOf(obj);
        StringBuilder sb = new StringBuilder(valueOf.length() + str.length() + 1);
        sb.append(str);
        sb.append("=");
        sb.append(valueOf);
        list.add(sb.toString());
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.b.getClass().getSimpleName());
        sb.append('{');
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            sb.append(this.a.get(i));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
