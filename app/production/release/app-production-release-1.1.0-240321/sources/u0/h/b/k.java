package u0.h.b;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Objects;

public class k {
    public Context a;
    public ArrayList<h> b = new ArrayList<>();
    public ArrayList<h> c = new ArrayList<>();
    public CharSequence d;
    public CharSequence e;
    public PendingIntent f;
    public Bitmap g;
    public int h;
    public int i;
    public boolean j = true;
    public l k;
    public boolean l = false;
    public Bundle m;
    public int n = 0;
    public int o = 0;
    public String p;
    public boolean q;
    public Notification r;
    @Deprecated
    public ArrayList<String> s;

    public k(Context context, String str) {
        Notification notification = new Notification();
        this.r = notification;
        this.a = context;
        this.p = str;
        notification.when = System.currentTimeMillis();
        this.r.audioStreamType = -1;
        this.i = 0;
        this.s = new ArrayList<>();
        this.q = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public Notification a() {
        m mVar = new m(this);
        l lVar = mVar.b.k;
        if (lVar != null) {
            lVar.a(mVar);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 26 && i2 < 24) {
            mVar.a.setExtras(mVar.d);
        }
        Notification build = mVar.a.build();
        Objects.requireNonNull(mVar.b);
        if (lVar != null) {
            Objects.requireNonNull(mVar.b.k);
        }
        if (lVar != null) {
            Bundle bundle = build.extras;
        }
        return build;
    }

    public k c(boolean z) {
        Notification notification;
        int i2;
        if (z) {
            notification = this.r;
            i2 = notification.flags | 16;
        } else {
            notification = this.r;
            i2 = notification.flags & -17;
        }
        notification.flags = i2;
        return this;
    }

    public k d(CharSequence charSequence) {
        this.e = b(charSequence);
        return this;
    }

    public k e(CharSequence charSequence) {
        this.d = b(charSequence);
        return this;
    }

    public k f(Bitmap bitmap) {
        if (bitmap != null && Build.VERSION.SDK_INT < 27) {
            Resources resources = this.a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
            if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                double min = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * min), (int) Math.ceil(((double) bitmap.getHeight()) * min), true);
            }
        }
        this.g = bitmap;
        return this;
    }

    public k g(int i2, int i3, int i4) {
        Notification notification = this.r;
        notification.ledARGB = i2;
        notification.ledOnMS = i3;
        notification.ledOffMS = i4;
        notification.flags = ((i3 == 0 || i4 == 0) ? 0 : 1) | (notification.flags & -2);
        return this;
    }

    public k h(Uri uri) {
        Notification notification = this.r;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        return this;
    }

    public k i(l lVar) {
        if (this.k != lVar) {
            this.k = lVar;
            if (lVar.a != this) {
                lVar.a = this;
                i(lVar);
            }
        }
        return this;
    }
}
