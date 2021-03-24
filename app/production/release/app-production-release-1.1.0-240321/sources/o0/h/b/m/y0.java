package o0.h.b.m;

import android.content.SharedPreferences;
import com.google.firebase.iid.FirebaseInstanceId;
import o0.h.a.b.b.p.d;
import o0.h.a.b.h.g;
import o0.h.a.b.h.h;

public final /* synthetic */ class y0 implements g {
    public final FirebaseInstanceId a;
    public final String b;
    public final String c;
    public final String d;

    public y0(FirebaseInstanceId firebaseInstanceId, String str, String str2, String str3) {
        this.a = firebaseInstanceId;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // o0.h.a.b.h.g
    public final h a(Object obj) {
        FirebaseInstanceId firebaseInstanceId = this.a;
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        String str4 = (String) obj;
        b0 b0Var = FirebaseInstanceId.j;
        String r = firebaseInstanceId.r();
        String d2 = firebaseInstanceId.c.d();
        synchronized (b0Var) {
            String b2 = a0.b(str4, d2, System.currentTimeMillis());
            if (b2 != null) {
                SharedPreferences.Editor edit = b0Var.a.edit();
                edit.putString(b0.d(r, str, str2), b2);
                edit.commit();
            }
        }
        return d.d(new d(str3, str4));
    }
}
