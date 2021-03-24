package p0.d0;

import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p0.b0.a;
import p0.b0.c;
import p0.b0.d;
import p0.c0.h;
import p0.c0.q;
import p0.v.f;
import p0.z.c.i;

public class g extends f {
    public static h A(CharSequence charSequence, String[] strArr, boolean z, int i, int i2) {
        return q.g(r(charSequence, strArr, 0, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0 : i, 2), new j(charSequence));
    }

    public static final boolean B(String str, String str2, int i, boolean z) {
        if (str == null) {
            i.f("$this$startsWith");
            throw null;
        } else if (str2 != null) {
            return !z ? str.startsWith(str2, i) : s(str, i, str2, 0, str2.length(), z);
        } else {
            i.f("prefix");
            throw null;
        }
    }

    public static final boolean C(String str, String str2, boolean z) {
        if (str == null) {
            i.f("$this$startsWith");
            throw null;
        } else if (str2 != null) {
            return !z ? str.startsWith(str2) : s(str, 0, str2, 0, str2.length(), z);
        } else {
            i.f("prefix");
            throw null;
        }
    }

    public static final String D(CharSequence charSequence, c cVar) {
        if (charSequence == null) {
            i.f("$this$substring");
            throw null;
        } else if (cVar != null) {
            return charSequence.subSequence(Integer.valueOf(cVar.f).intValue(), Integer.valueOf(cVar.g).intValue() + 1).toString();
        } else {
            i.f("range");
            throw null;
        }
    }

    public static final String E(String str, String str2, String str3) {
        if (str == null) {
            i.f("$this$substringAfter");
            throw null;
        } else if (str2 == null) {
            i.f("delimiter");
            throw null;
        } else if (str3 != null) {
            int h = h(str, str2, 0, false);
            if (h == -1) {
                return str3;
            }
            String substring = str.substring(str2.length() + h, str.length());
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        } else {
            i.f("missingDelimiterValue");
            throw null;
        }
    }

    public static final String F(String str, char c, String str2) {
        if (str == null) {
            i.f("$this$substringAfterLast");
            throw null;
        } else if (str2 != null) {
            int o = o(str, c, 0, false, 6);
            if (o == -1) {
                return str2;
            }
            String substring = str.substring(o + 1, str.length());
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        } else {
            i.f("missingDelimiterValue");
            throw null;
        }
    }

    public static /* synthetic */ String G(String str, char c, String str2, int i) {
        return F(str, c, (i & 2) != 0 ? str : null);
    }

    public static String H(String str, String str2, String str3, int i) {
        String str4 = (i & 2) != 0 ? str : null;
        if (str == null) {
            i.f("$this$substringBefore");
            throw null;
        } else if (str4 != null) {
            int h = h(str, str2, 0, false);
            if (h == -1) {
                return str4;
            }
            String substring = str.substring(0, h);
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        } else {
            i.f("missingDelimiterValue");
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Integer I(java.lang.String r10, int r11) {
        /*
        // Method dump skipped, instructions count: 104
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.d0.g.I(java.lang.String, int):java.lang.Integer");
    }

    public static final CharSequence J(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean W = p0.a.a.a.u0.m.o1.c.W(charSequence.charAt(!z ? i : length));
            if (!z) {
                if (!W) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!W) {
                break;
            } else {
                length--;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String K(String str, String str2, int i) {
        String str3;
        String str4 = (i & 1) != 0 ? "|" : null;
        if (str == null) {
            i.f("$this$trimMargin");
            throw null;
        } else if (str4 == null) {
            i.f("marginPrefix");
            throw null;
        } else if (!n(str4)) {
            List j = q.j(A(str, new String[]{"\r\n", "\n", "\r"}, false, 0, 6));
            int size = (j.size() * 0) + str.length();
            int s = f.s(j);
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : j) {
                int i3 = i2 + 1;
                if (i2 >= 0) {
                    String str5 = (String) obj;
                    if ((i2 == 0 || i2 == s) && n(str5)) {
                        str5 = null;
                    } else {
                        int length = str5.length();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length) {
                                i4 = -1;
                                break;
                            } else if (!p0.a.a.a.u0.m.o1.c.W(str5.charAt(i4))) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        if (i4 != -1 && B(str5, str4, i4, false)) {
                            str3 = str5.substring(str4.length() + i4);
                            i.b(str3, "(this as java.lang.String).substring(startIndex)");
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            str5 = str3;
                        }
                    }
                    if (str5 != null) {
                        arrayList.add(str5);
                    }
                    i2 = i3;
                } else {
                    f.T();
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder(size);
            f.v(arrayList, sb, "\n", null, null, 0, null, null, R.styleable.AppCompatTheme_windowNoTitle);
            String sb2 = sb.toString();
            i.b(sb2, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
            return sb2;
        } else {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
    }

    public static final String a(String str) {
        if (str != null) {
            if (!(str.length() > 0) || !Character.isLowerCase(str.charAt(0))) {
                return str;
            }
            StringBuilder sb = new StringBuilder();
            String substring = str.substring(0, 1);
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String upperCase = substring.toUpperCase();
            i.b(upperCase, "(this as java.lang.String).toUpperCase()");
            sb.append(upperCase);
            String substring2 = str.substring(1);
            i.b(substring2, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring2);
            return sb.toString();
        }
        i.f("$this$capitalize");
        throw null;
    }

    public static boolean b(CharSequence charSequence, char c, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if (charSequence != null) {
            return k(charSequence, c, 0, z, 2) >= 0;
        }
        i.f("$this$contains");
        throw null;
    }

    public static boolean c(CharSequence charSequence, CharSequence charSequence2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if (charSequence == null) {
            i.f("$this$contains");
            throw null;
        } else if (h(charSequence, (String) charSequence2, 0, z) >= 0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean d(String str, String str2, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if (str == null) {
            i.f("$this$endsWith");
            throw null;
        } else if (str2 != null) {
            return !z ? str.endsWith(str2) : s(str, str.length() - str2.length(), str2, 0, str2.length(), true);
        } else {
            i.f("suffix");
            throw null;
        }
    }

    public static final boolean e(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static final c f(CharSequence charSequence) {
        return new c(0, charSequence.length() - 1);
    }

    public static final int g(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.length() - 1;
        }
        i.f("$this$lastIndex");
        throw null;
    }

    public static final int h(CharSequence charSequence, String str, int i, boolean z) {
        if (charSequence == null) {
            i.f("$this$indexOf");
            throw null;
        } else if (str != null) {
            return (z || !(charSequence instanceof String)) ? j(charSequence, str, i, charSequence.length(), z, false, 16) : ((String) charSequence).indexOf(str, i);
        } else {
            i.f("string");
            throw null;
        }
    }

    public static final int i(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        a aVar;
        if (!z2) {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            aVar = new c(i, i2);
        } else {
            int g = g(charSequence);
            if (i > g) {
                i = g;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            aVar = d.b(i, i2);
        }
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int i3 = aVar.f;
            int i4 = aVar.g;
            int i5 = aVar.h;
            if (i5 >= 0) {
                if (i3 > i4) {
                    return -1;
                }
            } else if (i3 < i4) {
                return -1;
            }
            while (!t(charSequence2, 0, charSequence, i3, charSequence2.length(), z)) {
                if (i3 == i4) {
                    return -1;
                }
                i3 += i5;
            }
            return i3;
        }
        int i6 = aVar.f;
        int i7 = aVar.g;
        int i8 = aVar.h;
        if (i8 >= 0) {
            if (i6 > i7) {
                return -1;
            }
        } else if (i6 < i7) {
            return -1;
        }
        while (!s((String) charSequence2, 0, (String) charSequence, i6, charSequence2.length(), z)) {
            if (i6 == i7) {
                return -1;
            }
            i6 += i8;
        }
        return i6;
    }

    public static /* synthetic */ int j(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3) {
        return i(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static int k(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if (charSequence == null) {
            i.f("$this$indexOf");
            throw null;
        } else if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c, i);
        } else {
            return m(charSequence, new char[]{c}, i, z);
        }
    }

    public static /* synthetic */ int l(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return h(charSequence, str, i, z);
    }

    public static final int m(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        if (cArr == null) {
            i.f("chars");
            throw null;
        } else if (z || cArr.length != 1 || !(charSequence instanceof String)) {
            if (i < 0) {
                i = 0;
            }
            int g = g(charSequence);
            if (i > g) {
                return -1;
            }
            while (true) {
                char charAt = charSequence.charAt(i);
                int length = cArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    } else if (p0.a.a.a.u0.m.o1.c.z(cArr[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return i;
                }
                if (i == g) {
                    return -1;
                }
                i++;
            }
        } else {
            return ((String) charSequence).indexOf(o0.k.a.a.K2(cArr), i);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003e A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean n(java.lang.CharSequence r4) {
        /*
            if (r4 == 0) goto L_0x0040
            int r0 = r4.length()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x003f
            p0.b0.c r0 = f(r4)
            boolean r3 = r0 instanceof java.util.Collection
            if (r3 == 0) goto L_0x001c
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x001c
            goto L_0x003a
        L_0x001c:
            java.util.Iterator r0 = r0.iterator()
        L_0x0020:
            r3 = r0
            p0.b0.b r3 = (p0.b0.b) r3
            boolean r3 = r3.g
            if (r3 == 0) goto L_0x003a
            r3 = r0
            p0.v.r r3 = (p0.v.r) r3
            int r3 = r3.b()
            char r3 = r4.charAt(r3)
            boolean r3 = p0.a.a.a.u0.m.o1.c.W(r3)
            if (r3 != 0) goto L_0x0020
            r4 = 0
            goto L_0x003b
        L_0x003a:
            r4 = 1
        L_0x003b:
            if (r4 == 0) goto L_0x003e
            goto L_0x003f
        L_0x003e:
            r1 = 0
        L_0x003f:
            return r1
        L_0x0040:
            java.lang.String r4 = "$this$isBlank"
            p0.z.c.i.f(r4)
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.d0.g.n(java.lang.CharSequence):boolean");
    }

    public static int o(CharSequence charSequence, char c, int i, boolean z, int i2) {
        boolean z2;
        if ((i2 & 2) != 0) {
            i = g(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if (charSequence == null) {
            i.f("$this$lastIndexOf");
            throw null;
        } else if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(c, i);
        } else {
            char[] cArr = {c};
            if (z || !(charSequence instanceof String)) {
                int g = g(charSequence);
                if (i > g) {
                    i = g;
                }
                while (i >= 0) {
                    char charAt = charSequence.charAt(i);
                    int i3 = 0;
                    while (true) {
                        if (i3 >= 1) {
                            z2 = false;
                            break;
                        } else if (p0.a.a.a.u0.m.o1.c.z(cArr[i3], charAt, z)) {
                            z2 = true;
                            break;
                        } else {
                            i3++;
                        }
                    }
                    if (z2) {
                        return i;
                    }
                    i--;
                }
                return -1;
            }
            return ((String) charSequence).lastIndexOf(o0.k.a.a.K2(cArr), i);
        }
    }

    public static int p(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = g(charSequence);
        }
        boolean z2 = (i2 & 4) != 0 ? false : z;
        if (charSequence == null) {
            i.f("$this$lastIndexOf");
            throw null;
        } else if (str != null) {
            return (z2 || !(charSequence instanceof String)) ? i(charSequence, str, i, 0, z2, true) : ((String) charSequence).lastIndexOf(str, i);
        } else {
            i.f("string");
            throw null;
        }
    }

    public static h q(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3) {
        boolean z2 = false;
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        if (i2 >= 0) {
            z2 = true;
        }
        if (z2) {
            return new b(charSequence, i, i2, new h(cArr, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    public static h r(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3) {
        boolean z2 = false;
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        if (i2 >= 0) {
            z2 = true;
        }
        if (z2) {
            return new b(charSequence, i, i2, new i(f.c(strArr), z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    public static final boolean s(String str, int i, String str2, int i2, int i3, boolean z) {
        if (str == null) {
            i.f("$this$regionMatches");
            throw null;
        } else if (str2 != null) {
            return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
        } else {
            i.f("other");
            throw null;
        }
    }

    public static final boolean t(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        if (charSequence == null) {
            i.f("$this$regionMatchesImpl");
            throw null;
        } else if (charSequence2 == null) {
            i.f("other");
            throw null;
        } else if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        } else {
            for (int i4 = 0; i4 < i3; i4++) {
                if (!p0.a.a.a.u0.m.o1.c.z(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                    return false;
                }
            }
            return true;
        }
    }

    public static final String u(String str, CharSequence charSequence) {
        if (str == null) {
            i.f("$this$removePrefix");
            throw null;
        } else if (!C(str, (String) charSequence, false)) {
            return str;
        } else {
            String substring = str.substring(charSequence.length());
            i.b(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
    }

    public static String v(String str, char c, char c2, boolean z, int i) {
        boolean z2 = (i & 4) != 0 ? false : z;
        if (str == null) {
            i.f("$this$replace");
            throw null;
        } else if (!z2) {
            String replace = str.replace(c, c2);
            i.b(replace, "(this as java.lang.Strin…replace(oldChar, newChar)");
            return replace;
        } else {
            return q.f(q.g(q(str, new char[]{c}, 0, z2, 0, 2), new k(str)), String.valueOf(c2), null, null, 0, null, null, 62);
        }
    }

    public static String w(String str, String str2, String str3, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if (str != null) {
            return q.f(A(str, new String[]{str2}, z, 0, 4), str3, null, null, 0, null, null, 62);
        }
        i.f("$this$replace");
        throw null;
    }

    public static final List<String> x(CharSequence charSequence, String str, boolean z, int i) {
        boolean z2 = true;
        int i2 = 0;
        if (i >= 0) {
            int h = h(charSequence, str, 0, z);
            if (h == -1 || i == 1) {
                return o0.k.a.a.c2(charSequence.toString());
            }
            if (i <= 0) {
                z2 = false;
            }
            int i3 = 10;
            if (z2 && i <= 10) {
                i3 = i;
            }
            ArrayList arrayList = new ArrayList(i3);
            do {
                arrayList.add(charSequence.subSequence(i2, h).toString());
                i2 = str.length() + h;
                if (z2 && arrayList.size() == i - 1) {
                    break;
                }
                h = h(charSequence, str, i2, z);
            } while (h != -1);
            arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
            return arrayList;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
    }

    public static List y(CharSequence charSequence, char[] cArr, boolean z, int i, int i2) {
        boolean z2 = (i2 & 2) != 0 ? false : z;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        if (charSequence == null) {
            i.f("$this$split");
            throw null;
        } else if (cArr.length == 1) {
            return x(charSequence, String.valueOf(cArr[0]), z2, i3);
        } else {
            Iterable a = q.a(q(charSequence, cArr, 0, z2, i3, 2));
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(a, 10));
            Iterator it = ((q.a) a).iterator();
            while (it.hasNext()) {
                arrayList.add(D(charSequence, (c) it.next()));
            }
            return arrayList;
        }
    }

    public static List z(CharSequence charSequence, String[] strArr, boolean z, int i, int i2) {
        boolean z2 = false;
        boolean z3 = (i2 & 2) != 0 ? false : z;
        int i3 = (i2 & 4) != 0 ? 0 : i;
        if (charSequence != null) {
            if (strArr.length == 1) {
                String str = strArr[0];
                if (str.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    return x(charSequence, str, z3, i3);
                }
            }
            Iterable a = q.a(r(charSequence, strArr, 0, z3, i3, 2));
            ArrayList arrayList = new ArrayList(o0.k.a.a.A(a, 10));
            Iterator it = ((q.a) a).iterator();
            while (it.hasNext()) {
                arrayList.add(D(charSequence, (c) it.next()));
            }
            return arrayList;
        }
        i.f("$this$split");
        throw null;
    }
}
