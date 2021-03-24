package p0.a.a.a.u0.e.z;

import com.karumi.dexter.BuildConfig;
import p0.a.a.a.u0.e.v;
import p0.b;

public final class f {
    public final a a;
    public final v.d b;
    public final b c;
    public final Integer d;
    public final String e;

    public static final class a {
        public static final a d = new a(256, 256, 256);
        public static final C0179a e = new C0179a(null);
        public final int a;
        public final int b;
        public final int c;

        /* renamed from: p0.a.a.a.u0.e.z.f$a$a  reason: collision with other inner class name */
        public static final class C0179a {
            public C0179a(p0.z.c.f fVar) {
            }
        }

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public a(int i, int i2, int i3, int i4) {
            i3 = (i4 & 4) != 0 ? 0 : i3;
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
        }

        public int hashCode() {
            return (((this.a * 31) + this.b) * 31) + this.c;
        }

        public String toString() {
            int i;
            StringBuilder sb;
            if (this.c == 0) {
                sb = new StringBuilder();
                sb.append(this.a);
                sb.append('.');
                i = this.b;
            } else {
                sb = new StringBuilder();
                sb.append(this.a);
                sb.append('.');
                sb.append(this.b);
                sb.append('.');
                i = this.c;
            }
            sb.append(i);
            return sb.toString();
        }
    }

    public f(a aVar, v.d dVar, b bVar, Integer num, String str) {
        this.a = aVar;
        this.b = dVar;
        this.c = bVar;
        this.d = num;
        this.e = str;
    }

    public String toString() {
        String str;
        StringBuilder s = o0.b.a.a.a.s("since ");
        s.append(this.a);
        s.append(' ');
        s.append(this.c);
        Integer num = this.d;
        String str2 = BuildConfig.FLAVOR;
        if (num != null) {
            StringBuilder s2 = o0.b.a.a.a.s(" error ");
            s2.append(this.d);
            str = s2.toString();
        } else {
            str = str2;
        }
        s.append(str);
        if (this.e != null) {
            StringBuilder s3 = o0.b.a.a.a.s(": ");
            s3.append(this.e);
            str2 = s3.toString();
        }
        s.append(str2);
        return s.toString();
    }
}
