package m0.h.c.a0;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;
import m0.b.a.a.a;
import m0.h.c.o;

public class j implements t<T> {
    public final /* synthetic */ Type a;

    public j(g gVar, Type type) {
        this.a = type;
    }

    @Override // m0.h.c.a0.t
    public T a() {
        Type type = this.a;
        if (type instanceof ParameterizedType) {
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            StringBuilder s = a.s("Invalid EnumSet type: ");
            s.append(this.a.toString());
            throw new o(s.toString());
        }
        StringBuilder s2 = a.s("Invalid EnumSet type: ");
        s2.append(this.a.toString());
        throw new o(s2.toString());
    }
}
