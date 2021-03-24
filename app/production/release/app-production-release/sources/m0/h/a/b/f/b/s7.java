package m0.h.a.b.f.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m0.h.a.b.b.o.a;
import m0.h.a.b.b.p.c;

public final class s7 extends c5 {
    public final j8 c;
    public o3 d;
    public volatile Boolean e;
    public final g f;
    public final e9 g;
    public final List<Runnable> h = new ArrayList();
    public final g i;

    public s7(a5 a5Var) {
        super(a5Var);
        this.g = new e9(a5Var.n);
        this.c = new j8(this);
        this.f = new r7(this, a5Var);
        this.i = new b8(this, a5Var);
    }

    public static void z(s7 s7Var, ComponentName componentName) {
        s7Var.b();
        if (s7Var.d != null) {
            s7Var.d = null;
            s7Var.j().n.b("Disconnected from device MeasurementService", componentName);
            s7Var.b();
            s7Var.D();
        }
    }

    public final void A(fa faVar) {
        boolean z;
        b();
        u();
        ga gaVar = this.a.f;
        s3 s = s();
        s.e();
        byte[] d0 = s9.d0(faVar);
        if (d0.length > 131072) {
            s.j().g.a("Conditional user property too long for local database. Sending directly to service");
            z = false;
        } else {
            z = s.y(2, d0);
        }
        B(new g8(this, true, z, new fa(faVar), x(true), faVar));
    }

    public final void B(Runnable runnable) {
        b();
        if (C()) {
            runnable.run();
        } else if (((long) this.h.size()) >= 1000) {
            j().f.a("Discarding data. Max runnable queue size reached");
        } else {
            this.h.add(runnable);
            this.i.b(60000);
            D();
        }
    }

    public final boolean C() {
        b();
        u();
        return this.d != null;
    }

    public final void D() {
        b();
        u();
        if (!C()) {
            if (H()) {
                j8 j8Var = this.c;
                j8Var.c.b();
                Context context = j8Var.c.a.a;
                synchronized (j8Var) {
                    if (j8Var.a) {
                        j8Var.c.j().n.a("Connection attempt already in progress");
                    } else if (j8Var.b == null || (!j8Var.b.n() && !j8Var.b.m())) {
                        j8Var.b = new x3(context, Looper.getMainLooper(), j8Var, j8Var);
                        j8Var.c.j().n.a("Connecting to remote service");
                        j8Var.a = true;
                        j8Var.b.a();
                    } else {
                        j8Var.c.j().n.a("Already awaiting connection attempt");
                    }
                }
            } else if (!this.a.g.C()) {
                a5 a5Var = this.a;
                ga gaVar = a5Var.f;
                List<ResolveInfo> queryIntentServices = a5Var.a.getPackageManager().queryIntentServices(new Intent().setClassName(this.a.a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                if (queryIntentServices != null && queryIntentServices.size() > 0) {
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    a5 a5Var2 = this.a;
                    Context context2 = a5Var2.a;
                    ga gaVar2 = a5Var2.f;
                    intent.setComponent(new ComponentName(context2, "com.google.android.gms.measurement.AppMeasurementService"));
                    j8 j8Var2 = this.c;
                    j8Var2.c.b();
                    Context context3 = j8Var2.c.a.a;
                    a b = a.b();
                    synchronized (j8Var2) {
                        if (j8Var2.a) {
                            j8Var2.c.j().n.a("Connection attempt already in progress");
                        } else {
                            j8Var2.c.j().n.a("Using local app measurement service");
                            j8Var2.a = true;
                            j8 j8Var3 = j8Var2.c.c;
                            Objects.requireNonNull(b);
                            context3.getClass().getName();
                            b.c(context3, intent, j8Var3, 129);
                        }
                    }
                    return;
                }
                j().f.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            }
        }
    }

    public final void E() {
        b();
        u();
        j8 j8Var = this.c;
        if (j8Var.b != null && (j8Var.b.m() || j8Var.b.n())) {
            j8Var.b.d();
        }
        j8Var.b = null;
        try {
            a b = a.b();
            Context context = this.a.a;
            j8 j8Var2 = this.c;
            Objects.requireNonNull(b);
            context.unbindService(j8Var2);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final boolean F() {
        ga gaVar = this.a.f;
        return true;
    }

    public final void G() {
        b();
        e9 e9Var = this.g;
        Objects.requireNonNull((c) e9Var.a);
        e9Var.b = SystemClock.elapsedRealtime();
        this.f.b(p.J.a(null).longValue());
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0101  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean H() {
        /*
        // Method dump skipped, instructions count: 291
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.s7.H():boolean");
    }

    public final void I() {
        b();
        j().n.b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        for (Runnable runnable : this.h) {
            try {
                runnable.run();
            } catch (Exception e2) {
                j().f.b("Task exception while flushing queue", e2);
            }
        }
        this.h.clear();
        this.i.c();
    }

    @Override // m0.h.a.b.f.b.c5
    public final boolean w() {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x0184  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01ed  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x020b  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0210  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final m0.h.a.b.f.b.w9 x(boolean r35) {
        /*
        // Method dump skipped, instructions count: 586
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.s7.x(boolean):m0.h.a.b.f.b.w9");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:51|52|53) */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01cc, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01ce, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01e9, code lost:
        if (r13.inTransaction() != false) goto L_0x01eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x01eb, code lost:
        r13.endTransaction();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x01fc, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0210, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x022a, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x023d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x023e, code lost:
        r16 = r5;
        r11 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0246, code lost:
        r11.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x024b, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d8, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r9.j().f.a("Failed to load event from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ea, code lost:
        r11.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ed, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0109, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r9.j().f.a("Failed to load user property from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0116, code lost:
        r4.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x011d, code lost:
        r4.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0120, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x013b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        r9.j().f.a("Failed to load conditional user property from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0148, code lost:
        r4.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0152, code lost:
        r4.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0155, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x01a5, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x01a7, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01a9, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01aa, code lost:
        r11 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01b8, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01b9, code lost:
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01bc, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01c0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01c1, code lost:
        r5 = null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00da */
    /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x010b */
    /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x013d */
    /* JADX WARNING: Removed duplicated region for block: B:104:? A[ExcHandler: SQLiteDatabaseLockedException (unused android.database.sqlite.SQLiteDatabaseLockedException), SYNTHETIC, Splitter:B:15:0x005d] */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01e5 A[SYNTHETIC, Splitter:B:114:0x01e5] */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x0246  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x024b  */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x025f  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0268  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0232 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x0232 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0232 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x01a9 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:28:0x00a7] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01bc A[ExcHandler: SQLiteException (e android.database.sqlite.SQLiteException), Splitter:B:15:0x005d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(m0.h.a.b.f.b.o3 r29, m0.h.a.b.b.m.m.a r30, m0.h.a.b.f.b.w9 r31) {
        /*
        // Method dump skipped, instructions count: 726
        */
        throw new UnsupportedOperationException("Method not decompiled: m0.h.a.b.f.b.s7.y(m0.h.a.b.f.b.o3, m0.h.a.b.b.m.m.a, m0.h.a.b.f.b.w9):void");
    }
}
