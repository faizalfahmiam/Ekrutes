package m0.h.b.h.e.l;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Locale;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.g;

public class e implements a {
    public static final Charset d = Charset.forName("UTF-8");
    public final File a;
    public final int b;
    public c c;

    public class a {
        public final byte[] a;
        public final int b;

        public a(e eVar, byte[] bArr, int i) {
            this.a = bArr;
            this.b = i;
        }
    }

    public e(File file, int i) {
        this.a = file;
        this.b = i;
    }

    @Override // m0.h.b.h.e.l.a
    public void a() {
        g.c(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
    }

    @Override // m0.h.b.h.e.l.a
    public String b() {
        byte[] c2 = c();
        if (c2 != null) {
            return new String(c2, d);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0045  */
    @Override // m0.h.b.h.e.l.a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public byte[] c() {
        /*
            r7 = this;
            java.io.File r0 = r7.a
            boolean r0 = r0.exists()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            r4 = r1
            goto L_0x0042
        L_0x000c:
            r7.f()
            m0.h.b.h.e.l.c r0 = r7.c
            if (r0 != 0) goto L_0x0014
            goto L_0x000a
        L_0x0014:
            r3 = 1
            int[] r3 = new int[r3]
            r3[r2] = r2
            int r0 = r0.W()
            byte[] r0 = new byte[r0]
            m0.h.b.h.e.l.c r4 = r7.c     // Catch:{ IOException -> 0x002a }
            m0.h.b.h.e.l.d r5 = new m0.h.b.h.e.l.d     // Catch:{ IOException -> 0x002a }
            r5.<init>(r7, r0, r3)     // Catch:{ IOException -> 0x002a }
            r4.i(r5)     // Catch:{ IOException -> 0x002a }
            goto L_0x003b
        L_0x002a:
            r4 = move-exception
            m0.h.b.h.e.b r5 = m0.h.b.h.e.b.a
            r6 = 6
            boolean r5 = r5.a(r6)
            if (r5 == 0) goto L_0x003b
            java.lang.String r5 = "FirebaseCrashlytics"
            java.lang.String r6 = "A problem occurred while reading the Crashlytics log file."
            android.util.Log.e(r5, r6, r4)
        L_0x003b:
            m0.h.b.h.e.l.e$a r4 = new m0.h.b.h.e.l.e$a
            r3 = r3[r2]
            r4.<init>(r7, r0, r3)
        L_0x0042:
            if (r4 != 0) goto L_0x0045
            return r1
        L_0x0045:
            int r0 = r4.b
            byte[] r1 = new byte[r0]
            byte[] r3 = r4.a
            java.lang.System.arraycopy(r3, r2, r1, r2, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.b.h.e.l.e.c():byte[]");
    }

    @Override // m0.h.b.h.e.l.a
    public void d() {
        g.c(this.c, "There was a problem closing the Crashlytics log file.");
        this.c = null;
        this.a.delete();
    }

    @Override // m0.h.b.h.e.l.a
    public void e(long j, String str) {
        f();
        if (this.c != null) {
            if (str == null) {
                str = "null";
            }
            try {
                int i = this.b / 4;
                if (str.length() > i) {
                    str = "..." + str.substring(str.length() - i);
                }
                this.c.f(String.format(Locale.US, "%d %s%n", Long.valueOf(j), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(d));
                while (!this.c.l() && this.c.W() > this.b) {
                    this.c.N();
                }
            } catch (IOException e) {
                if (b.a.a(6)) {
                    Log.e("FirebaseCrashlytics", "There was a problem writing to the Crashlytics log.", e);
                }
            }
        }
    }

    public final void f() {
        if (this.c == null) {
            try {
                this.c = new c(this.a);
            } catch (IOException e) {
                b bVar = b.a;
                StringBuilder s = m0.b.a.a.a.s("Could not open log file: ");
                s.append(this.a);
                bVar.e(s.toString(), e);
            }
        }
    }
}
