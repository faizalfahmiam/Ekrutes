package o0.h.a.b.f.b;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import o0.h.a.b.b.p.f;

public final class z3 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ w3 k;

    public z3(w3 w3Var, int i2, String str, Object obj, Object obj2, Object obj3) {
        this.k = w3Var;
        this.f = i2;
        this.g = str;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
    }

    public final void run() {
        SharedPreferences.Editor editor;
        char c;
        w3 w3Var;
        j4 q = this.k.a.q();
        if (q.r()) {
            w3 w3Var2 = this.k;
            boolean z = true;
            if (w3Var2.c == 0) {
                ha haVar = w3Var2.a.g;
                if (haVar.d == null) {
                    synchronized (haVar) {
                        if (haVar.d == null) {
                            ApplicationInfo applicationInfo = haVar.a.a.getApplicationInfo();
                            String a = f.a();
                            if (applicationInfo != null) {
                                String str = applicationInfo.processName;
                                haVar.d = Boolean.valueOf(str != null && str.equals(a));
                            }
                            if (haVar.d == null) {
                                haVar.d = Boolean.TRUE;
                                haVar.j().f.a("My process not in the list of running processes");
                            }
                        }
                    }
                }
                if (haVar.d.booleanValue()) {
                    w3Var = this.k;
                    ga gaVar = w3Var.a.f;
                    c = 'C';
                } else {
                    w3Var = this.k;
                    ga gaVar2 = w3Var.a.f;
                    c = 'c';
                }
                w3Var.c = c;
            }
            w3 w3Var3 = this.k;
            if (w3Var3.d < 0) {
                w3Var3.a.g.w();
                w3Var3.d = 29000;
            }
            char charAt = "01VDIWEA?".charAt(this.f);
            w3 w3Var4 = this.k;
            char c2 = w3Var4.c;
            long j2 = w3Var4.d;
            String u = w3.u(true, this.g, this.h, this.i, this.j);
            StringBuilder sb = new StringBuilder(String.valueOf(u).length() + 24);
            sb.append("2");
            sb.append(charAt);
            sb.append(c2);
            sb.append(j2);
            sb.append(":");
            sb.append(u);
            String sb2 = sb.toString();
            if (sb2.length() > 1024) {
                sb2 = this.g.substring(0, 1024);
            }
            q4 q4Var = q.d;
            q4Var.e.b();
            if (q4Var.e.w().getLong(q4Var.a, 0) == 0) {
                q4Var.a();
            }
            if (sb2 == null) {
                sb2 = BuildConfig.FLAVOR;
            }
            long j3 = q4Var.e.w().getLong(q4Var.b, 0);
            if (j3 <= 0) {
                editor = q4Var.e.w().edit();
                editor.putString(q4Var.c, sb2);
                editor.putLong(q4Var.b, 1);
            } else {
                long j4 = j3 + 1;
                if ((q4Var.e.e().w0().nextLong() & RecyclerView.FOREVER_NS) >= RecyclerView.FOREVER_NS / j4) {
                    z = false;
                }
                editor = q4Var.e.w().edit();
                if (z) {
                    editor.putString(q4Var.c, sb2);
                }
                editor.putLong(q4Var.b, j4);
            }
            editor.apply();
            return;
        }
        this.k.v(6, "Persisted config not initialized. Not logging error/warn");
    }
}
