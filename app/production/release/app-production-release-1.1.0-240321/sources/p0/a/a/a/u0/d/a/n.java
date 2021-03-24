package p0.a.a.a.u0.d.a;

import java.util.Arrays;
import java.util.Set;
import p0.a.a.a.u0.d.a.d0.g;
import p0.a.a.a.u0.d.a.d0.t;
import p0.a.a.a.u0.f.b;
import p0.z.c.i;

public interface n {

    public static final class a {
        public final p0.a.a.a.u0.f.a a;
        public final byte[] b;
        public final g c;

        public a(p0.a.a.a.u0.f.a aVar, byte[] bArr, g gVar, int i) {
            int i2 = i & 2;
            gVar = (i & 4) != 0 ? null : gVar;
            this.a = aVar;
            this.b = null;
            this.c = gVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return i.a(this.a, aVar.a) && i.a(this.b, aVar.b) && i.a(this.c, aVar.c);
        }

        public int hashCode() {
            p0.a.a.a.u0.f.a aVar = this.a;
            int i = 0;
            int hashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
            byte[] bArr = this.b;
            int hashCode2 = (hashCode + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
            g gVar = this.c;
            if (gVar != null) {
                i = gVar.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            StringBuilder s = o0.b.a.a.a.s("Request(classId=");
            s.append(this.a);
            s.append(", previouslyFoundClassFileContent=");
            s.append(Arrays.toString(this.b));
            s.append(", outerClass=");
            s.append(this.c);
            s.append(")");
            return s.toString();
        }
    }

    t a(b bVar);

    g b(a aVar);

    Set<String> c(b bVar);
}
