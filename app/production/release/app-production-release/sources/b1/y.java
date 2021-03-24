package b1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import n0.z.c.i;
import y0.d0;
import y0.e0;
import y0.t;
import y0.v;
import y0.w;
import y0.y;
import y0.z;
import z0.h;

public final class y {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final String a;
    public final w b;
    @Nullable
    public String c;
    @Nullable
    public w.a d;
    public final d0.a e = new d0.a();
    public final v.a f;
    @Nullable
    public y0.y g;
    public final boolean h;
    @Nullable
    public z.a i;
    @Nullable
    public t.a j;
    @Nullable
    public e0 k;

    public static class a extends e0 {
        public final e0 b;
        public final y0.y c;

        public a(e0 e0Var, y0.y yVar) {
            this.b = e0Var;
            this.c = yVar;
        }

        @Override // y0.e0
        public long a() {
            return this.b.a();
        }

        @Override // y0.e0
        public y0.y b() {
            return this.c;
        }

        @Override // y0.e0
        public void c(h hVar) {
            this.b.c(hVar);
        }
    }

    public y(String str, w wVar, @Nullable String str2, @Nullable v vVar, @Nullable y0.y yVar, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = wVar;
        this.c = str2;
        this.g = yVar;
        this.h = z;
        this.f = vVar != null ? vVar.h() : new v.a();
        if (z2) {
            this.j = new t.a();
        } else if (z3) {
            z.a aVar = new z.a();
            this.i = aVar;
            aVar.c(z.h);
        }
    }

    public void a(String str, String str2, boolean z) {
        w.b bVar = w.l;
        t.a aVar = this.j;
        if (z) {
            if (str != null) {
                aVar.a.add(w.b.a(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, aVar.c, 83));
                aVar.b.add(w.b.a(bVar, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, aVar.c, 83));
                return;
            }
            i.f("name");
            throw null;
        } else if (str != null) {
            aVar.a.add(w.b.a(bVar, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, aVar.c, 91));
            aVar.b.add(w.b.a(bVar, str2, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, aVar.c, 91));
        } else {
            i.f("name");
            throw null;
        }
    }

    public void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                y.a aVar = y0.y.f;
                this.g = y.a.a(str2);
            } catch (IllegalArgumentException e2) {
                throw new IllegalArgumentException(m0.b.a.a.a.h("Malformed content type: ", str2), e2);
            }
        } else {
            this.f.a(str, str2);
        }
    }

    public void c(v vVar, e0 e0Var) {
        z.a aVar = this.i;
        Objects.requireNonNull(aVar);
        if (e0Var != null) {
            boolean z = false;
            if ((vVar != null ? vVar.f("Content-Type") : null) == null) {
                if ((vVar != null ? vVar.f("Content-Length") : null) == null) {
                    z = true;
                }
                if (z) {
                    aVar.a(new z.c(vVar, e0Var, null));
                    return;
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
            }
            throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
        }
        i.f("body");
        throw null;
    }

    public void d(String str, @Nullable String str2, boolean z) {
        String str3 = this.c;
        String str4 = null;
        if (str3 != null) {
            w.a g2 = this.b.g(str3);
            this.d = g2;
            if (g2 != null) {
                this.c = null;
            } else {
                StringBuilder s = m0.b.a.a.a.s("Malformed URL. Base: ");
                s.append(this.b);
                s.append(", Relative: ");
                s.append(this.c);
                throw new IllegalArgumentException(s.toString());
            }
        }
        if (z) {
            this.d.a(str, str2);
            return;
        }
        w.a aVar = this.d;
        if (str != null) {
            if (aVar.g == null) {
                aVar.g = new ArrayList();
            }
            List<String> list = aVar.g;
            if (list != null) {
                w.b bVar = w.l;
                list.add(w.b.a(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219));
                List<String> list2 = aVar.g;
                if (list2 != null) {
                    if (str2 != null) {
                        str4 = w.b.a(bVar, str2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219);
                    }
                    list2.add(str4);
                    return;
                }
                i.e();
                throw null;
            }
            i.e();
            throw null;
        }
        i.f("name");
        throw null;
    }
}
