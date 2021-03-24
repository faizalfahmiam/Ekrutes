package a1;

import a1.y;
import b1.h;
import b1.j;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p0.d0.g;
import p0.q;
import p0.z.c.f;
import p0.z.c.i;

public final class z extends e0 {
    public static final y g = y.a.a("multipart/mixed");
    public static final y h = y.a.a("multipart/form-data");
    public static final byte[] i = {(byte) 58, (byte) 32};
    public static final byte[] j = {(byte) 13, (byte) 10};
    public static final byte[] k;
    public static final b l = new b(null);
    public final y b;
    public long c;
    public final j d;
    public final y e;
    public final List<c> f;

    public static final class a {
        public final j a;
        public y b;
        public final List<c> c;

        public a() {
            String uuid = UUID.randomUUID().toString();
            i.b(uuid, "UUID.randomUUID().toString()");
            if (uuid != null) {
                this.a = j.j.c(uuid);
                this.b = z.g;
                this.c = new ArrayList();
                return;
            }
            i.f("boundary");
            throw null;
        }

        public final a a(c cVar) {
            if (cVar != null) {
                this.c.add(cVar);
                return this;
            }
            i.f("part");
            throw null;
        }

        public final z b() {
            if (!this.c.isEmpty()) {
                return new z(this.a, this.b, a1.l0.c.w(this.c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        public final a c(y yVar) {
            if (yVar == null) {
                i.f("type");
                throw null;
            } else if (i.a(yVar.b, "multipart")) {
                this.b = yVar;
                return this;
            } else {
                throw new IllegalArgumentException(("multipart != " + yVar).toString());
            }
        }
    }

    public static final class b {
        public b(f fVar) {
        }

        public final void a(StringBuilder sb, String str) {
            String str2;
            sb.append('\"');
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt == '\n') {
                    str2 = "%0A";
                } else if (charAt == '\r') {
                    str2 = "%0D";
                } else if (charAt == '\"') {
                    str2 = "%22";
                } else {
                    sb.append(charAt);
                }
                sb.append(str2);
            }
            sb.append('\"');
        }
    }

    public static final class c {
        public final v a;
        public final e0 b;

        public c(v vVar, e0 e0Var, f fVar) {
            this.a = vVar;
            this.b = e0Var;
        }

        public static final c a(v vVar, e0 e0Var) {
            boolean z = false;
            if (vVar.f("Content-Type") == null) {
                if (vVar.f("Content-Length") == null) {
                    z = true;
                }
                if (z) {
                    return new c(vVar, e0Var, null);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
            }
            throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
        }

        public static final c b(String str, String str2, e0 e0Var) {
            StringBuilder s = o0.b.a.a.a.s("form-data; name=");
            b bVar = z.l;
            bVar.a(s, str);
            if (str2 != null) {
                s.append("; filename=");
                bVar.a(s, str2);
            }
            String sb = s.toString();
            i.b(sb, "StringBuilder().apply(builderAction).toString()");
            ArrayList arrayList = new ArrayList(20);
            for (int i = 0; i < 19; i++) {
                char charAt = "Content-Disposition".charAt(i);
                if (!('!' <= charAt && '~' >= charAt)) {
                    throw new IllegalArgumentException(a1.l0.c.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), "Content-Disposition").toString());
                }
            }
            arrayList.add("Content-Disposition");
            arrayList.add(g.J(sb).toString());
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return a(new v((String[]) array, null), e0Var);
            }
            throw new q("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    static {
        y.a aVar = y.f;
        y.a.a("multipart/alternative");
        y.a.a("multipart/digest");
        y.a.a("multipart/parallel");
        byte b2 = (byte) 45;
        k = new byte[]{b2, b2};
    }

    public z(j jVar, y yVar, List<c> list) {
        if (jVar == null) {
            i.f("boundaryByteString");
            throw null;
        } else if (yVar != null) {
            this.d = jVar;
            this.e = yVar;
            this.f = list;
            y.a aVar = y.f;
            this.b = y.a.a(yVar + "; boundary=" + jVar.y());
            this.c = -1;
        } else {
            i.f("type");
            throw null;
        }
    }

    @Override // a1.e0
    public long a() {
        long j2 = this.c;
        if (j2 != -1) {
            return j2;
        }
        long d2 = d(null, true);
        this.c = d2;
        return d2;
    }

    @Override // a1.e0
    public y b() {
        return this.b;
    }

    @Override // a1.e0
    public void c(h hVar) {
        if (hVar != null) {
            d(hVar, false);
        } else {
            i.f("sink");
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: b1.f */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: b1.f */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: b1.f */
    /* JADX WARN: Multi-variable type inference failed */
    public final long d(h hVar, boolean z) {
        b1.f fVar;
        if (z) {
            hVar = new b1.f();
            fVar = hVar;
        } else {
            fVar = 0;
        }
        int size = this.f.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = this.f.get(i2);
            v vVar = cVar.a;
            e0 e0Var = cVar.b;
            if (hVar != null) {
                hVar.C(k);
                hVar.E(this.d);
                hVar.C(j);
                if (vVar != null) {
                    int size2 = vVar.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        hVar.O(vVar.g(i3)).C(i).O(vVar.i(i3)).C(j);
                    }
                }
                y b2 = e0Var.b();
                if (b2 != null) {
                    hVar.O("Content-Type: ").O(b2.a).C(j);
                }
                long a2 = e0Var.a();
                if (a2 != -1) {
                    hVar.O("Content-Length: ").P(a2).C(j);
                } else if (z) {
                    if (fVar != 0) {
                        fVar.b(fVar.g);
                        return -1;
                    }
                    i.e();
                    throw null;
                }
                byte[] bArr = j;
                hVar.C(bArr);
                if (z) {
                    j2 += a2;
                } else {
                    e0Var.c(hVar);
                }
                hVar.C(bArr);
            } else {
                i.e();
                throw null;
            }
        }
        if (hVar != null) {
            byte[] bArr2 = k;
            hVar.C(bArr2);
            hVar.E(this.d);
            hVar.C(bArr2);
            hVar.C(j);
            if (!z) {
                return j2;
            }
            if (fVar != 0) {
                long j3 = fVar.g;
                long j4 = j2 + j3;
                fVar.b(j3);
                return j4;
            }
            i.e();
            throw null;
        }
        i.e();
        throw null;
    }
}
