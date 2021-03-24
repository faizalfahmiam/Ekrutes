package y0.m0;

import java.util.Set;
import n0.d0.g;
import n0.v.n;
import n0.z.c.i;
import y0.v;
import y0.x;

public final class a implements x {
    public volatile Set<String> a;
    public volatile EnumC0263a b;
    public final b c;

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: y0.m0.a$a  reason: collision with other inner class name */
    public static final class EnumC0263a extends Enum<EnumC0263a> {
        public static final EnumC0263a f;
        public static final EnumC0263a g;
        public static final EnumC0263a h;
        public static final /* synthetic */ EnumC0263a[] i;

        static {
            EnumC0263a aVar = new EnumC0263a("NONE", 0);
            f = aVar;
            EnumC0263a aVar2 = new EnumC0263a("HEADERS", 2);
            g = aVar2;
            EnumC0263a aVar3 = new EnumC0263a("BODY", 3);
            h = aVar3;
            i = new EnumC0263a[]{aVar, new EnumC0263a("BASIC", 1), aVar2, aVar3};
        }

        public EnumC0263a(String str, int i2) {
        }

        public static EnumC0263a valueOf(String str) {
            return (EnumC0263a) Enum.valueOf(EnumC0263a.class, str);
        }

        public static EnumC0263a[] values() {
            return (EnumC0263a[]) i.clone();
        }
    }

    public interface b {
        public static final b a = new b$a();

        void a(String str);
    }

    public a(b bVar, int i) {
        b bVar2 = (i & 1) != 0 ? b.a : null;
        if (bVar2 != null) {
            this.c = bVar2;
            this.a = n.f;
            this.b = EnumC0263a.f;
            return;
        }
        i.f("logger");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x028c, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0287, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0288, code lost:
        m0.k.a.a.y(r5, r0);
     */
    @Override // y0.x
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public y0.g0 a(y0.x.a r21) {
        /*
        // Method dump skipped, instructions count: 821
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.m0.a.a(y0.x$a):y0.g0");
    }

    public final boolean b(v vVar) {
        String f = vVar.f("Content-Encoding");
        return f != null && !g.e(f, "identity", true) && !g.e(f, "gzip", true);
    }

    public final void c(v vVar, int i) {
        String str;
        int i2 = i * 2;
        if (this.a.contains(vVar.f[i2])) {
            str = "██";
        } else {
            str = vVar.f[i2 + 1];
        }
        b bVar = this.c;
        bVar.a(vVar.f[i2] + ": " + str);
    }
}
