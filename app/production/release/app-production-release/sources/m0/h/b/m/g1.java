package m0.h.b.m;

import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.Callable;

public final /* synthetic */ class g1 implements Callable {
    public final Intent f;

    public g1(Intent intent) {
        this.f = intent;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Intent intent = this.f;
        String stringExtra = intent.getStringExtra("CMD");
        if (stringExtra != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String valueOf = String.valueOf(intent.getExtras());
                StringBuilder sb = new StringBuilder(valueOf.length() + stringExtra.length() + 21);
                sb.append("Received command: ");
                sb.append(stringExtra);
                sb.append(" - ");
                sb.append(valueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            if ("RST".equals(stringExtra) || "RST_FULL".equals(stringExtra)) {
                FirebaseInstanceId.b().n();
            } else if ("SYNC".equals(stringExtra)) {
                FirebaseInstanceId b = FirebaseInstanceId.b();
                b0 b0Var = FirebaseInstanceId.j;
                String r = b.r();
                synchronized (b0Var) {
                    String concat = String.valueOf(r).concat("|T|");
                    SharedPreferences.Editor edit = b0Var.a.edit();
                    for (String str : b0Var.a.getAll().keySet()) {
                        if (str.startsWith(concat)) {
                            edit.remove(str);
                        }
                    }
                    edit.commit();
                }
                b.p();
            }
        }
        return -1;
    }
}
