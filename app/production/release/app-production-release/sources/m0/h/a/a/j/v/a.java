package m0.h.a.a.j.v;

import android.util.SparseArray;
import java.util.EnumMap;
import m0.h.a.a.d;

public final class a {
    public static SparseArray<d> a = new SparseArray<>();
    public static EnumMap<d, Integer> b;

    static {
        EnumMap<d, Integer> enumMap = new EnumMap<>(d.class);
        b = enumMap;
        enumMap.put(d.DEFAULT, (Integer) 0);
        b.put(d.VERY_LOW, (Integer) 1);
        b.put(d.HIGHEST, (Integer) 2);
        for (d dVar : b.keySet()) {
            a.append(b.get(dVar).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i) {
        d dVar = a.get(i);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(m0.b.a.a.a.c("Unknown Priority for value ", i));
    }
}
