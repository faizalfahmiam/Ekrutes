package n0.a.a.a.u0.e.a0.b;

import n0.z.c.f;
import n0.z.c.i;

public abstract class e {

    public static final class a extends e {
        public final String a;
        public final String b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(null);
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                this.a = str;
                this.b = str2;
            } else {
                i.f("desc");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.e.a0.b.e
        public String a() {
            return this.a + ':' + this.b;
        }

        @Override // n0.a.a.a.u0.e.a0.b.e
        public String b() {
            return this.b;
        }

        @Override // n0.a.a.a.u0.e.a0.b.e
        public String c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
        }

        public int hashCode() {
            String str = this.a;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }
    }

    public static final class b extends e {
        public final String a;
        public final String b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(String str, String str2) {
            super(null);
            if (str == null) {
                i.f("name");
                throw null;
            } else if (str2 != null) {
                this.a = str;
                this.b = str2;
            } else {
                i.f("desc");
                throw null;
            }
        }

        @Override // n0.a.a.a.u0.e.a0.b.e
        public String a() {
            return this.a + this.b;
        }

        @Override // n0.a.a.a.u0.e.a0.b.e
        public String b() {
            return this.b;
        }

        @Override // n0.a.a.a.u0.e.a0.b.e
        public String c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return i.a(this.a, bVar.a) && i.a(this.b, bVar.b);
        }

        public int hashCode() {
            String str = this.a;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }
    }

    public e(f fVar) {
    }

    public abstract String a();

    public abstract String b();

    public abstract String c();

    public final String toString() {
        return a();
    }
}
