package o0.h.a.b.f.b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;
import java.util.Iterator;
import o0.g.a.a.c;
import o0.h.a.b.e.e.a1;
import o0.h.a.b.e.e.c1;
import o0.h.a.b.e.e.g4;

public final /* synthetic */ class f5 implements Runnable {
    public final g5 f;
    public final w9 g;
    public final Bundle h;

    public f5(g5 g5Var, w9 w9Var, Bundle bundle) {
        this.f = g5Var;
        this.g = w9Var;
        this.h = bundle;
    }

    public final void run() {
        m mVar;
        g5 g5Var = this.f;
        w9 w9Var = this.g;
        Bundle bundle = this.h;
        e E = g5Var.a.E();
        String str = w9Var.f;
        E.b();
        E.m();
        a5 a5Var = E.a;
        c.e(str);
        c.e("dep");
        TextUtils.isEmpty(BuildConfig.FLAVOR);
        if (bundle == null || bundle.isEmpty()) {
            mVar = new m(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    a5Var.j().f.a("Param name can't be null");
                } else {
                    Object C = a5Var.t().C(next, bundle2.get(next));
                    if (C == null) {
                        a5Var.j().i.b("Param value can't be null", a5Var.u().x(next));
                    } else {
                        a5Var.t().H(bundle2, next, C);
                    }
                }
                it.remove();
            }
            mVar = new m(bundle2);
        }
        o9 p = E.p();
        a1.a M = a1.M();
        if (M.h) {
            M.p();
            M.h = false;
        }
        a1.E((a1) M.g, 0);
        for (String str2 : mVar.f.keySet()) {
            c1.a Q = c1.Q();
            Q.v(str2);
            p.F(Q, mVar.g(str2));
            M.v(Q);
        }
        byte[] g2 = ((a1) ((g4) M.r())).g();
        E.j().n.c("Saving default event parameters, appId, data size", E.d().u(str), Integer.valueOf(g2.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", g2);
        try {
            if (E.t().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                E.j().f.b("Failed to insert default event parameters (got -1). appId", w3.s(str));
            }
        } catch (SQLiteException e) {
            E.j().f.c("Error storing default event parameters. appId", w3.s(str), e);
        }
    }
}
