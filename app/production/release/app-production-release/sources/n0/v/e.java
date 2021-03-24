package n0.v;

import java.util.RandomAccess;
import m0.k.a.a;
import n0.z.c.i;

public final class e extends b<Integer> implements RandomAccess {
    public final /* synthetic */ int[] f;

    public e(int[] iArr) {
        this.f = iArr;
    }

    @Override // n0.v.a
    public final boolean contains(Object obj) {
        if (!(obj instanceof Integer)) {
            return false;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f;
        if (iArr == null) {
            i.f("$this$contains");
            throw null;
        } else if (a.p1(iArr, intValue) >= 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override // n0.v.a
    public int f() {
        return this.f.length;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.List, n0.v.b
    public Integer get(int i) {
        return Integer.valueOf(this.f[i]);
    }

    @Override // n0.v.b
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        return a.p1(this.f, ((Number) obj).intValue());
    }

    @Override // n0.v.a
    public boolean isEmpty() {
        return this.f.length == 0;
    }

    @Override // n0.v.b
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Number) obj).intValue();
        int[] iArr = this.f;
        if (iArr != null) {
            for (int length = iArr.length - 1; length >= 0; length--) {
                if (intValue == iArr[length]) {
                    return length;
                }
            }
            return -1;
        }
        i.f("$this$lastIndexOf");
        throw null;
    }
}
