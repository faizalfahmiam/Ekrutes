package o0.h.b.h.e.k;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import o0.h.a.b.h.e0;
import o0.h.b.h.e.k.g;
import o0.h.b.h.e.l.b;
import o0.h.b.h.e.m.b;
import o0.h.b.h.e.m.f;
import o0.h.b.h.e.m.i;
import o0.h.b.h.e.m.v;
import o0.h.b.h.e.p.b;
import o0.h.b.h.e.q.b;

public class t {
    public static final Comparator<File> A = new d();
    public static final Pattern B = Pattern.compile("([\\d|A-Z|a-z]{12}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{4}\\-[\\d|A-Z|a-z]{12}).+");
    public static final Map<String, String> C = Collections.singletonMap("X-CRASHLYTICS-SEND-FLAGS", "1");
    public static final String[] D = {"SessionUser", "SessionApp", "SessionOS", "SessionDevice"};
    public static final FilenameFilter x = new a("BeginSession");
    public static final FilenameFilter y = new b();
    public static final Comparator<File> z = new c();
    public final Context a;
    public final m0 b;
    public final i0 c;
    public final z0 d;
    public final h e;
    public final o0.h.b.h.e.n.c f;
    public final r0 g;
    public final o0.h.b.h.e.o.h h;
    public final b i;
    public final b.AbstractC0100b j;
    public final j k;
    public final o0.h.b.h.e.l.b l;
    public final o0.h.b.h.e.q.a m;
    public final b.a n;
    public final o0.h.b.h.e.a o;
    public final o0.h.b.h.e.t.d p;
    public final String q;
    public final o0.h.b.h.e.i.a r;
    public final x0 s;
    public l0 t;
    public o0.h.a.b.h.i<Boolean> u = new o0.h.a.b.h.i<>();
    public o0.h.a.b.h.i<Boolean> v = new o0.h.a.b.h.i<>();
    public o0.h.a.b.h.i<Void> w = new o0.h.a.b.h.i<>();

    public class a extends h {
        public a(String str) {
            super(str);
        }

        @Override // o0.h.b.h.e.k.t.h
        public boolean accept(File file, String str) {
            return super.accept(file, str) && str.endsWith(".cls");
        }
    }

    public class b implements FilenameFilter {
        public boolean accept(File file, String str) {
            return str.length() == 39 && str.endsWith(".cls");
        }
    }

    public class c implements Comparator<File> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            return file2.getName().compareTo(file.getName());
        }
    }

    public class d implements Comparator<File> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    }

    public class e implements o0.h.a.b.h.g<Boolean, Void> {
        public final /* synthetic */ o0.h.a.b.h.h a;
        public final /* synthetic */ float b;

        public e(o0.h.a.b.h.h hVar, float f) {
            this.a = hVar;
            this.b = f;
        }

        /* Return type fixed from 'o0.h.a.b.h.h' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // o0.h.a.b.h.g
        public o0.h.a.b.h.h<Void> a(Boolean bool) {
            return t.this.e.c(new c0(this, bool));
        }
    }

    public static class f implements FilenameFilter {
        public f(a aVar) {
        }

        public boolean accept(File file, String str) {
            return !((b) t.y).accept(file, str) && t.B.matcher(str).matches();
        }
    }

    public interface g {
        void a(o0.h.b.h.e.p.c cVar);
    }

    public static class h implements FilenameFilter {
        public final String a;

        public h(String str) {
            this.a = str;
        }

        public boolean accept(File file, String str) {
            return str.contains(this.a) && !str.endsWith(".cls_temp");
        }
    }

    public static class i implements FilenameFilter {
        public boolean accept(File file, String str) {
            return ((b.a) o0.h.b.h.e.p.b.i).accept(file, str) || str.contains("SessionMissingBinaryImages");
        }
    }

    public static final class j implements b.AbstractC0088b {
        public final o0.h.b.h.e.o.h a;

        public j(o0.h.b.h.e.o.h hVar) {
            this.a = hVar;
        }

        public File a() {
            File file = new File(this.a.a(), "log-files");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
    }

    public final class k implements b.c {
        public k(a aVar) {
        }
    }

    public final class l implements b.a {
        public l(a aVar) {
        }
    }

    public static final class m implements Runnable {
        public final Context f;
        public final o0.h.b.h.e.q.c.c g;
        public final o0.h.b.h.e.q.b h;
        public final boolean i;

        public m(Context context, o0.h.b.h.e.q.c.c cVar, o0.h.b.h.e.q.b bVar, boolean z) {
            this.f = context;
            this.g = cVar;
            this.h = bVar;
            this.i = z;
        }

        public void run() {
            if (g.b(this.f)) {
                o0.h.b.h.e.b.a.b("Attempting to send crash report at time of crash...");
                this.h.a(this.g, this.i);
            }
        }
    }

    public static class n implements FilenameFilter {
        public final String a;

        public n(String str) {
            this.a = str;
        }

        public boolean accept(File file, String str) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append(".cls");
            return !str.equals(sb.toString()) && str.contains(this.a) && !str.endsWith(".cls_temp");
        }
    }

    public t(Context context, h hVar, o0.h.b.h.e.n.c cVar, r0 r0Var, m0 m0Var, o0.h.b.h.e.o.h hVar2, i0 i0Var, b bVar, o0.h.b.h.e.q.a aVar, b.AbstractC0100b bVar2, o0.h.b.h.e.a aVar2, o0.h.b.h.e.u.a aVar3, o0.h.b.h.e.i.a aVar4, o0.h.b.h.e.s.e eVar) {
        String str;
        new AtomicInteger(0);
        new AtomicBoolean(false);
        this.a = context;
        this.e = hVar;
        this.f = cVar;
        this.g = r0Var;
        this.b = m0Var;
        this.h = hVar2;
        this.c = i0Var;
        this.i = bVar;
        this.j = new d0(this);
        this.o = aVar2;
        if (!aVar3.b) {
            Context context2 = aVar3.a;
            int m2 = g.m(context2, "com.google.firebase.crashlytics.unity_version", "string");
            if (m2 != 0) {
                str = context2.getResources().getString(m2);
                o0.b.a.a.a.C("Unity Editor version is: ", str, o0.h.b.h.e.b.a);
            } else {
                str = null;
            }
            aVar3.c = str;
            aVar3.b = true;
        }
        String str2 = aVar3.c;
        this.q = str2 == null ? null : str2;
        this.r = aVar4;
        z0 z0Var = new z0();
        this.d = z0Var;
        j jVar = new j(hVar2);
        this.k = jVar;
        o0.h.b.h.e.l.b bVar3 = new o0.h.b.h.e.l.b(context, jVar);
        this.l = bVar3;
        this.m = new o0.h.b.h.e.q.a(new k(null));
        this.n = new l(null);
        o0.h.b.h.e.t.a aVar5 = new o0.h.b.h.e.t.a(1024, new o0.h.b.h.e.t.c(10));
        this.p = aVar5;
        File file = new File(new File(hVar2.a.getFilesDir(), ".com.google.firebase.crashlytics").getPath());
        j0 j0Var = new j0(context, r0Var, bVar, aVar5);
        o0.h.b.h.e.o.g gVar = new o0.h.b.h.e.o.g(file, eVar);
        o0.h.b.h.e.m.x.h hVar3 = o0.h.b.h.e.r.c.b;
        o0.h.a.a.j.n.b(context);
        o0.h.a.a.g c2 = o0.h.a.a.j.n.a().c(new o0.h.a.a.i.a(o0.h.b.h.e.r.c.c, o0.h.b.h.e.r.c.d));
        o0.h.a.a.b bVar4 = new o0.h.a.a.b("json");
        o0.h.a.a.e<v, byte[]> eVar2 = o0.h.b.h.e.r.c.e;
        this.s = new x0(j0Var, gVar, new o0.h.b.h.e.r.c(((o0.h.a.a.j.j) c2).a("FIREBASE_CRASHLYTICS_REPORT", v.class, bVar4, eVar2), eVar2), bVar3, z0Var);
    }

    public static o0.h.a.b.h.h a(t tVar) {
        boolean z2;
        o0.h.a.b.h.h hVar;
        Objects.requireNonNull(tVar);
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        ArrayList arrayList = new ArrayList();
        File[] q2 = tVar.q(l.a);
        for (File file : q2) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    z2 = true;
                } catch (ClassNotFoundException unused) {
                    z2 = false;
                }
                if (z2) {
                    bVar.b("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
                    hVar = o0.h.a.b.b.p.d.d(null);
                } else {
                    hVar = o0.h.a.b.b.p.d.c(new ScheduledThreadPoolExecutor(1), new w(tVar, parseLong));
                }
                arrayList.add(hVar);
            } catch (NumberFormatException unused2) {
                StringBuilder s2 = o0.b.a.a.a.s("Could not parse timestamp from file ");
                s2.append(file.getName());
                bVar.b(s2.toString());
            }
            file.delete();
        }
        return o0.h.a.b.b.p.d.k(arrayList);
    }

    public static void b(t tVar) {
        Integer num;
        Objects.requireNonNull(tVar);
        long i2 = i();
        new f(tVar.g);
        String str = f.b;
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        o0.b.a.a.a.C("Opening a new session with ID ", str, bVar);
        tVar.o.g(str);
        Locale locale = Locale.US;
        String format = String.format(locale, "Crashlytics Android SDK/%s", "17.1.0");
        tVar.x(str, "BeginSession", new q(tVar, str, format, i2));
        tVar.o.e(str, format, i2);
        r0 r0Var = tVar.g;
        String str2 = r0Var.c;
        b bVar2 = tVar.i;
        String str3 = bVar2.e;
        String str4 = bVar2.f;
        String b2 = r0Var.b();
        int i3 = o0.f(tVar.i.c).f;
        tVar.x(str, "SessionApp", new r(tVar, str2, str3, str4, b2, i3));
        tVar.o.d(str, str2, str3, str4, b2, i3, tVar.q);
        String str5 = Build.VERSION.RELEASE;
        String str6 = Build.VERSION.CODENAME;
        boolean s2 = g.s(tVar.a);
        tVar.x(str, "SessionOS", new s(tVar, str5, str6, s2));
        tVar.o.f(str, str5, str6, s2);
        Context context = tVar.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        g.b bVar3 = g.b.UNKNOWN;
        String str7 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str7)) {
            bVar.b("Architecture#getValue()::Build.CPU_ABI returned null or empty");
        } else {
            g.b bVar4 = g.b.p.get(str7.toLowerCase(locale));
            if (bVar4 != null) {
                bVar3 = bVar4;
            }
        }
        int ordinal = bVar3.ordinal();
        String str8 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long o2 = g.o();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean q2 = g.q(context);
        int j2 = g.j(context);
        String str9 = Build.MANUFACTURER;
        String str10 = Build.PRODUCT;
        tVar.x(str, "SessionDevice", new u(tVar, ordinal, str8, availableProcessors, o2, blockCount, q2, j2, str9, str10));
        tVar.o.c(str, ordinal, str8, availableProcessors, o2, blockCount, q2, j2, str9, str10);
        tVar.l.a(str);
        x0 x0Var = tVar.s;
        String str11 = BuildConfig.FLAVOR;
        String replaceAll = str.replaceAll("-", str11);
        x0Var.f = replaceAll;
        j0 j0Var = x0Var.a;
        Objects.requireNonNull(j0Var);
        Charset charset = v.a;
        b.C0091b bVar5 = new b.C0091b();
        bVar5.a = "17.1.0";
        String str12 = j0Var.c.a;
        Objects.requireNonNull(str12, "Null gmpAppId");
        bVar5.b = str12;
        String b3 = j0Var.b.b();
        Objects.requireNonNull(b3, "Null installationUuid");
        bVar5.d = b3;
        String str13 = j0Var.c.e;
        Objects.requireNonNull(str13, "Null buildVersion");
        bVar5.e = str13;
        String str14 = j0Var.c.f;
        Objects.requireNonNull(str14, "Null displayVersion");
        bVar5.f = str14;
        bVar5.c = 4;
        f.b bVar6 = new f.b();
        bVar6.b(false);
        bVar6.c = Long.valueOf(i2);
        Objects.requireNonNull(replaceAll, "Null identifier");
        bVar6.b = replaceAll;
        String str15 = j0.e;
        Objects.requireNonNull(str15, "Null generator");
        bVar6.a = str15;
        String str16 = j0Var.b.c;
        Objects.requireNonNull(str16, "Null identifier");
        String str17 = j0Var.c.e;
        Objects.requireNonNull(str17, "Null version");
        bVar6.f = new o0.h.b.h.e.m.g(str16, str17, j0Var.c.f, null, j0Var.b.b(), null);
        Integer num2 = 3;
        Objects.requireNonNull(str5, "Null version");
        Objects.requireNonNull(str6, "Null buildVersion");
        Boolean valueOf = Boolean.valueOf(g.s(j0Var.a));
        if (num2 == null) {
            str11 = " platform";
        }
        if (valueOf == null) {
            str11 = o0.b.a.a.a.h(str11, " jailbroken");
        }
        if (str11.isEmpty()) {
            bVar6.h = new o0.h.b.h.e.m.t(num2.intValue(), str5, str6, valueOf.booleanValue(), null);
            StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
            int i4 = 7;
            if (!TextUtils.isEmpty(str7) && (num = j0.f.get(str7.toLowerCase(locale))) != null) {
                i4 = num.intValue();
            }
            int availableProcessors2 = Runtime.getRuntime().availableProcessors();
            long o3 = g.o();
            long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
            boolean q3 = g.q(j0Var.a);
            int j3 = g.j(j0Var.a);
            i.b bVar7 = new i.b();
            bVar7.a = Integer.valueOf(i4);
            Objects.requireNonNull(str8, "Null model");
            bVar7.b = str8;
            bVar7.c = Integer.valueOf(availableProcessors2);
            bVar7.d = Long.valueOf(o3);
            bVar7.e = Long.valueOf(blockCount2);
            bVar7.f = Boolean.valueOf(q3);
            bVar7.g = Integer.valueOf(j3);
            Objects.requireNonNull(str9, "Null manufacturer");
            bVar7.h = str9;
            Objects.requireNonNull(str10, "Null modelClass");
            bVar7.i = str10;
            bVar6.i = bVar7.a();
            bVar6.k = 3;
            bVar5.g = bVar6.a();
            v a2 = bVar5.a();
            o0.h.b.h.e.o.g gVar = x0Var.b;
            Objects.requireNonNull(gVar);
            v.d h2 = a2.h();
            if (h2 == null) {
                bVar.b("Could not get session for report");
                return;
            }
            String g2 = h2.g();
            try {
                File h3 = gVar.h(g2);
                o0.h.b.h.e.o.g.i(h3);
                o0.h.b.h.e.o.g.l(new File(h3, "report"), o0.h.b.h.e.o.g.i.g(a2));
            } catch (IOException e2) {
                bVar.c("Could not persist report for session " + g2, e2);
            }
        } else {
            throw new IllegalStateException(o0.b.a.a.a.h("Missing required properties:", str11));
        }
    }

    public static void c(String str, File file) {
        Throwable th;
        FileOutputStream fileOutputStream;
        if (str != null) {
            o0.h.b.h.e.p.c cVar = null;
            try {
                fileOutputStream = new FileOutputStream(file, true);
                try {
                    cVar = o0.h.b.h.e.p.c.l(fileOutputStream);
                    o0.h.b.h.e.p.a aVar = o0.h.b.h.e.p.d.a;
                    o0.h.b.h.e.p.a a2 = o0.h.b.h.e.p.a.a(str);
                    cVar.x(7, 2);
                    int b2 = o0.h.b.h.e.p.c.b(2, a2);
                    cVar.v(o0.h.b.h.e.p.c.g(b2) + o0.h.b.h.e.p.c.h(5) + b2);
                    cVar.x(5, 2);
                    cVar.v(b2);
                    cVar.r(2, a2);
                    StringBuilder s2 = o0.b.a.a.a.s("Failed to flush to append to ");
                    s2.append(file.getPath());
                    g.g(cVar, s2.toString());
                    g.c(fileOutputStream, "Failed to close " + file.getPath());
                } catch (Throwable th2) {
                    th = th2;
                    StringBuilder s3 = o0.b.a.a.a.s("Failed to flush to append to ");
                    s3.append(file.getPath());
                    g.g(cVar, s3.toString());
                    g.c(fileOutputStream, "Failed to close " + file.getPath());
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
                StringBuilder s32 = o0.b.a.a.a.s("Failed to flush to append to ");
                s32.append(file.getPath());
                g.g(cVar, s32.toString());
                g.c(fileOutputStream, "Failed to close " + file.getPath());
                throw th;
            }
        }
    }

    public static void e(InputStream inputStream, o0.h.b.h.e.p.c cVar, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read < 0) {
                break;
            }
            i3 += read;
        }
        Objects.requireNonNull(cVar);
        int i4 = cVar.g;
        int i5 = cVar.h;
        int i6 = i4 - i5;
        if (i6 >= i2) {
            System.arraycopy(bArr, 0, cVar.f, i5, i2);
            cVar.h += i2;
            return;
        }
        System.arraycopy(bArr, 0, cVar.f, i5, i6);
        int i7 = i6 + 0;
        int i8 = i2 - i6;
        cVar.h = cVar.g;
        cVar.m();
        if (i8 <= cVar.g) {
            System.arraycopy(bArr, i7, cVar.f, 0, i8);
            cVar.h = i8;
            return;
        }
        cVar.i.write(bArr, i7, i8);
    }

    public static long i() {
        return new Date().getTime() / 1000;
    }

    public static String n(File file) {
        return file.getName().substring(0, 35);
    }

    public static void v(o0.h.b.h.e.p.c cVar, File[] fileArr, String str) {
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        Arrays.sort(fileArr, g.c);
        for (File file : fileArr) {
            try {
                bVar.b(String.format(Locale.US, "Found Non Fatal for session ID %s in %s ", str, file.getName()));
                y(cVar, file);
            } catch (Exception e2) {
                if (bVar.a(6)) {
                    Log.e("FirebaseCrashlytics", "Error writting non-fatal to session.", e2);
                }
            }
        }
    }

    public static void y(o0.h.b.h.e.p.c cVar, File file) {
        Throwable th;
        if (!file.exists()) {
            o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
            StringBuilder s2 = o0.b.a.a.a.s("Tried to include a file that doesn't exist: ");
            s2.append(file.getName());
            bVar.d(s2.toString());
            return;
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                e(fileInputStream2, cVar, (int) file.length());
                g.c(fileInputStream2, "Failed to close file input stream.");
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
                g.c(fileInputStream, "Failed to close file input stream.");
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            g.c(fileInputStream, "Failed to close file input stream.");
            throw th;
        }
    }

    public final void d(o0.h.b.h.e.p.b bVar) {
        if (bVar != null) {
            try {
                bVar.a();
            } catch (IOException e2) {
                if (o0.h.b.h.e.b.a.a(6)) {
                    Log.e("FirebaseCrashlytics", "Error closing session file stream in the presence of an exception", e2);
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x02d8 A[LOOP:4: B:112:0x02d6->B:113:0x02d8, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0312  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x033d  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x03f7  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x03fa  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0415 A[Catch:{ IOException -> 0x0454 }] */
    /* JADX WARNING: Removed duplicated region for block: B:187:0x048b  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x044c A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:220:? A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0102 A[Catch:{ all -> 0x04a4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x015f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(int r14, boolean r15) {
        /*
        // Method dump skipped, instructions count: 1195
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.h.e.k.t.f(int, boolean):void");
    }

    public boolean g(int i2) {
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        this.e.a();
        if (o()) {
            bVar.b("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        bVar.b("Finalizing previously open sessions.");
        try {
            f(i2, false);
            bVar.b("Closed all previously open sessions");
            return true;
        } catch (Exception e2) {
            if (bVar.a(6)) {
                Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e2);
            }
            return false;
        }
    }

    public final String h() {
        File[] r2 = r();
        if (r2.length > 0) {
            return n(r2[0]);
        }
        return null;
    }

    public File j() {
        return new File(k(), "fatal-sessions");
    }

    public File k() {
        return this.h.a();
    }

    public File l() {
        return new File(k(), "native-sessions");
    }

    public File m() {
        return new File(k(), "nonfatal-sessions");
    }

    public boolean o() {
        l0 l0Var = this.t;
        return l0Var != null && l0Var.d.get();
    }

    public File[] p() {
        LinkedList linkedList = new LinkedList();
        File j2 = j();
        FilenameFilter filenameFilter = y;
        File[] listFiles = j2.listFiles(filenameFilter);
        if (listFiles == null) {
            listFiles = new File[0];
        }
        Collections.addAll(linkedList, listFiles);
        File[] listFiles2 = m().listFiles(filenameFilter);
        if (listFiles2 == null) {
            listFiles2 = new File[0];
        }
        Collections.addAll(linkedList, listFiles2);
        File[] listFiles3 = k().listFiles(filenameFilter);
        if (listFiles3 == null) {
            listFiles3 = new File[0];
        }
        Collections.addAll(linkedList, listFiles3);
        return (File[]) linkedList.toArray(new File[linkedList.size()]);
    }

    public final File[] q(FilenameFilter filenameFilter) {
        File[] listFiles = k().listFiles(filenameFilter);
        return listFiles == null ? new File[0] : listFiles;
    }

    public final File[] r() {
        File[] q2 = q(x);
        Arrays.sort(q2, z);
        return q2;
    }

    public o0.h.a.b.h.h<Void> s(float f2, o0.h.a.b.h.h<o0.h.b.h.e.s.i.b> hVar) {
        e0<TResult> e0Var;
        e0<TResult> e0Var2;
        Boolean bool = Boolean.FALSE;
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        o0.h.b.h.e.q.a aVar = this.m;
        File[] p2 = t.this.p();
        File[] listFiles = t.this.l().listFiles();
        boolean z2 = false;
        if (listFiles == null) {
            listFiles = new File[0];
        }
        if ((p2 != null && p2.length > 0) || listFiles.length > 0) {
            z2 = true;
        }
        if (!z2) {
            bVar.b("No reports are available.");
            this.u.b(bool);
            return o0.h.a.b.b.p.d.d(null);
        }
        bVar.b("Unsent reports are available.");
        Boolean bool2 = Boolean.TRUE;
        if (this.b.a()) {
            bVar.b("Automatic data collection is enabled. Allowing upload.");
            this.u.b(bool);
            e0Var = (e0<TResult>) o0.h.a.b.b.p.d.d(bool2);
        } else {
            bVar.b("Automatic data collection is disabled.");
            bVar.b("Notifying that unsent reports are available.");
            this.u.b(bool2);
            m0 m0Var = this.b;
            synchronized (m0Var.a) {
                e0Var2 = m0Var.b.a;
            }
            a0 a0Var = new a0(this);
            Objects.requireNonNull(e0Var2);
            o0.h.a.b.h.h<TContinuationResult> n2 = e0Var2.n(o0.h.a.b.h.j.a, a0Var);
            bVar.b("Waiting for send/deleteUnsentReports to be called.");
            e0<TResult> e0Var3 = this.v.a;
            FilenameFilter filenameFilter = a1.a;
            o0.h.a.b.h.i iVar = new o0.h.a.b.h.i();
            b1 b1Var = new b1(iVar);
            n2.e(b1Var);
            e0Var3.e(b1Var);
            e0Var = iVar.a;
        }
        e eVar = new e(hVar, f2);
        e0<TResult> e0Var4 = e0Var;
        Objects.requireNonNull(e0Var4);
        return e0Var4.n(o0.h.a.b.h.j.a, eVar);
    }

    public final void t(long j2) {
        try {
            File k2 = k();
            new File(k2, ".ae" + j2).createNewFile();
        } catch (IOException unused) {
            o0.h.b.h.e.b.a.b("Could not write app exception marker.");
        }
    }

    public final void u(o0.h.b.h.e.p.c cVar, String str) {
        o0.h.b.h.e.b bVar = o0.h.b.h.e.b.a;
        String[] strArr = D;
        for (String str2 : strArr) {
            File[] q2 = q(new h(o0.b.a.a.a.i(str, str2, ".cls")));
            if (q2.length == 0) {
                bVar.b("Can't find " + str2 + " data for session ID " + str);
            } else {
                bVar.b("Collecting " + str2 + " data for session ID " + str);
                y(cVar, q2[0]);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x01f3 A[LOOP:1: B:28:0x01f1->B:29:0x01f3, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x023d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0256  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x02c1  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x030a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void w(o0.h.b.h.e.p.c r34, java.lang.Thread r35, java.lang.Throwable r36, long r37, java.lang.String r39, boolean r40) {
        /*
        // Method dump skipped, instructions count: 802
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.h.e.k.t.w(o0.h.b.h.e.p.c, java.lang.Thread, java.lang.Throwable, long, java.lang.String, boolean):void");
    }

    public final void x(String str, String str2, g gVar) {
        Throwable th;
        o0.h.b.h.e.p.b bVar;
        o0.h.b.h.e.p.c l2;
        o0.h.b.h.e.p.c cVar = null;
        try {
            bVar = new o0.h.b.h.e.p.b(k(), str + str2);
            try {
                l2 = o0.h.b.h.e.p.c.l(bVar);
            } catch (Throwable th2) {
                th = th2;
                g.g(cVar, "Failed to flush to session " + str2 + " file.");
                g.c(bVar, "Failed to close session " + str2 + " file.");
                throw th;
            }
            try {
                gVar.a(l2);
                g.g(l2, "Failed to flush to session " + str2 + " file.");
                g.c(bVar, "Failed to close session " + str2 + " file.");
            } catch (Throwable th3) {
                th = th3;
                cVar = l2;
                g.g(cVar, "Failed to flush to session " + str2 + " file.");
                g.c(bVar, "Failed to close session " + str2 + " file.");
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bVar = null;
            g.g(cVar, "Failed to flush to session " + str2 + " file.");
            g.c(bVar, "Failed to close session " + str2 + " file.");
            throw th;
        }
    }
}
