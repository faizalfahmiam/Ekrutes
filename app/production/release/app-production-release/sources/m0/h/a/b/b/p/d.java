package m0.h.a.b.b.p;

import android.annotation.TargetApi;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import m0.b.a.a.a;
import m0.g.a.a.c;
import m0.h.a.b.b.i;
import m0.h.a.b.b.q.b;
import m0.h.a.b.e.e.a7;
import m0.h.a.b.e.e.c3;
import m0.h.a.b.e.e.f6;
import m0.h.a.b.e.e.g3;
import m0.h.a.b.e.e.g4;
import m0.h.a.b.e.e.h4;
import m0.h.a.b.e.e.j4;
import m0.h.a.b.e.e.l2;
import m0.h.a.b.e.e.l3;
import m0.h.a.b.e.e.n2;
import m0.h.a.b.e.e.n4;
import m0.h.a.b.e.e.o4;
import m0.h.a.b.e.e.p2;
import m0.h.a.b.e.e.q6;
import m0.h.a.b.e.e.s6;
import m0.h.a.b.e.e.t1;
import m0.h.a.b.e.e.t5;
import m0.h.a.b.f.b.ga;
import m0.h.a.b.f.b.w3;
import m0.h.a.b.h.e0;
import m0.h.a.b.h.f0;
import m0.h.a.b.h.h;
import m0.h.a.b.h.j;
import m0.h.a.b.h.k;
import m0.h.a.b.h.l;
import m0.h.a.b.h.m;

public final class d {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Context d;
    public static Boolean e;
    public static ga f;

    public static String A(String str, String[] strArr, String[] strArr2) {
        int min = Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < min; i++) {
            String str2 = strArr[i];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i];
            }
        }
        return null;
    }

    public static Set<String> B(SQLiteDatabase sQLiteDatabase, String str) {
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder(a.b(str, 22));
        sb.append("SELECT * FROM ");
        sb.append(str);
        sb.append(" LIMIT 0");
        Cursor rawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
        try {
            Collections.addAll(hashSet, rawQuery.getColumnNames());
            return hashSet;
        } finally {
            rawQuery.close();
        }
    }

    public static void C(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) {
        if (!S(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !S(b4) && !S(b5)) {
                int i2 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw n4.e();
    }

    public static void D(byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (S(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || S(b4)))) {
            throw n4.e();
        }
        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
    }

    public static void E(byte b2, byte b3, char[] cArr, int i) {
        if (b2 < -62 || S(b3)) {
            throw n4.e();
        }
        cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
    }

    public static void F(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01e3, code lost:
        if (((java.lang.Boolean) r4).booleanValue() == false) goto L_0x0244;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01f1, code lost:
        if (((java.lang.Integer) r4).intValue() == 0) goto L_0x0244;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0202, code lost:
        if (((java.lang.Float) r4).floatValue() == 0.0f) goto L_0x0244;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0214, code lost:
        if (((java.lang.Double) r4).doubleValue() == 0.0d) goto L_0x0244;
     */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x024a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void G(m0.h.a.b.e.e.o5 r13, java.lang.StringBuilder r14, int r15) {
        /*
        // Method dump skipped, instructions count: 679
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.b.p.d.G(m0.h.a.b.e.e.o5, java.lang.StringBuilder, int):void");
    }

    public static void H(w3 w3Var, SQLiteDatabase sQLiteDatabase) {
        if (w3Var != null) {
            File file = new File(sQLiteDatabase.getPath());
            if (!file.setReadable(false, false)) {
                w3Var.i.a("Failed to turn off database read permission");
            }
            if (!file.setWritable(false, false)) {
                w3Var.i.a("Failed to turn off database write permission");
            }
            if (!file.setReadable(true, true)) {
                w3Var.i.a("Failed to turn on database read permission for owner");
            }
            if (!file.setWritable(true, true)) {
                w3Var.i.a("Failed to turn on database write permission for owner");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }

    public static void I(w3 w3Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) {
        boolean z;
        if (w3Var != null) {
            Cursor cursor = null;
            try {
                cursor = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                z = cursor.moveToFirst();
                cursor.close();
            } catch (SQLiteException e2) {
                w3Var.i.c("Error querying for table", str, e2);
                if (cursor != null) {
                    cursor.close();
                }
                z = false;
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            if (!z) {
                sQLiteDatabase.execSQL(str2);
            }
            try {
                Set<String> B = B(sQLiteDatabase, str);
                String[] split = str3.split(",");
                for (String str4 : split) {
                    if (!((HashSet) B).remove(str4)) {
                        StringBuilder sb = new StringBuilder(str.length() + 35 + String.valueOf(str4).length());
                        sb.append("Table ");
                        sb.append(str);
                        sb.append(" is missing required column: ");
                        sb.append(str4);
                        throw new SQLiteException(sb.toString());
                    }
                }
                if (strArr != null) {
                    for (int i = 0; i < strArr.length; i += 2) {
                        if (!((HashSet) B).remove(strArr[i])) {
                            sQLiteDatabase.execSQL(strArr[i + 1]);
                        }
                    }
                }
                if (!((HashSet) B).isEmpty()) {
                    w3Var.i.c("Table has extra columns. table, columns", str, TextUtils.join(", ", B));
                }
            } catch (SQLiteException e3) {
                w3Var.f.b("Failed to verify columns on table that was just created", str);
                throw e3;
            }
        } else {
            throw new IllegalArgumentException("Monitor must not be null");
        }
    }

    public static void J(h<?> hVar, l lVar) {
        Executor executor = j.b;
        hVar.d(executor, lVar);
        hVar.c(executor, lVar);
        hVar.a(executor, lVar);
    }

    public static final void K(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                K(sb, i, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                K(sb, i, str, entry);
            }
        } else {
            sb.append('\n');
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(' ');
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                g3 g3Var = g3.g;
                sb.append(y(new l3(((String) obj).getBytes(j4.a))));
                sb.append('\"');
            } else if (obj instanceof g3) {
                sb.append(": \"");
                sb.append(y((g3) obj));
                sb.append('\"');
            } else if (obj instanceof g4) {
                sb.append(" {");
                G((g4) obj, sb, i + 2);
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                int i4 = i + 2;
                K(sb, i4, "key", entry2.getKey());
                K(sb, i4, "value", entry2.getValue());
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj.toString());
            }
        }
    }

    public static boolean L(byte b2) {
        return b2 >= 0;
    }

    public static int M(byte[] bArr, int i, c3 c3Var) {
        int i2 = i + 1;
        long j = (long) bArr[i];
        if (j >= 0) {
            c3Var.b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & Byte.MAX_VALUE)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & Byte.MAX_VALUE)) << i4;
            b2 = b3;
            i3 = i5;
        }
        c3Var.b = j2;
        return i3;
    }

    public static long N(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static <TResult> TResult O(h<TResult> hVar) {
        if (hVar.m()) {
            return hVar.i();
        }
        if (hVar.k()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(hVar.h());
    }

    public static int P(byte[] bArr, int i, c3 c3Var) {
        int t = t(bArr, i, c3Var);
        int i2 = c3Var.a;
        if (i2 < 0) {
            throw n4.b();
        } else if (i2 == 0) {
            c3Var.c = BuildConfig.FLAVOR;
            return t;
        } else {
            c3Var.c = new String(bArr, t, i2, j4.a);
            return t + i2;
        }
    }

    public static int Q(byte[] bArr, int i, c3 c3Var) {
        int t = t(bArr, i, c3Var);
        int i2 = c3Var.a;
        if (i2 < 0) {
            throw n4.b();
        } else if (i2 == 0) {
            c3Var.c = BuildConfig.FLAVOR;
            return t;
        } else {
            c3Var.c = a7.a.c(bArr, t, i2);
            return t + i2;
        }
    }

    public static int R(byte[] bArr, int i, c3 c3Var) {
        int t = t(bArr, i, c3Var);
        int i2 = c3Var.a;
        if (i2 < 0) {
            throw n4.b();
        } else if (i2 > bArr.length - t) {
            throw n4.a();
        } else if (i2 == 0) {
            c3Var.c = g3.g;
            return t;
        } else {
            c3Var.c = g3.j(bArr, t, i2);
            return t + i2;
        }
    }

    public static boolean S(byte b2) {
        return b2 > -65;
    }

    public static <TResult> TResult a(h<TResult> hVar) {
        c.g("Must not be called on the main application thread");
        c.i(hVar, "Task must not be null");
        if (hVar.l()) {
            return (TResult) O(hVar);
        }
        k kVar = new k(null);
        J(hVar, kVar);
        kVar.a.await();
        return (TResult) O(hVar);
    }

    public static <TResult> TResult b(h<TResult> hVar, long j, TimeUnit timeUnit) {
        c.g("Must not be called on the main application thread");
        c.i(hVar, "Task must not be null");
        c.i(timeUnit, "TimeUnit must not be null");
        if (hVar.l()) {
            return (TResult) O(hVar);
        }
        k kVar = new k(null);
        J(hVar, kVar);
        if (kVar.a.await(j, timeUnit)) {
            return (TResult) O(hVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static <TResult> h<TResult> c(Executor executor, Callable<TResult> callable) {
        c.i(executor, "Executor must not be null");
        c.i(callable, "Callback must not be null");
        e0 e0Var = new e0();
        executor.execute(new f0(e0Var, callable));
        return e0Var;
    }

    public static <TResult> h<TResult> d(TResult tresult) {
        e0 e0Var = new e0();
        e0Var.p(tresult);
        return e0Var;
    }

    public static boolean e() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean f(Context context, int i) {
        if (!j(context, i, "com.google.android.gms")) {
            return false;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.gms", 64);
            m0.h.a.b.b.j a2 = m0.h.a.b.b.j.a(context);
            Objects.requireNonNull(a2);
            if (packageInfo == null) {
                return false;
            }
            if (!m0.h.a.b.b.j.d(packageInfo, false)) {
                if (!m0.h.a.b.b.j.d(packageInfo, true)) {
                    return false;
                }
                if (!i.a(a2.a)) {
                    Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            if (Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            }
            return false;
        }
    }

    public static synchronized boolean g(Context context) {
        Boolean bool;
        Boolean bool2;
        synchronized (d.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = d;
            if (context2 != null && (bool2 = e) != null && context2 == applicationContext) {
                return bool2.booleanValue();
            }
            e = null;
            if (e()) {
                bool = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    e = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    bool = Boolean.FALSE;
                }
                d = applicationContext;
                return e.booleanValue();
            }
            e = bool;
            d = applicationContext;
            return e.booleanValue();
        }
    }

    @TargetApi(20)
    public static boolean h(Context context) {
        if (a == null) {
            a = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return a.booleanValue();
    }

    @TargetApi(26)
    public static boolean i(Context context) {
        if (h(context)) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (b == null) {
                    b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
                }
                if (!b.booleanValue() || e()) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @TargetApi(19)
    public static boolean j(Context context, int i, String str) {
        m0.h.a.b.b.q.a a2 = b.a(context);
        Objects.requireNonNull(a2);
        try {
            ((AppOpsManager) a2.a.getSystemService("appops")).checkPackage(i, str);
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static h<Void> k(Collection<? extends h<?>> collection) {
        if (collection.isEmpty()) {
            return d(null);
        }
        Iterator<? extends h<?>> it = collection.iterator();
        while (it.hasNext()) {
            Objects.requireNonNull((h) it.next(), "null tasks are not accepted");
        }
        e0 e0Var = new e0();
        m mVar = new m(collection.size(), e0Var);
        Iterator<? extends h<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            J((h) it2.next(), mVar);
        }
        return e0Var;
    }

    public static int l(int i, byte[] bArr, int i2, int i3, c3 c3Var) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                return M(bArr, i2, c3Var);
            }
            if (i4 == 1) {
                return i2 + 8;
            }
            if (i4 == 2) {
                return t(bArr, i2, c3Var) + c3Var.a;
            }
            if (i4 == 3) {
                int i5 = (i & -8) | 4;
                int i6 = 0;
                while (i2 < i3) {
                    i2 = t(bArr, i2, c3Var);
                    i6 = c3Var.a;
                    if (i6 == i5) {
                        break;
                    }
                    i2 = l(i6, bArr, i2, i3, c3Var);
                }
                if (i2 <= i3 && i6 == i5) {
                    return i2;
                }
                throw n4.d();
            } else if (i4 == 5) {
                return i2 + 4;
            } else {
                throw n4.c();
            }
        } else {
            throw n4.c();
        }
    }

    public static int m(int i, byte[] bArr, int i2, int i3, o4<?> o4Var, c3 c3Var) {
        h4 h4Var = (h4) o4Var;
        int t = t(bArr, i2, c3Var);
        while (true) {
            h4Var.i(c3Var.a);
            if (t >= i3) {
                break;
            }
            int t2 = t(bArr, t, c3Var);
            if (i != c3Var.a) {
                break;
            }
            t = t(bArr, t2, c3Var);
        }
        return t;
    }

    public static int n(int i, byte[] bArr, int i2, int i3, s6 s6Var, c3 c3Var) {
        if ((i >>> 3) != 0) {
            int i4 = i & 7;
            if (i4 == 0) {
                int M = M(bArr, i2, c3Var);
                s6Var.a(i, Long.valueOf(c3Var.b));
                return M;
            } else if (i4 == 1) {
                s6Var.a(i, Long.valueOf(N(bArr, i2)));
                return i2 + 8;
            } else if (i4 == 2) {
                int t = t(bArr, i2, c3Var);
                int i5 = c3Var.a;
                if (i5 < 0) {
                    throw n4.b();
                } else if (i5 <= bArr.length - t) {
                    s6Var.a(i, i5 == 0 ? g3.g : g3.j(bArr, t, i5));
                    return t + i5;
                } else {
                    throw n4.a();
                }
            } else if (i4 == 3) {
                s6 c2 = s6.c();
                int i6 = (i & -8) | 4;
                int i7 = 0;
                while (true) {
                    if (i2 >= i3) {
                        break;
                    }
                    int t2 = t(bArr, i2, c3Var);
                    int i8 = c3Var.a;
                    i7 = i8;
                    if (i8 == i6) {
                        i2 = t2;
                        break;
                    }
                    int n = n(i7, bArr, t2, i3, c2, c3Var);
                    i7 = i8;
                    i2 = n;
                }
                if (i2 > i3 || i7 != i6) {
                    throw n4.d();
                }
                s6Var.a(i, c2);
                return i2;
            } else if (i4 == 5) {
                s6Var.a(i, Integer.valueOf(s(bArr, i2)));
                return i2 + 4;
            } else {
                throw n4.c();
            }
        } else {
            throw n4.c();
        }
    }

    public static int o(int i, byte[] bArr, int i2, c3 c3Var) {
        int i3;
        int i4;
        int i5 = i & 127;
        int i6 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            i3 = b2 << 7;
        } else {
            int i7 = i5 | ((b2 & Byte.MAX_VALUE) << 7);
            int i8 = i6 + 1;
            byte b3 = bArr[i6];
            if (b3 >= 0) {
                i4 = b3 << 14;
            } else {
                i5 = i7 | ((b3 & Byte.MAX_VALUE) << 14);
                i6 = i8 + 1;
                byte b4 = bArr[i8];
                if (b4 >= 0) {
                    i3 = b4 << 21;
                } else {
                    i7 = i5 | ((b4 & Byte.MAX_VALUE) << 21);
                    i8 = i6 + 1;
                    byte b5 = bArr[i6];
                    if (b5 >= 0) {
                        i4 = b5 << 28;
                    } else {
                        int i9 = i7 | ((b5 & Byte.MAX_VALUE) << 28);
                        while (true) {
                            int i10 = i8 + 1;
                            if (bArr[i8] >= 0) {
                                c3Var.a = i9;
                                return i10;
                            }
                            i8 = i10;
                        }
                    }
                }
            }
            c3Var.a = i7 | i4;
            return i8;
        }
        c3Var.a = i5 | i3;
        return i6;
    }

    public static int p(f6<?> f6Var, int i, byte[] bArr, int i2, int i3, o4<?> o4Var, c3 c3Var) {
        int r = r(f6Var, bArr, i2, i3, c3Var);
        while (true) {
            o4Var.add(c3Var.c);
            if (r >= i3) {
                break;
            }
            int t = t(bArr, r, c3Var);
            if (i != c3Var.a) {
                break;
            }
            r = r(f6Var, bArr, t, i3, c3Var);
        }
        return r;
    }

    public static int q(f6 f6Var, byte[] bArr, int i, int i2, int i3, c3 c3Var) {
        t5 t5Var = (t5) f6Var;
        Object b2 = t5Var.k.b(t5Var.e);
        int m = t5Var.m(b2, bArr, i, i2, i3, c3Var);
        t5Var.e(b2);
        c3Var.c = b2;
        return m;
    }

    public static int r(f6 f6Var, byte[] bArr, int i, int i2, c3 c3Var) {
        int i3 = i + 1;
        byte b2 = bArr[i];
        byte b3 = b2;
        if (b2 < 0) {
            i3 = o(b2, bArr, i3, c3Var);
            b3 = c3Var.a;
        }
        if (b3 < 0 || b3 > i2 - i3) {
            throw n4.a();
        }
        Object a2 = f6Var.a();
        int i4 = (b3 == 1 ? 1 : 0) + i3;
        f6Var.i(a2, bArr, i3, i4, c3Var);
        f6Var.e(a2);
        c3Var.c = a2;
        return i4;
    }

    public static int s(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static int t(byte[] bArr, int i, c3 c3Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return o(b2, bArr, i2, c3Var);
        }
        c3Var.a = b2;
        return i2;
    }

    public static int u(byte[] bArr, int i, o4<?> o4Var, c3 c3Var) {
        h4 h4Var = (h4) o4Var;
        int t = t(bArr, i, c3Var);
        int i2 = c3Var.a + t;
        while (t < i2) {
            t = t(bArr, t, c3Var);
            h4Var.i(c3Var.a);
        }
        if (t == i2) {
            return t;
        }
        throw n4.a();
    }

    public static <T> l2<T> v(l2<T> l2Var) {
        return ((l2Var instanceof p2) || (l2Var instanceof n2)) ? l2Var : l2Var instanceof Serializable ? new n2(l2Var) : new p2(l2Var);
    }

    public static <T> T w(Bundle bundle, String str, Class<T> cls, T t) {
        T t2 = (T) bundle.get(str);
        if (t2 == null) {
            return t;
        }
        if (cls.isAssignableFrom(t2.getClass())) {
            return t2;
        }
        throw new IllegalStateException(String.format("Invalid conditional user property field type. '%s' expected [%s] but was [%s]", str, cls.getCanonicalName(), t2.getClass().getCanonicalName()));
    }

    public static <V> V x(t1<V> t1Var) {
        long clearCallingIdentity;
        try {
            return t1Var.a();
        } catch (SecurityException unused) {
            clearCallingIdentity = Binder.clearCallingIdentity();
            V a2 = t1Var.a();
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return a2;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    public static String y(g3 g3Var) {
        String str;
        q6 q6Var = new q6(g3Var);
        StringBuilder sb = new StringBuilder(g3Var.g());
        for (int i = 0; i < q6Var.a.g(); i++) {
            int f2 = q6Var.a.f(i);
            if (f2 == 34) {
                str = "\\\"";
            } else if (f2 == 39) {
                str = "\\'";
            } else if (f2 != 92) {
                switch (f2) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (f2 < 32 || f2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((f2 >>> 6) & 3) + 48));
                            sb.append((char) (((f2 >>> 3) & 7) + 48));
                            f2 = (f2 & 7) + 48;
                        }
                        sb.append((char) f2);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static final String z(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }
}
