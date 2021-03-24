package o0.h.b.q;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import o0.g.a.a.c;

public final class b extends o0.h.a.b.b.m.m.a {
    public static final Parcelable.Creator<b> CREATOR = new y();
    public Bundle f;
    public a g;

    public static class a {
        public final String a;
        public final String b;

        public a(w wVar, x xVar) {
            this.a = wVar.c("gcm.n.title");
            wVar.j("gcm.n.title");
            a(wVar, "gcm.n.title");
            this.b = wVar.c("gcm.n.body");
            wVar.j("gcm.n.body");
            a(wVar, "gcm.n.body");
            wVar.c("gcm.n.icon");
            if (TextUtils.isEmpty(wVar.c("gcm.n.sound2"))) {
                wVar.c("gcm.n.sound");
            }
            wVar.c("gcm.n.tag");
            wVar.c("gcm.n.color");
            wVar.c("gcm.n.click_action");
            wVar.c("gcm.n.android_channel_id");
            wVar.a();
            wVar.c("gcm.n.image");
            wVar.c("gcm.n.ticker");
            wVar.f("gcm.n.notification_priority");
            wVar.f("gcm.n.visibility");
            wVar.f("gcm.n.notification_count");
            wVar.e("gcm.n.sticky");
            wVar.e("gcm.n.local_only");
            wVar.e("gcm.n.default_sound");
            wVar.e("gcm.n.default_vibrate_timings");
            wVar.e("gcm.n.default_light_settings");
            wVar.h("gcm.n.event_time");
            wVar.i();
            wVar.g();
        }

        public static String[] a(w wVar, String str) {
            Object[] l = wVar.l(str);
            if (l == null) {
                return null;
            }
            String[] strArr = new String[l.length];
            for (int i = 0; i < l.length; i++) {
                strArr[i] = String.valueOf(l[i]);
            }
            return strArr;
        }
    }

    public b(Bundle bundle) {
        this.f = bundle;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int L = c.L(parcel, 20293);
        c.G(parcel, 2, this.f, false);
        c.Q(parcel, L);
    }
}
