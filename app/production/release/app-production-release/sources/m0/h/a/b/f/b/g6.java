package m0.h.a.b.f.b;

import android.content.Context;
import android.os.Bundle;
import java.util.Objects;
import m0.h.a.b.e.e.f;

public final class g6 {
    public final Context a;
    public String b;
    public String c;
    public String d;
    public Boolean e;
    public long f;
    public f g;
    public boolean h = true;
    public Long i;

    public g6(Context context, f fVar, Long l) {
        Context applicationContext = context.getApplicationContext();
        Objects.requireNonNull(applicationContext, "null reference");
        this.a = applicationContext;
        this.i = l;
        if (fVar != null) {
            this.g = fVar;
            this.b = fVar.k;
            this.c = fVar.j;
            this.d = fVar.i;
            this.h = fVar.h;
            this.f = fVar.g;
            Bundle bundle = fVar.l;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
