package u0.h.b;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import com.karumi.dexter.BuildConfig;

public class h {
    public final Bundle a;
    public IconCompat b;
    public final o[] c;
    public final o[] d;
    public boolean e;
    public boolean f;
    public final int g;
    public final boolean h;
    @Deprecated
    public int i;
    public CharSequence j;
    public PendingIntent k;

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0075  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public h(int r10, java.lang.CharSequence r11, android.app.PendingIntent r12) {
        /*
        // Method dump skipped, instructions count: 146
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.h.b.h.<init>(int, java.lang.CharSequence, android.app.PendingIntent):void");
    }

    public IconCompat a() {
        int i2;
        if (this.b == null && (i2 = this.i) != 0) {
            this.b = IconCompat.b(null, BuildConfig.FLAVOR, i2);
        }
        return this.b;
    }
}
