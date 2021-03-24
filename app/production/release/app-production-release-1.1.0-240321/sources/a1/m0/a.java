package a1.m0;

import a1.v;
import a1.x;
import java.util.Set;
import p0.d0.g;
import p0.v.n;
import p0.z.c.i;

public final class a implements x {
    public volatile Set<String> a;
    public volatile EnumC0010a b;
    public final b c;

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* renamed from: a1.m0.a$a  reason: collision with other inner class name */
    public static final class EnumC0010a extends Enum<EnumC0010a> {
        public static final EnumC0010a f;
        public static final EnumC0010a g;
        public static final EnumC0010a h;
        public static final /* synthetic */ EnumC0010a[] i;

        static {
            EnumC0010a aVar = new EnumC0010a("NONE", 0);
            f = aVar;
            EnumC0010a aVar2 = new EnumC0010a("HEADERS", 2);
            g = aVar2;
            EnumC0010a aVar3 = new EnumC0010a("BODY", 3);
            h = aVar3;
            i = new EnumC0010a[]{aVar, new EnumC0010a("BASIC", 1), aVar2, aVar3};
        }

        public EnumC0010a(String str, int i2) {
        }

        public static EnumC0010a valueOf(String str) {
            return (EnumC0010a) Enum.valueOf(EnumC0010a.class, str);
        }

        public static EnumC0010a[] values() {
            return (EnumC0010a[]) i.clone();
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
            this.b = EnumC0010a.f;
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
        o0.k.a.a.y(r5, r0);
     */
    @Override // a1.x
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a1.g0 a(a1.x.a r21) {
        /*
        // Method dump skipped, instructions count: 821
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.m0.a.a(a1.x$a):a1.g0");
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
