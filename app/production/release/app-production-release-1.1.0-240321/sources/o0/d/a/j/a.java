package o0.d.a.j;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.karumi.dexter.BuildConfig;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class a implements Closeable {
    public final File f;
    public final File g;
    public final File h;
    public final File i;
    public final int j;
    public long k;
    public final int l;
    public long m = 0;
    public Writer n;
    public final LinkedHashMap<String, d> o = new LinkedHashMap<>(0, 0.75f, true);
    public int p;
    public long q = 0;
    public final ThreadPoolExecutor r = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));
    public final Callable<Void> s = new CallableC0039a();

    /* renamed from: o0.d.a.j.a$a  reason: collision with other inner class name */
    public class CallableC0039a implements Callable<Void> {
        public CallableC0039a() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (a.this) {
                a aVar = a.this;
                if (aVar.n != null) {
                    aVar.Z();
                    if (a.this.D()) {
                        a.this.X();
                        a.this.p = 0;
                    }
                }
            }
            return null;
        }
    }

    public static final class b implements ThreadFactory {
        public b(CallableC0039a aVar) {
        }

        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {
        public final d a;
        public final boolean[] b;
        public boolean c;

        public c(d dVar, CallableC0039a aVar) {
            boolean[] zArr;
            this.a = dVar;
            if (dVar.e) {
                zArr = null;
            } else {
                zArr = new boolean[a.this.l];
            }
            this.b = zArr;
        }

        public void a() {
            a.a(a.this, this, false);
        }

        public File b(int i) {
            File file;
            synchronized (a.this) {
                d dVar = this.a;
                if (dVar.f == this) {
                    if (!dVar.e) {
                        this.b[i] = true;
                    }
                    file = dVar.d[i];
                    if (!a.this.f.exists()) {
                        a.this.f.mkdirs();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
            return file;
        }
    }

    public final class d {
        public final String a;
        public final long[] b;
        public File[] c;
        public File[] d;
        public boolean e;
        public c f;
        public long g;

        public d(String str, CallableC0039a aVar) {
            this.a = str;
            int i = a.this.l;
            this.b = new long[i];
            this.c = new File[i];
            this.d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < a.this.l; i2++) {
                sb.append(i2);
                this.c[i2] = new File(a.this.f, sb.toString());
                sb.append(".tmp");
                this.d[i2] = new File(a.this.f, sb.toString());
                sb.setLength(length);
            }
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            long[] jArr = this.b;
            for (long j : jArr) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final IOException b(String[] strArr) {
            StringBuilder s = o0.b.a.a.a.s("unexpected journal line: ");
            s.append(Arrays.toString(strArr));
            throw new IOException(s.toString());
        }
    }

    public final class e {
        public final File[] a;

        public e(a aVar, String str, long j, File[] fileArr, long[] jArr, CallableC0039a aVar2) {
            this.a = fileArr;
        }
    }

    public a(File file, int i2, int i3, long j2) {
        this.f = file;
        this.j = i2;
        this.g = new File(file, "journal");
        this.h = new File(file, "journal.tmp");
        this.i = new File(file, "journal.bkp");
        this.l = i3;
        this.k = j2;
    }

    public static a N(File file, int i2, int i3, long j2) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        } else if (i3 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else {
                    Y(file2, file3, false);
                }
            }
            a aVar = new a(file, i2, i3, j2);
            if (aVar.g.exists()) {
                try {
                    aVar.V();
                    aVar.U();
                    return aVar;
                } catch (IOException e2) {
                    PrintStream printStream = System.out;
                    printStream.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                    aVar.close();
                    c.a(aVar.f);
                }
            }
            file.mkdirs();
            a aVar2 = new a(file, i2, i3, j2);
            aVar2.X();
            return aVar2;
        } else {
            throw new IllegalArgumentException("valueCount <= 0");
        }
    }

    public static void Y(File file, File file2, boolean z) {
        if (z) {
            h(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(a aVar, c cVar, boolean z) {
        synchronized (aVar) {
            d dVar = cVar.a;
            if (dVar.f == cVar) {
                if (z && !dVar.e) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= aVar.l) {
                            break;
                        } else if (!cVar.b[i2]) {
                            cVar.a();
                            throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                        } else if (!dVar.d[i2].exists()) {
                            cVar.a();
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                for (int i3 = 0; i3 < aVar.l; i3++) {
                    File file = dVar.d[i3];
                    if (!z) {
                        h(file);
                    } else if (file.exists()) {
                        File file2 = dVar.c[i3];
                        file.renameTo(file2);
                        long j2 = dVar.b[i3];
                        long length = file2.length();
                        dVar.b[i3] = length;
                        aVar.m = (aVar.m - j2) + length;
                    }
                }
                aVar.p++;
                dVar.f = null;
                if (dVar.e || z) {
                    dVar.e = true;
                    aVar.n.append((CharSequence) a1.l0.d.e.y);
                    aVar.n.append(' ');
                    aVar.n.append((CharSequence) dVar.a);
                    aVar.n.append((CharSequence) dVar.a());
                    aVar.n.append('\n');
                    if (z) {
                        long j3 = aVar.q;
                        aVar.q = 1 + j3;
                        dVar.g = j3;
                    }
                } else {
                    aVar.o.remove(dVar.a);
                    aVar.n.append((CharSequence) a1.l0.d.e.A);
                    aVar.n.append(' ');
                    aVar.n.append((CharSequence) dVar.a);
                    aVar.n.append('\n');
                }
                l(aVar.n);
                if (aVar.m > aVar.k || aVar.D()) {
                    aVar.r.submit(aVar.s);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    @TargetApi(26)
    public static void g(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void h(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void l(Writer writer) {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final boolean D() {
        int i2 = this.p;
        return i2 >= 2000 && i2 >= this.o.size();
    }

    public final void U() {
        h(this.h);
        Iterator<d> it = this.o.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i2 = 0;
            if (next.f == null) {
                while (i2 < this.l) {
                    this.m += next.b[i2];
                    i2++;
                }
            } else {
                next.f = null;
                while (i2 < this.l) {
                    h(next.c[i2]);
                    h(next.d[i2]);
                    i2++;
                }
                it.remove();
            }
        }
    }

    public final void V() {
        b bVar = new b(new FileInputStream(this.g), c.a);
        try {
            String f2 = bVar.f();
            String f3 = bVar.f();
            String f4 = bVar.f();
            String f5 = bVar.f();
            String f6 = bVar.f();
            if (!"libcore.io.DiskLruCache".equals(f2) || !"1".equals(f3) || !Integer.toString(this.j).equals(f4) || !Integer.toString(this.l).equals(f5) || !BuildConfig.FLAVOR.equals(f6)) {
                throw new IOException("unexpected journal header: [" + f2 + ", " + f3 + ", " + f5 + ", " + f6 + "]");
            }
            boolean z = false;
            int i2 = 0;
            while (true) {
                try {
                    W(bVar.f());
                    i2++;
                } catch (EOFException unused) {
                    this.p = i2 - this.o.size();
                    if (bVar.j == -1) {
                        z = true;
                    }
                    if (z) {
                        X();
                    } else {
                        this.n = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g, true), c.a));
                    }
                    try {
                        return;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } finally {
            try {
                bVar.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused3) {
            }
        }
    }

    public final void W(String str) {
        String str2;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i2 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i2);
            if (indexOf2 == -1) {
                str2 = str.substring(i2);
                if (indexOf == 6 && str.startsWith(a1.l0.d.e.A)) {
                    this.o.remove(str2);
                    return;
                }
            } else {
                str2 = str.substring(i2, indexOf2);
            }
            d dVar = this.o.get(str2);
            if (dVar == null) {
                dVar = new d(str2, null);
                this.o.put(str2, dVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith(a1.l0.d.e.y)) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                dVar.e = true;
                dVar.f = null;
                if (split.length == a.this.l) {
                    for (int i3 = 0; i3 < split.length; i3++) {
                        try {
                            dVar.b[i3] = Long.parseLong(split[i3]);
                        } catch (NumberFormatException unused) {
                            dVar.b(split);
                            throw null;
                        }
                    }
                    return;
                }
                dVar.b(split);
                throw null;
            } else if (indexOf2 == -1 && indexOf == 5 && str.startsWith(a1.l0.d.e.z)) {
                dVar.f = new c(dVar, null);
            } else if (indexOf2 != -1 || indexOf != 4 || !str.startsWith(a1.l0.d.e.B)) {
                throw new IOException(o0.b.a.a.a.h("unexpected journal line: ", str));
            }
        } else {
            throw new IOException(o0.b.a.a.a.h("unexpected journal line: ", str));
        }
    }

    public final synchronized void X() {
        Writer writer = this.n;
        if (writer != null) {
            g(writer);
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.h), c.a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.j));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.l));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.o.values()) {
                bufferedWriter.write(dVar.f != null ? "DIRTY " + dVar.a + '\n' : "CLEAN " + dVar.a + dVar.a() + '\n');
            }
            g(bufferedWriter);
            if (this.g.exists()) {
                Y(this.g, this.i, true);
            }
            Y(this.h, this.g, false);
            this.i.delete();
            this.n = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g, true), c.a));
        } catch (Throwable th) {
            g(bufferedWriter);
            throw th;
        }
    }

    public final void Z() {
        while (this.m > this.k) {
            String key = this.o.entrySet().iterator().next().getKey();
            synchronized (this) {
                f();
                d dVar = this.o.get(key);
                if (dVar != null) {
                    if (dVar.f == null) {
                        for (int i2 = 0; i2 < this.l; i2++) {
                            File file = dVar.c[i2];
                            if (file.exists()) {
                                if (!file.delete()) {
                                    throw new IOException("failed to delete " + file);
                                }
                            }
                            long j2 = this.m;
                            long[] jArr = dVar.b;
                            this.m = j2 - jArr[i2];
                            jArr[i2] = 0;
                        }
                        this.p++;
                        this.n.append((CharSequence) a1.l0.d.e.A);
                        this.n.append(' ');
                        this.n.append((CharSequence) key);
                        this.n.append('\n');
                        this.o.remove(key);
                        if (D()) {
                            this.r.submit(this.s);
                        }
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.n != null) {
            Iterator it = new ArrayList(this.o.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            Z();
            g(this.n);
            this.n = null;
        }
    }

    public final void f() {
        if (this.n == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public c i(String str) {
        synchronized (this) {
            f();
            d dVar = this.o.get(str);
            if (dVar == null) {
                dVar = new d(str, null);
                this.o.put(str, dVar);
            } else if (dVar.f != null) {
                return null;
            }
            c cVar = new c(dVar, null);
            dVar.f = cVar;
            this.n.append((CharSequence) a1.l0.d.e.z);
            this.n.append(' ');
            this.n.append((CharSequence) str);
            this.n.append('\n');
            l(this.n);
            return cVar;
        }
    }

    public synchronized e u(String str) {
        f();
        d dVar = this.o.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.e) {
            return null;
        }
        for (File file : dVar.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.p++;
        this.n.append((CharSequence) a1.l0.d.e.B);
        this.n.append(' ');
        this.n.append((CharSequence) str);
        this.n.append('\n');
        if (D()) {
            this.r.submit(this.s);
        }
        return new e(this, str, dVar.g, dVar.c, dVar.b, null);
    }
}
