package a1.l0;

import a1.g0;
import a1.h0;
import a1.i0;
import a1.v;
import a1.w;
import b1.f;
import b1.j;
import b1.q;
import b1.z;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import o0.k.a.a;
import p0.d0.d;
import p0.d0.g;
import p0.z.c.i;

public final class c {
    public static final byte[] a;
    public static final v b = v.g.c(new String[0]);
    public static final h0 c;
    public static final q d;
    public static final TimeZone e;
    public static final d f = new d("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    static {
        int i;
        int i2 = 0;
        byte[] bArr = new byte[0];
        a = bArr;
        f fVar = new f();
        fVar.j0(bArr);
        long j = (long) 0;
        c = new i0(fVar, null, j);
        c(j, j, j);
        q.a aVar = q.h;
        j.a aVar2 = j.j;
        int i3 = 1;
        j[] jVarArr = {aVar2.b("efbbbf"), aVar2.b("feff"), aVar2.b("fffe"), aVar2.b("0000ffff"), aVar2.b("ffff0000")};
        List<? extends j> Z2 = a.Z2(jVarArr);
        a.N2(Z2);
        ArrayList arrayList = new ArrayList(5);
        for (int i4 = 0; i4 < 5; i4++) {
            j jVar = jVarArr[i4];
            arrayList.add(-1);
        }
        Object[] array = arrayList.toArray(new Integer[0]);
        if (array != null) {
            Integer[] numArr = (Integer[]) array;
            List<Integer> F = p0.v.f.F((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int i5 = 0;
            int i6 = 0;
            while (i5 < 5) {
                j jVar2 = jVarArr[i5];
                int i7 = i6 + 1;
                ArrayList arrayList2 = (ArrayList) Z2;
                int size = arrayList2.size();
                int size2 = arrayList2.size();
                if (size < 0) {
                    throw new IllegalArgumentException("fromIndex (" + 0 + ") is greater than toIndex (" + size + ").");
                } else if (size <= size2) {
                    int i8 = size - 1;
                    int i9 = 0;
                    while (true) {
                        if (i9 > i8) {
                            i = -(i9 + 1);
                            break;
                        }
                        i = (i9 + i8) >>> i3;
                        int B = a.B((Comparable) arrayList2.get(i), jVar2);
                        if (B >= 0) {
                            if (B <= 0) {
                                break;
                            }
                            i8 = i - 1;
                        } else {
                            i9 = i + 1;
                        }
                        i3 = 1;
                    }
                    F.set(i, Integer.valueOf(i6));
                    i5++;
                    i6 = i7;
                    i3 = 1;
                } else {
                    throw new IndexOutOfBoundsException("toIndex (" + size + ") is greater than size (" + size2 + ").");
                }
            }
            ArrayList arrayList3 = (ArrayList) Z2;
            if (((j) arrayList3.get(0)).m() > 0) {
                int i10 = 0;
                while (i10 < arrayList3.size()) {
                    j jVar3 = (j) arrayList3.get(i10);
                    int i11 = i10 + 1;
                    int i12 = i11;
                    while (i12 < arrayList3.size()) {
                        j jVar4 = (j) arrayList3.get(i12);
                        if (!jVar4.w(jVar3)) {
                            continue;
                            break;
                        }
                        if (!(jVar4.m() != jVar3.m())) {
                            throw new IllegalArgumentException(("duplicate option: " + jVar4).toString());
                        } else if (F.get(i12).intValue() > F.get(i10).intValue()) {
                            arrayList3.remove(i12);
                            F.remove(i12);
                        } else {
                            i12++;
                        }
                    }
                    i10 = i11;
                }
                f fVar2 = new f();
                aVar.a(0, fVar2, 0, Z2, 0, arrayList3.size(), F);
                int[] iArr = new int[((int) aVar.b(fVar2))];
                while (!fVar2.x()) {
                    iArr[i2] = fVar2.readInt();
                    i2++;
                }
                Object[] copyOf = Arrays.copyOf(jVarArr, 5);
                i.b(copyOf, "java.util.Arrays.copyOf(this, size)");
                d = new q((j[]) copyOf, iArr, null);
                TimeZone timeZone = TimeZone.getTimeZone("GMT");
                if (timeZone != null) {
                    e = timeZone;
                    return;
                }
                i.e();
                throw null;
            }
            throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
        }
        throw new p0.q("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final boolean a(w wVar, w wVar2) {
        if (wVar == null) {
            i.f("$this$canReuseConnectionFor");
            throw null;
        } else if (wVar2 != null) {
            return i.a(wVar.e, wVar2.e) && wVar.f == wVar2.f && i.a(wVar.b, wVar2.b);
        } else {
            i.f("other");
            throw null;
        }
    }

    public static final int b(String str, long j, TimeUnit timeUnit) {
        boolean z = false;
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i >= 0) {
            long millis = timeUnit.toMillis(j);
            if (millis <= ((long) Integer.MAX_VALUE)) {
                if (millis != 0 || i <= 0) {
                    z = true;
                }
                if (z) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(o0.b.a.a.a.h(str, " too small.").toString());
            }
            throw new IllegalArgumentException(o0.b.a.a.a.h(str, " too large.").toString());
        }
        throw new IllegalStateException(o0.b.a.a.a.h(str, " < 0").toString());
    }

    public static final void c(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        } else {
            i.f("$this$closeQuietly");
            throw null;
        }
    }

    public static final void e(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                throw e2;
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused) {
            }
        } else {
            i.f("$this$closeQuietly");
            throw null;
        }
    }

    public static final int f(String str, char c2, int i, int i2) {
        if (str != null) {
            while (i < i2) {
                if (str.charAt(i) == c2) {
                    return i;
                }
                i++;
            }
            return i2;
        }
        i.f("$this$delimiterOffset");
        throw null;
    }

    public static final int g(String str, String str2, int i, int i2) {
        if (str != null) {
            while (i < i2) {
                if (g.b(str2, str.charAt(i), false, 2)) {
                    return i;
                }
                i++;
            }
            return i2;
        }
        i.f("$this$delimiterOffset");
        throw null;
    }

    public static final boolean h(z zVar, int i, TimeUnit timeUnit) {
        if (timeUnit != null) {
            try {
                return t(zVar, i, timeUnit);
            } catch (IOException unused) {
                return false;
            }
        } else {
            i.f("timeUnit");
            throw null;
        }
    }

    public static final String i(String str, Object... objArr) {
        if (str != null) {
            Locale locale = Locale.US;
            i.b(locale, "Locale.US");
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
            i.b(format, "java.lang.String.format(locale, format, *args)");
            return format;
        }
        i.f("format");
        throw null;
    }

    public static final boolean j(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        if (strArr != null) {
            if (!(strArr.length == 0) && strArr2 != null) {
                if (!(strArr2.length == 0)) {
                    for (String str : strArr) {
                        for (String str2 : strArr2) {
                            if (comparator.compare(str, str2) == 0) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        i.f("$this$hasIntersection");
        throw null;
    }

    public static final long k(g0 g0Var) {
        String f2 = g0Var.l.f("Content-Length");
        if (f2 == null) {
            return -1;
        }
        try {
            return Long.parseLong(f2);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @SafeVarargs
    public static final <T> List<T> l(T... tArr) {
        if (tArr != null) {
            Object[] objArr = (Object[]) tArr.clone();
            List<T> unmodifiableList = Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, objArr.length)));
            i.b(unmodifiableList, "Collections.unmodifiable…sList(*elements.clone()))");
            return unmodifiableList;
        }
        i.f("elements");
        throw null;
    }

    public static final int m(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    public static final int n(String str, int i, int i2) {
        if (str != null) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i;
                }
                i++;
            }
            return i2;
        }
        i.f("$this$indexOfFirstNonAsciiWhitespace");
        throw null;
    }

    public static final int o(String str, int i, int i2) {
        if (str != null) {
            int i3 = i2 - 1;
            if (i3 >= i) {
                while (true) {
                    char charAt = str.charAt(i3);
                    if (charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ') {
                        if (i3 == i) {
                            break;
                        }
                        i3--;
                    } else {
                        return i3 + 1;
                    }
                }
            }
            return i;
        }
        i.f("$this$indexOfLastNonAsciiWhitespace");
        throw null;
    }

    public static final String[] p(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        if (strArr2 != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                int length = strArr2.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    } else if (comparator.compare(str, strArr2[i]) == 0) {
                        arrayList.add(str);
                        break;
                    } else {
                        i++;
                    }
                }
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new p0.q("null cannot be cast to non-null type kotlin.Array<T>");
        }
        i.f("other");
        throw null;
    }

    public static final int q(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        char c3 = 'a';
        if ('a' > c2 || 'f' < c2) {
            c3 = 'A';
            if ('A' > c2 || 'F' < c2) {
                return -1;
            }
        }
        return (c2 - c3) + 10;
    }

    public static final Charset r(b1.i iVar, Charset charset) {
        String str;
        Charset charset2;
        Charset charset3;
        if (iVar == null) {
            i.f("$this$readBomAsCharset");
            throw null;
        } else if (charset != null) {
            int T = iVar.T(d);
            if (T == -1) {
                return charset;
            }
            if (T == 0) {
                charset2 = StandardCharsets.UTF_8;
                str = "UTF_8";
            } else if (T == 1) {
                charset2 = StandardCharsets.UTF_16BE;
                str = "UTF_16BE";
            } else if (T != 2) {
                if (T == 3) {
                    p0.d0.a aVar = p0.d0.a.d;
                    charset3 = p0.d0.a.c;
                    if (charset3 == null) {
                        charset3 = Charset.forName("UTF-32BE");
                        i.b(charset3, "Charset.forName(\"UTF-32BE\")");
                        p0.d0.a.c = charset3;
                    }
                } else if (T == 4) {
                    p0.d0.a aVar2 = p0.d0.a.d;
                    charset3 = p0.d0.a.b;
                    if (charset3 == null) {
                        charset3 = Charset.forName("UTF-32LE");
                        i.b(charset3, "Charset.forName(\"UTF-32LE\")");
                        p0.d0.a.b = charset3;
                    }
                } else {
                    throw new AssertionError();
                }
                return charset3;
            } else {
                charset2 = StandardCharsets.UTF_16LE;
                str = "UTF_16LE";
            }
            i.b(charset2, str);
            return charset2;
        } else {
            i.f("default");
            throw null;
        }
    }

    public static final int s(b1.i iVar) {
        if (iVar != null) {
            return (iVar.readByte() & 255) | ((iVar.readByte() & 255) << 16) | ((iVar.readByte() & 255) << 8);
        }
        i.f("$this$readMedium");
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004b, code lost:
        if (r5 == androidx.recyclerview.widget.RecyclerView.FOREVER_NS) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0064, code lost:
        if (r5 != androidx.recyclerview.widget.RecyclerView.FOREVER_NS) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0066, code lost:
        r11.d().a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006e, code lost:
        r11.d().d(r0 + r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0076, code lost:
        return r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean t(b1.z r11, int r12, java.util.concurrent.TimeUnit r13) {
        /*
        // Method dump skipped, instructions count: 126
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.c.t(b1.z, int, java.util.concurrent.TimeUnit):boolean");
    }

    public static final v u(List<a1.l0.i.c> list) {
        ArrayList arrayList = new ArrayList(20);
        for (a1.l0.i.c cVar : list) {
            j jVar = cVar.b;
            j jVar2 = cVar.c;
            String y = jVar.y();
            String y2 = jVar2.y();
            arrayList.add(y);
            arrayList.add(g.J(y2).toString());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new v((String[]) array, null);
        }
        throw new p0.q("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String v(a1.w r5, boolean r6) {
        /*
        // Method dump skipped, instructions count: 122
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.l0.c.v(a1.w, boolean):java.lang.String");
    }

    public static final <T> List<T> w(List<? extends T> list) {
        if (list != null) {
            List<T> unmodifiableList = Collections.unmodifiableList(p0.v.f.Z(list));
            i.b(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
            return unmodifiableList;
        }
        i.f("$this$toImmutableList");
        throw null;
    }

    public static final int x(String str, int i) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > ((long) Integer.MAX_VALUE)) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public static final String y(String str, int i, int i2) {
        if (str != null) {
            int n = n(str, i, i2);
            String substring = str.substring(n, o(str, n, i2));
            i.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        i.f("$this$trimSubstring");
        throw null;
    }
}
