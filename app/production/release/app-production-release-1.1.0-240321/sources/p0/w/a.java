package p0.w;

import java.util.Comparator;
import p0.z.c.i;

public final class a implements Comparator<Comparable<? super Object>> {
    public static final a f = new a();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // java.util.Comparator
    public int compare(Comparable<? super Object> comparable, Comparable<? super Object> comparable2) {
        Comparable<? super Object> comparable3 = comparable;
        Comparable<? super Object> comparable4 = comparable2;
        if (comparable3 == null) {
            i.f("a");
            throw null;
        } else if (comparable4 != null) {
            return comparable3.compareTo(comparable4);
        } else {
            i.f("b");
            throw null;
        }
    }

    /* Return type fixed from 'java.util.Comparator<java.lang.Comparable<java.lang.Object>>' to match base method */
    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return b.f;
    }
}
