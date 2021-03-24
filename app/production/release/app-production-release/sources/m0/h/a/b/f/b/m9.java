package m0.h.a.b.f.b;

import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m0.h.a.b.b.p.c;

public final class m9 implements g4 {
    public final /* synthetic */ String a;
    public final /* synthetic */ k9 b;

    public m9(k9 k9Var, String str) {
        this.b = k9Var;
        this.a = str;
    }

    /* JADX INFO: finally extract failed */
    @Override // m0.h.a.b.f.b.g4
    public final void a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        k9 k9Var = this.b;
        k9Var.O();
        k9Var.J();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                k9Var.q = false;
                k9Var.s();
                throw th2;
            }
        }
        List<Long> list = k9Var.u;
        k9Var.u = null;
        boolean z = true;
        if ((i == 200 || i == 204) && th == null) {
            try {
                n4 n4Var = k9Var.i.q().e;
                Objects.requireNonNull((c) k9Var.i.n);
                n4Var.b(System.currentTimeMillis());
                k9Var.i.q().f.b(0);
                k9Var.R();
                k9Var.i.j().n.c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                k9Var.E().d0();
                try {
                    for (Long l : list) {
                        try {
                            e E = k9Var.E();
                            long longValue = l.longValue();
                            E.b();
                            E.m();
                            try {
                                if (E.t().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                                    throw new SQLiteException("Deleted fewer rows from queue than expected");
                                }
                            } catch (SQLiteException e) {
                                E.j().f.b("Failed to delete a bundle in a queue table", e);
                                throw e;
                            }
                        } catch (SQLiteException e2) {
                            List<Long> list2 = k9Var.v;
                            if (list2 == null || !list2.contains(l)) {
                                throw e2;
                            }
                        }
                    }
                    k9Var.E().s();
                    k9Var.E().h0();
                    k9Var.v = null;
                    if (!k9Var.D().u() || !k9Var.Q()) {
                        k9Var.w = -1;
                        k9Var.R();
                    } else {
                        k9Var.K();
                    }
                    k9Var.l = 0;
                } catch (Throwable th3) {
                    k9Var.E().h0();
                    throw th3;
                }
            } catch (SQLiteException e3) {
                k9Var.i.j().f.b("Database error while trying to delete uploaded bundles", e3);
                Objects.requireNonNull((c) k9Var.i.n);
                k9Var.l = SystemClock.elapsedRealtime();
                k9Var.i.j().n.b("Disable upload, time", Long.valueOf(k9Var.l));
            }
        } else {
            k9Var.i.j().n.c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            n4 n4Var2 = k9Var.i.q().f;
            Objects.requireNonNull((c) k9Var.i.n);
            n4Var2.b(System.currentTimeMillis());
            if (!(i == 503 || i == 429)) {
                z = false;
            }
            if (z) {
                n4 n4Var3 = k9Var.i.q().g;
                Objects.requireNonNull((c) k9Var.i.n);
                n4Var3.b(System.currentTimeMillis());
            }
            k9Var.E().J(list);
            k9Var.R();
        }
        k9Var.q = false;
        k9Var.s();
    }
}
