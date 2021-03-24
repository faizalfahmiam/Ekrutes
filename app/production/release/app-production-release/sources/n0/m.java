package n0;

import java.io.Serializable;
import n0.z.c.i;

public final class m<T> implements Serializable {

    public static final class a implements Serializable {
        public final Throwable f;

        public a(Throwable th) {
            this.f = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && i.a(this.f, ((a) obj).f);
        }

        public int hashCode() {
            return this.f.hashCode();
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("Failure(");
            s.append(this.f);
            s.append(')');
            return s.toString();
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).f;
        }
        return null;
    }
}
