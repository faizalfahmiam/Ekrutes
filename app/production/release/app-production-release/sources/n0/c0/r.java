package n0.c0;

import n0.z.b.l;
import n0.z.c.j;

public final class r extends j implements l<T, Boolean> {
    public static final r g = new r();

    public r() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // n0.z.b.l
    public Boolean i(Object obj) {
        return Boolean.valueOf(obj == null);
    }
}
