package a1;

import a1.l0.c;
import com.karumi.dexter.BuildConfig;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import p0.d0.g;
import p0.q;
import p0.z.c.f;
import p0.z.c.i;

public final class w {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final b l = new b(null);
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;
    public final List<String> g;
    public final List<String> h;
    public final String i;
    public final String j;

    public static final class a {
        public static final C0012a i = new C0012a(null);
        public String a;
        public String b = BuildConfig.FLAVOR;
        public String c = BuildConfig.FLAVOR;
        public String d;
        public int e = -1;
        public final List<String> f;
        public List<String> g;
        public String h;

        /* renamed from: a1.w$a$a  reason: collision with other inner class name */
        public static final class C0012a {
            public C0012a(f fVar) {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add(BuildConfig.FLAVOR);
        }

        public final a a(String str, String str2) {
            String str3 = null;
            if (str != null) {
                if (this.g == null) {
                    this.g = new ArrayList();
                }
                List<String> list = this.g;
                if (list != null) {
                    b bVar = w.l;
                    list.add(b.a(bVar, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211));
                    List<String> list2 = this.g;
                    if (list2 != null) {
                        if (str2 != null) {
                            str3 = b.a(bVar, str2, 0, 0, " \"'<>#&=", true, false, true, false, null, 211);
                        }
                        list2.add(str3);
                        return this;
                    }
                    i.e();
                    throw null;
                }
                i.e();
                throw null;
            }
            i.f("encodedName");
            throw null;
        }

        public final w b() {
            String str = this.a;
            if (str != null) {
                b bVar = w.l;
                String e2 = b.e(bVar, this.b, 0, 0, false, 7);
                String e3 = b.e(bVar, this.c, 0, 0, false, 7);
                String str2 = this.d;
                if (str2 != null) {
                    int c2 = c();
                    List<String> d2 = bVar.d(this.f, false);
                    List<String> list = this.g;
                    List<String> d3 = list != null ? bVar.d(list, true) : null;
                    String str3 = this.h;
                    return new w(str, e2, e3, str2, c2, d2, d3, str3 != null ? b.e(bVar, str3, 0, 0, false, 7) : null, toString());
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public final int c() {
            int i2 = this.e;
            if (i2 != -1) {
                return i2;
            }
            String str = this.a;
            if (str == null) {
                i.e();
                throw null;
            } else if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != 3213448) {
                    if (hashCode == 99617003 && str.equals("https")) {
                        return 443;
                    }
                } else if (str.equals("http")) {
                    return 80;
                }
                return -1;
            } else {
                i.f("scheme");
                throw null;
            }
        }

        public final a d(String str) {
            List<String> list;
            if (str != null) {
                b bVar = w.l;
                list = bVar.f(b.a(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211));
            } else {
                list = null;
            }
            this.g = list;
            return this;
        }

        /* JADX WARN: Type inference failed for: r3v10, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r3v14 */
        /* JADX WARN: Type inference failed for: r3v45 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:57)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:15)
            */
        /* JADX WARNING: Removed duplicated region for block: B:111:0x0267  */
        /* JADX WARNING: Removed duplicated region for block: B:112:0x0269  */
        /* JADX WARNING: Removed duplicated region for block: B:114:0x026c  */
        /* JADX WARNING: Removed duplicated region for block: B:115:0x0270  */
        /* JADX WARNING: Removed duplicated region for block: B:138:0x0316  */
        /* JADX WARNING: Removed duplicated region for block: B:225:0x03e4 A[SYNTHETIC] */
        public final a1.w.a e(a1.w r28, java.lang.String r29) {
            /*
            // Method dump skipped, instructions count: 1141
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.w.a.e(a1.w, java.lang.String):a1.w$a");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x0030, code lost:
            if ((r10.c.length() > 0) != false) goto L_0x0032;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b1, code lost:
            if (r1 != r6) goto L_0x00be;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.String toString() {
            /*
            // Method dump skipped, instructions count: 342
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.w.a.toString():java.lang.String");
        }
    }

    public static final class b {
        public b(f fVar) {
        }

        public static String a(b bVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3) {
            boolean z5;
            int i4 = (i3 & 1) != 0 ? 0 : i;
            int length = (i3 & 2) != 0 ? str.length() : i2;
            boolean z6 = (i3 & 8) != 0 ? false : z;
            boolean z7 = (i3 & 16) != 0 ? false : z2;
            boolean z8 = (i3 & 32) != 0 ? false : z3;
            boolean z9 = (i3 & 64) != 0 ? false : z4;
            Charset charset2 = (i3 & 128) != 0 ? null : charset;
            if (str != null) {
                int i5 = i4;
                while (i5 < length) {
                    int codePointAt = str.codePointAt(i5);
                    int i6 = 2;
                    if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z9) || g.b(str2, (char) codePointAt, false, 2) || ((codePointAt == 37 && (!z6 || (z7 && !bVar.c(str, i5, length)))) || (codePointAt == 43 && z8)))) {
                        b1.f fVar = new b1.f();
                        fVar.r0(str, i4, i5);
                        b1.f fVar2 = null;
                        while (i5 < length) {
                            int codePointAt2 = str.codePointAt(i5);
                            if (!z6 || !(codePointAt2 == 9 || codePointAt2 == 10 || codePointAt2 == 12 || codePointAt2 == 13)) {
                                if (codePointAt2 != 43 || !z8) {
                                    if (codePointAt2 < 32 || codePointAt2 == 127 || (codePointAt2 >= 128 && !z9)) {
                                        z5 = z8;
                                    } else {
                                        z5 = z8;
                                        if (!g.b(str2, (char) codePointAt2, false, i6) && (codePointAt2 != 37 || (z6 && (!z7 || bVar.c(str, i5, length))))) {
                                            fVar.s0(codePointAt2);
                                            i5 += Character.charCount(codePointAt2);
                                            i6 = 2;
                                            z8 = z5;
                                        }
                                    }
                                    if (fVar2 == null) {
                                        fVar2 = new b1.f();
                                    }
                                    if (charset2 == null || i.a(charset2, StandardCharsets.UTF_8)) {
                                        fVar2.s0(codePointAt2);
                                    } else {
                                        int charCount = Character.charCount(codePointAt2) + i5;
                                        boolean z10 = true;
                                        if (i5 >= 0) {
                                            if (charCount >= i5) {
                                                if (charCount > str.length()) {
                                                    z10 = false;
                                                }
                                                if (!z10) {
                                                    StringBuilder t = o0.b.a.a.a.t("endIndex > string.length: ", charCount, " > ");
                                                    t.append(str.length());
                                                    throw new IllegalArgumentException(t.toString().toString());
                                                } else if (i.a(charset2, p0.d0.a.a)) {
                                                    fVar2.r0(str, i5, charCount);
                                                } else {
                                                    String substring = str.substring(i5, charCount);
                                                    i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                                    byte[] bytes = substring.getBytes(charset2);
                                                    i.b(bytes, "(this as java.lang.String).getBytes(charset)");
                                                    fVar2.k0(bytes, 0, bytes.length);
                                                }
                                            } else {
                                                throw new IllegalArgumentException(o0.b.a.a.a.d("endIndex < beginIndex: ", charCount, " < ", i5).toString());
                                            }
                                        } else {
                                            throw new IllegalArgumentException(o0.b.a.a.a.c("beginIndex < 0: ", i5).toString());
                                        }
                                    }
                                    while (!fVar2.x()) {
                                        int readByte = fVar2.readByte() & 255;
                                        fVar.l0(37);
                                        char[] cArr = w.k;
                                        fVar.l0(cArr[(readByte >> 4) & 15]);
                                        fVar.l0(cArr[readByte & 15]);
                                    }
                                    i5 += Character.charCount(codePointAt2);
                                    i6 = 2;
                                    z8 = z5;
                                } else {
                                    fVar.q0(z6 ? "+" : "%2B");
                                }
                            }
                            z5 = z8;
                            i5 += Character.charCount(codePointAt2);
                            i6 = 2;
                            z8 = z5;
                        }
                        return fVar.f0();
                    }
                    i5 += Character.charCount(codePointAt);
                }
                String substring2 = str.substring(i4, length);
                i.b(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return substring2;
            }
            i.f("$this$canonicalize");
            throw null;
        }

        public static String e(b bVar, String str, int i, int i2, boolean z, int i3) {
            int i4;
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            if (str != null) {
                int i5 = i;
                while (i5 < i2) {
                    char charAt = str.charAt(i5);
                    if (charAt == '%' || (charAt == '+' && z)) {
                        b1.f fVar = new b1.f();
                        fVar.r0(str, i, i5);
                        while (i5 < i2) {
                            int codePointAt = str.codePointAt(i5);
                            if (codePointAt == 37 && (i4 = i5 + 2) < i2) {
                                int q = c.q(str.charAt(i5 + 1));
                                int q2 = c.q(str.charAt(i4));
                                if (!(q == -1 || q2 == -1)) {
                                    fVar.l0((q << 4) + q2);
                                    i5 = Character.charCount(codePointAt) + i4;
                                }
                            } else if (codePointAt == 43 && z) {
                                fVar.l0(32);
                                i5++;
                            }
                            fVar.s0(codePointAt);
                            i5 += Character.charCount(codePointAt);
                        }
                        return fVar.f0();
                    }
                    i5++;
                }
                String substring = str.substring(i, i2);
                i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return substring;
            }
            i.f("$this$percentDecode");
            throw null;
        }

        public final int b(String str) {
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != 3213448) {
                    if (hashCode == 99617003 && str.equals("https")) {
                        return 443;
                    }
                } else if (str.equals("http")) {
                    return 80;
                }
                return -1;
            }
            i.f("scheme");
            throw null;
        }

        public final boolean c(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && c.q(str.charAt(i + 1)) != -1 && c.q(str.charAt(i3)) != -1;
        }

        public final List<String> d(List<String> list, boolean z) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String next = it.next();
                arrayList.add(next != null ? e(this, next, 0, 0, z, 3) : null);
            }
            List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
            i.b(unmodifiableList, "Collections.unmodifiableList(result)");
            return unmodifiableList;
        }

        public final List<String> f(String str) {
            String str2;
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int k = g.k(str, '&', i, false, 4);
                if (k == -1) {
                    k = str.length();
                }
                int k2 = g.k(str, '=', i, false, 4);
                if (k2 == -1 || k2 > k) {
                    String substring = str.substring(i, k);
                    i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i, k2);
                    i.b(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(k2 + 1, k);
                    i.b(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i = k + 1;
            }
            return arrayList;
        }
    }

    public w(String str, String str2, String str3, String str4, int i2, List<String> list, List<String> list2, String str5, String str6) {
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i2;
        this.g = list;
        this.h = list2;
        this.i = str5;
        this.j = str6;
        this.a = i.a(str, "https");
    }

    public final String a() {
        if (this.d.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int k2 = g.k(this.j, ':', this.b.length() + 3, false, 4) + 1;
        int k3 = g.k(this.j, '@', 0, false, 6);
        String str = this.j;
        if (str != null) {
            String substring = str.substring(k2, k3);
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new q("null cannot be cast to non-null type java.lang.String");
    }

    public final String b() {
        int k2 = g.k(this.j, '/', this.b.length() + 3, false, 4);
        String str = this.j;
        int g2 = c.g(str, "?#", k2, str.length());
        String str2 = this.j;
        if (str2 != null) {
            String substring = str2.substring(k2, g2);
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new q("null cannot be cast to non-null type java.lang.String");
    }

    public final List<String> c() {
        int k2 = g.k(this.j, '/', this.b.length() + 3, false, 4);
        String str = this.j;
        int g2 = c.g(str, "?#", k2, str.length());
        ArrayList arrayList = new ArrayList();
        while (k2 < g2) {
            int i2 = k2 + 1;
            int f2 = c.f(this.j, '/', i2, g2);
            String str2 = this.j;
            if (str2 != null) {
                String substring = str2.substring(i2, f2);
                i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(substring);
                k2 = f2;
            } else {
                throw new q("null cannot be cast to non-null type java.lang.String");
            }
        }
        return arrayList;
    }

    public final String d() {
        if (this.h == null) {
            return null;
        }
        int k2 = g.k(this.j, '?', 0, false, 6) + 1;
        String str = this.j;
        int f2 = c.f(str, '#', k2, str.length());
        String str2 = this.j;
        if (str2 != null) {
            String substring = str2.substring(k2, f2);
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new q("null cannot be cast to non-null type java.lang.String");
    }

    public final String e() {
        if (this.c.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        int length = this.b.length() + 3;
        String str = this.j;
        int g2 = c.g(str, ":@", length, str.length());
        String str2 = this.j;
        if (str2 != null) {
            String substring = str2.substring(length, g2);
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new q("null cannot be cast to non-null type java.lang.String");
    }

    public boolean equals(Object obj) {
        return (obj instanceof w) && i.a(((w) obj).j, this.j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final a1.w.a f() {
        /*
        // Method dump skipped, instructions count: 145
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.w.f():a1.w$a");
    }

    public final a g(String str) {
        if (str != null) {
            try {
                a aVar = new a();
                aVar.e(this, str);
                return aVar;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        } else {
            i.f("link");
            throw null;
        }
    }

    public final String h() {
        a g2 = g("/...");
        if (g2 != null) {
            Objects.requireNonNull(g2);
            b bVar = l;
            g2.b = b.a(bVar, BuildConfig.FLAVOR, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
            g2.c = b.a(bVar, BuildConfig.FLAVOR, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
            return g2.b().j;
        }
        i.e();
        throw null;
    }

    public int hashCode() {
        return this.j.hashCode();
    }

    public final w i(String str) {
        if (str != null) {
            a g2 = g(str);
            if (g2 != null) {
                return g2.b();
            }
            return null;
        }
        i.f("link");
        throw null;
    }

    public final URI j() {
        String str;
        String str2;
        int i2;
        List<String> list;
        int i3;
        String str3;
        a f2 = f();
        b bVar = l;
        String str4 = f2.d;
        String str5 = "nativePattern.matcher(in…).replaceAll(replacement)";
        String str6 = null;
        if (str4 != null) {
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            i.b(compile, "Pattern.compile(pattern)");
            str = compile.matcher(str4).replaceAll(BuildConfig.FLAVOR);
            i.b(str, str5);
        } else {
            str = null;
        }
        f2.d = str;
        int i4 = 0;
        for (int size = f2.f.size(); i4 < size; size = size) {
            List<String> list2 = f2.f;
            list2.set(i4, b.a(bVar, list2.get(i4), 0, 0, "[]", true, true, false, false, null, 227));
            i4++;
        }
        List<String> list3 = f2.g;
        if (list3 != null) {
            int size2 = list3.size();
            int i5 = 0;
            while (i5 < size2) {
                String str7 = list3.get(i5);
                if (str7 != null) {
                    i2 = size2;
                    str2 = str5;
                    list = list3;
                    str3 = b.a(bVar, str7, 0, 0, "\\^`{|}", true, true, true, false, null, 195);
                    i3 = i5;
                } else {
                    i2 = size2;
                    str2 = str5;
                    list = list3;
                    i3 = i5;
                    str3 = null;
                }
                list.set(i3, str3);
                i5 = i3 + 1;
                list3 = list;
                size2 = i2;
                str5 = str2;
            }
        }
        String str8 = f2.h;
        if (str8 != null) {
            str6 = b.a(bVar, str8, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163);
        }
        f2.h = str6;
        String aVar = f2.toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e2) {
            try {
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                i.b(compile2, "Pattern.compile(pattern)");
                String replaceAll = compile2.matcher(aVar).replaceAll(BuildConfig.FLAVOR);
                i.b(replaceAll, str5);
                URI create = URI.create(replaceAll);
                i.b(create, "URI.create(stripped)");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public String toString() {
        return this.j;
    }
}
