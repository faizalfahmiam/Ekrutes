package o0.h.b.q;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

public final class b0 {
    public static WeakReference<b0> d;
    public final SharedPreferences a;
    public a0 b;
    public final Executor c;

    public b0(SharedPreferences sharedPreferences, Executor executor) {
        this.c = executor;
        this.a = sharedPreferences;
    }

    public final synchronized c0 a() {
        String peek;
        c0 c0Var;
        a0 a0Var = this.b;
        synchronized (a0Var.d) {
            peek = a0Var.d.peek();
        }
        Pattern pattern = c0.d;
        c0Var = null;
        if (!TextUtils.isEmpty(peek)) {
            String[] split = peek.split("!", -1);
            if (split.length == 2) {
                c0Var = new c0(split[0], split[1]);
            }
        }
        return c0Var;
    }
}
