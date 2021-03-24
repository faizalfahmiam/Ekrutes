package o0.h.b.h.e.k;

import android.content.SharedPreferences;
import java.io.FilenameFilter;
import o0.h.a.b.h.e0;
import o0.h.a.b.h.h;
import o0.h.a.b.h.i;
import o0.h.b.c;

public class m0 {
    public Object a = new Object();
    public i<Void> b = new i<>();
    public final SharedPreferences c;
    public volatile boolean d;
    public volatile boolean e;
    public final c f;
    public i<Void> g = new i<>();

    /* JADX WARNING: Removed duplicated region for block: B:22:0x007b A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public m0(o0.h.b.c r6) {
        /*
        // Method dump skipped, instructions count: 148
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.b.h.e.k.m0.<init>(o0.h.b.c):void");
    }

    public boolean a() {
        return this.d ? this.e : this.f.f();
    }

    public h<Void> b() {
        e0<TResult> e0Var;
        e0<TResult> e0Var2 = this.g.a;
        synchronized (this.a) {
            e0Var = this.b.a;
        }
        FilenameFilter filenameFilter = a1.a;
        i iVar = new i();
        b1 b1Var = new b1(iVar);
        e0Var2.e(b1Var);
        e0Var.e(b1Var);
        return iVar.a;
    }
}
