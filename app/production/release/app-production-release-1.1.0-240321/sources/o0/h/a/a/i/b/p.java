package o0.h.a.a.i.b;

import android.util.SparseArray;

/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
public final class p extends Enum<p> {
    public static final p f;
    public static final p g;
    public static final p h;
    public static final p i;
    public static final p j;
    public static final p k;
    public static final SparseArray<p> l;

    static {
        p pVar = new p("DEFAULT", 0);
        f = pVar;
        p pVar2 = new p("UNMETERED_ONLY", 1);
        g = pVar2;
        p pVar3 = new p("UNMETERED_OR_DAILY", 2);
        h = pVar3;
        p pVar4 = new p("FAST_IF_RADIO_AWAKE", 3);
        i = pVar4;
        p pVar5 = new p("NEVER", 4);
        j = pVar5;
        p pVar6 = new p("UNRECOGNIZED", 5);
        k = pVar6;
        SparseArray<p> sparseArray = new SparseArray<>();
        l = sparseArray;
        sparseArray.put(0, pVar);
        sparseArray.put(1, pVar2);
        sparseArray.put(2, pVar3);
        sparseArray.put(3, pVar4);
        sparseArray.put(4, pVar5);
        sparseArray.put(-1, pVar6);
    }

    public p(String str, int i2) {
    }
}
