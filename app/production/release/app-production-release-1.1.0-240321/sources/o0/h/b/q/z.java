package o0.h.b.q;

import android.content.SharedPreferences;
import java.util.Iterator;

public final /* synthetic */ class z implements Runnable {
    public final a0 f;

    public z(a0 a0Var) {
        this.f = a0Var;
    }

    public final void run() {
        a0 a0Var = this.f;
        synchronized (a0Var.d) {
            SharedPreferences.Editor edit = a0Var.a.edit();
            String str = a0Var.b;
            StringBuilder sb = new StringBuilder();
            Iterator<String> it = a0Var.d.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(a0Var.c);
            }
            edit.putString(str, sb.toString()).commit();
        }
    }
}
