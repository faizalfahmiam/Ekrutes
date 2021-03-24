package n0.a.a.a.u0.m.n1;

import java.util.ArrayList;

public final class a extends ArrayList<i> implements h {
    public a(int i) {
        super(i);
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof i) {
            return super.contains((i) obj);
        }
        return false;
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof i) {
            return super.indexOf((i) obj);
        }
        return -1;
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof i) {
            return super.lastIndexOf((i) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.ArrayList
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof i) {
            return super.remove((i) obj);
        }
        return false;
    }
}
