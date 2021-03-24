package p0.d0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p0.b0.c;
import p0.c0.h;
import p0.l;
import p0.q;
import p0.z.b.p;
import p0.z.c.i;

public final class b implements h<c> {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final p<CharSequence, Integer, l<Integer, Integer>> d;

    public static final class a implements Iterator<c>, p0.z.c.y.a {
        public int f = -1;
        public int g;
        public int h;
        public c i;
        public int j;
        public final /* synthetic */ b k;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a(b bVar) {
            this.k = bVar;
            int i2 = bVar.b;
            int length = bVar.a.length();
            if (length >= 0) {
                if (i2 < 0) {
                    i2 = 0;
                } else if (i2 > length) {
                    i2 = length;
                }
                this.g = i2;
                this.h = i2;
                return;
            }
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + length + " is less than minimum " + 0 + '.');
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
            if (r6 < r3) goto L_0x001a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b() {
            /*
            // Method dump skipped, instructions count: 126
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.d0.b.a.b():void");
        }

        public boolean hasNext() {
            if (this.f == -1) {
                b();
            }
            return this.f == 1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public c next() {
            if (this.f == -1) {
                b();
            }
            if (this.f != 0) {
                c cVar = this.i;
                if (cVar != null) {
                    this.i = null;
                    this.f = -1;
                    return cVar;
                }
                throw new q("null cannot be cast to non-null type kotlin.ranges.IntRange");
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: p0.z.b.p<? super java.lang.CharSequence, ? super java.lang.Integer, p0.l<java.lang.Integer, java.lang.Integer>> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(CharSequence charSequence, int i, int i2, p<? super CharSequence, ? super Integer, l<Integer, Integer>> pVar) {
        if (charSequence != null) {
            this.a = charSequence;
            this.b = i;
            this.c = i2;
            this.d = pVar;
            return;
        }
        i.f("input");
        throw null;
    }

    @Override // p0.c0.h
    public Iterator<c> iterator() {
        return new a(this);
    }
}
