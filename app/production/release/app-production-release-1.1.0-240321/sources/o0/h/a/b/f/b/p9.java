package o0.h.a.b.f.b;

import android.content.Context;
import java.util.Objects;

public final class p9 {
    public final Context a;

    public p9(Context context) {
        Context applicationContext = context.getApplicationContext();
        Objects.requireNonNull(applicationContext, "null reference");
        this.a = applicationContext;
    }
}
