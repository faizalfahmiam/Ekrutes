package v0.a.m.h;

import java.io.Serializable;

public enum c {
    COMPLETE;

    public static final class a implements Serializable {
        public String toString() {
            return "NotificationLite.Disposable[null]";
        }
    }

    public static final class b implements Serializable {
        public final Throwable f;

        public b(Throwable th) {
            this.f = th;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            Throwable th = this.f;
            Throwable th2 = ((b) obj).f;
            return th == th2 || (th != null && th.equals(th2));
        }

        public int hashCode() {
            return this.f.hashCode();
        }

        public String toString() {
            StringBuilder s = m0.b.a.a.a.s("NotificationLite.Error[");
            s.append(this.f);
            s.append("]");
            return s.toString();
        }
    }

    public String toString() {
        return "NotificationLite.Complete";
    }
}
