package m0.d.a.l.v;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import m0.d.a.r.g;
import m0.d.a.r.j;

public class m<A, B> {
    public final g<b<A>, B> a;

    public class a extends g<b<A>, B> {
        public a(m mVar, long j) {
            super(j);
        }

        @Override // m0.d.a.r.g
        public void c(Object obj, Object obj2) {
            b<?> bVar = (b) obj;
            Objects.requireNonNull(bVar);
            Queue<b<?>> queue = b.d;
            synchronized (queue) {
                queue.offer(bVar);
            }
        }
    }

    public static final class b<A> {
        public static final Queue<b<?>> d = new ArrayDeque(0);
        public int a;
        public int b;
        public A c;

        static {
            char[] cArr = j.a;
        }

        public static <A> b<A> a(A a2, int i, int i2) {
            b<A> bVar;
            Queue<b<?>> queue = d;
            synchronized (queue) {
                bVar = (b<A>) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.c = a2;
            bVar.b = i;
            bVar.a = i2;
            return bVar;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && this.a == bVar.a && this.c.equals(bVar.c);
        }

        public int hashCode() {
            return this.c.hashCode() + (((this.a * 31) + this.b) * 31);
        }
    }

    public m(long j) {
        this.a = new a(this, j);
    }
}
