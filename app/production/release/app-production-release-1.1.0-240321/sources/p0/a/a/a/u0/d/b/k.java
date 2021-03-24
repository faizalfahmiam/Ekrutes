package p0.a.a.a.u0.d.b;

import java.util.Arrays;
import java.util.Objects;
import p0.a.a.a.u0.d.a.d0.g;
import p0.a.a.a.u0.k.b.s;
import p0.z.c.f;
import p0.z.c.i;

public interface k extends s {

    public static abstract class a {

        /* renamed from: p0.a.a.a.u0.d.b.k$a$a  reason: collision with other inner class name */
        public static final class C0158a extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0158a)) {
                    return false;
                }
                Objects.requireNonNull((C0158a) obj);
                return i.a(null, null);
            }

            public int hashCode() {
                return 0;
            }

            public String toString() {
                StringBuilder s = o0.b.a.a.a.s("ClassFileContent(content=");
                s.append(Arrays.toString((byte[]) null));
                s.append(")");
                return s.toString();
            }
        }

        public static final class b extends a {
            public final l a;

            public b(l lVar) {
                super(null);
                this.a = lVar;
            }

            public boolean equals(Object obj) {
                if (this != obj) {
                    return (obj instanceof b) && i.a(this.a, ((b) obj).a);
                }
                return true;
            }

            public int hashCode() {
                l lVar = this.a;
                if (lVar != null) {
                    return lVar.hashCode();
                }
                return 0;
            }

            public String toString() {
                StringBuilder s = o0.b.a.a.a.s("KotlinClass(kotlinJvmBinaryClass=");
                s.append(this.a);
                s.append(")");
                return s.toString();
            }
        }

        public a(f fVar) {
        }

        public final l a() {
            b bVar = (b) (!(this instanceof b) ? null : this);
            if (bVar != null) {
                return bVar.a;
            }
            return null;
        }
    }

    a a(g gVar);

    a c(p0.a.a.a.u0.f.a aVar);
}
