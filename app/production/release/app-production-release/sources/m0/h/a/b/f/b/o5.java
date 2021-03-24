package m0.h.a.b.f.b;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import m0.g.a.a.c;

public final class o5 implements Runnable {
    public final /* synthetic */ w9 f;
    public final /* synthetic */ g5 g;

    public o5(g5 g5Var, w9 w9Var) {
        this.g = g5Var;
        this.f = w9Var;
    }

    public final void run() {
        this.g.a.L();
        k9 k9Var = this.g.a;
        w9 w9Var = this.f;
        if (k9Var.u != null) {
            ArrayList arrayList = new ArrayList();
            k9Var.v = arrayList;
            arrayList.addAll(k9Var.u);
        }
        e E = k9Var.E();
        String str = w9Var.f;
        c.e(str);
        E.b();
        E.m();
        try {
            SQLiteDatabase t = E.t();
            String[] strArr = {str};
            int delete = t.delete("apps", "app_id=?", strArr) + 0 + t.delete("events", "app_id=?", strArr) + t.delete("user_attributes", "app_id=?", strArr) + t.delete("conditional_properties", "app_id=?", strArr) + t.delete("raw_events", "app_id=?", strArr) + t.delete("raw_events_metadata", "app_id=?", strArr) + t.delete("queue", "app_id=?", strArr) + t.delete("audience_filter_values", "app_id=?", strArr) + t.delete("main_event_params", "app_id=?", strArr) + t.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                E.j().n.c("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            E.j().f.c("Error resetting analytics data. appId, error", w3.s(str), e);
        }
        if (w9Var.m) {
            k9Var.y(w9Var);
        }
    }
}
