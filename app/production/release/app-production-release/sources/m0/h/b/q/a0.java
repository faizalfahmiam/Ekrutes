package m0.h.b.q;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public final class a0 {
    public final SharedPreferences a;
    public final String b;
    public final String c;
    public final ArrayDeque<String> d = new ArrayDeque<>();
    public final Executor e;

    public a0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.a = sharedPreferences;
        this.b = str;
        this.c = str2;
        this.e = executor;
    }

    public static a0 a(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        a0 a0Var = new a0(sharedPreferences, str, str2, executor);
        synchronized (a0Var.d) {
            a0Var.d.clear();
            String string = a0Var.a.getString(a0Var.b, BuildConfig.FLAVOR);
            if (!TextUtils.isEmpty(string)) {
                if (string.contains(a0Var.c)) {
                    String[] split = string.split(a0Var.c, -1);
                    if (split.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str3 : split) {
                        if (!TextUtils.isEmpty(str3)) {
                            a0Var.d.add(str3);
                        }
                    }
                }
            }
        }
        return a0Var;
    }
}
