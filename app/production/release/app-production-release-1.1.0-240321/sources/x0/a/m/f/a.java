package x0.a.m.f;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class a<T> implements Object<T> {
    public static final int n = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object o = new Object();
    public final AtomicLong f;
    public int g;
    public long h;
    public final int i;
    public AtomicReferenceArray<Object> j;
    public final int k;
    public AtomicReferenceArray<Object> l;
    public final AtomicLong m = new AtomicLong();

    public a(int i2) {
        AtomicLong atomicLong = new AtomicLong();
        this.f = atomicLong;
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i2) - 1));
        int i3 = numberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(numberOfLeadingZeros + 1);
        this.j = atomicReferenceArray;
        this.i = i3;
        this.g = Math.min(numberOfLeadingZeros / 4, n);
        this.l = atomicReferenceArray;
        this.k = i3;
        this.h = (long) (i3 - 1);
        atomicLong.lazySet(0);
    }

    public void clear() {
        while (true) {
            if (l() == null && isEmpty()) {
                return;
            }
        }
    }

    public boolean isEmpty() {
        return this.f.get() == this.m.get();
    }

    public boolean j(T t) {
        Objects.requireNonNull(t, "Null is not a valid element");
        AtomicReferenceArray<Object> atomicReferenceArray = this.j;
        long j2 = this.f.get();
        int i2 = this.i;
        int i3 = ((int) j2) & i2;
        if (j2 < this.h) {
            atomicReferenceArray.lazySet(i3, t);
            this.f.lazySet(j2 + 1);
            return true;
        }
        long j3 = ((long) this.g) + j2;
        if (atomicReferenceArray.get(((int) j3) & i2) == null) {
            this.h = j3 - 1;
            atomicReferenceArray.lazySet(i3, t);
            this.f.lazySet(j2 + 1);
            return true;
        }
        long j4 = j2 + 1;
        if (atomicReferenceArray.get(((int) j4) & i2) == null) {
            atomicReferenceArray.lazySet(i3, t);
            this.f.lazySet(j4);
            return true;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
        this.j = atomicReferenceArray2;
        this.h = (((long) i2) + j2) - 1;
        atomicReferenceArray2.lazySet(i3, t);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i3, o);
        this.f.lazySet(j4);
        return true;
    }

    public T l() {
        AtomicReferenceArray<Object> atomicReferenceArray = this.l;
        long j2 = this.m.get();
        int i2 = this.k;
        int i3 = ((int) j2) & i2;
        T t = (T) atomicReferenceArray.get(i3);
        boolean z = t == o;
        if (t != null && !z) {
            atomicReferenceArray.lazySet(i3, null);
            this.m.lazySet(j2 + 1);
            return t;
        } else if (!z) {
            return null;
        } else {
            int i4 = i2 + 1;
            AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i4);
            atomicReferenceArray.lazySet(i4, null);
            this.l = atomicReferenceArray2;
            T t2 = (T) atomicReferenceArray2.get(i3);
            if (t2 != null) {
                atomicReferenceArray2.lazySet(i3, null);
                this.m.lazySet(j2 + 1);
            }
            return t2;
        }
    }
}
