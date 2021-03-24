package u0.h.b;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class m implements g {
    public final Notification.Builder a;
    public final k b;
    public final List<Bundle> c = new ArrayList();
    public final Bundle d = new Bundle();

    public m(k kVar) {
        Notification.Builder builder;
        Notification.Action.Builder builder2;
        int i = Build.VERSION.SDK_INT;
        this.b = kVar;
        Context context = kVar.a;
        if (i >= 26) {
            String str = kVar.p;
        } else {
            builder = new Notification.Builder(context);
        }
        this.a = builder;
        Notification notification = kVar.r;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(kVar.d).setContentText(kVar.e).setContentInfo(null).setContentIntent(kVar.f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) == 0 ? false : true).setLargeIcon(kVar.g).setNumber(kVar.h).setProgress(0, 0, false);
        builder.setSubText(null).setUsesChronometer(false).setPriority(kVar.i);
        Iterator<h> it = kVar.b.iterator();
        while (it.hasNext()) {
            h next = it.next();
            IconCompat a2 = next.a();
            if (i >= 23) {
                builder2 = new Notification.Action.Builder(a2 != null ? a2.f() : null, next.j, next.k);
            } else {
                builder2 = new Notification.Action.Builder(a2 != null ? a2.c() : 0, next.j, next.k);
            }
            o[] oVarArr = next.c;
            if (oVarArr != null) {
                int length = oVarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (oVarArr.length <= 0) {
                    for (int i2 = 0; i2 < length; i2++) {
                        builder2.addRemoteInput(remoteInputArr[i2]);
                    }
                } else {
                    o oVar = oVarArr[0];
                    throw null;
                }
            }
            Bundle bundle = next.a != null ? new Bundle(next.a) : new Bundle();
            bundle.putBoolean("android.support.allowGeneratedReplies", next.e);
            if (i >= 24) {
                builder2.setAllowGeneratedReplies(next.e);
            }
            bundle.putInt("android.support.action.semanticAction", next.g);
            if (i >= 28) {
                builder2.setSemanticAction(next.g);
            }
            if (i >= 29) {
                builder2.setContextual(next.h);
            }
            bundle.putBoolean("android.support.action.showsUserInterface", next.f);
            builder2.addExtras(bundle);
            this.a.addAction(builder2.build());
        }
        Bundle bundle2 = kVar.m;
        if (bundle2 != null) {
            this.d.putAll(bundle2);
        }
        this.a.setShowWhen(kVar.j);
        this.a.setLocalOnly(kVar.l).setGroup(null).setGroupSummary(false).setSortKey(null);
        this.a.setCategory(null).setColor(kVar.n).setVisibility(kVar.o).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        Iterator<String> it2 = kVar.s.iterator();
        while (it2.hasNext()) {
            this.a.addPerson(it2.next());
        }
        if (kVar.c.size() > 0) {
            if (kVar.m == null) {
                kVar.m = new Bundle();
            }
            Bundle bundle3 = kVar.m.getBundle("android.car.EXTENSIONS");
            bundle3 = bundle3 == null ? new Bundle() : bundle3;
            Bundle bundle4 = new Bundle();
            for (int i3 = 0; i3 < kVar.c.size(); i3++) {
                String num = Integer.toString(i3);
                h hVar = kVar.c.get(i3);
                Object obj = n.a;
                Bundle bundle5 = new Bundle();
                IconCompat a3 = hVar.a();
                bundle5.putInt("icon", a3 != null ? a3.c() : 0);
                bundle5.putCharSequence("title", hVar.j);
                bundle5.putParcelable("actionIntent", hVar.k);
                Bundle bundle6 = hVar.a != null ? new Bundle(hVar.a) : new Bundle();
                bundle6.putBoolean("android.support.allowGeneratedReplies", hVar.e);
                bundle5.putBundle("extras", bundle6);
                bundle5.putParcelableArray("remoteInputs", n.a(hVar.c));
                bundle5.putBoolean("showsUserInterface", hVar.f);
                bundle5.putInt("semanticAction", hVar.g);
                bundle4.putBundle(num, bundle5);
            }
            bundle3.putBundle("invisible_actions", bundle4);
            if (kVar.m == null) {
                kVar.m = new Bundle();
            }
            kVar.m.putBundle("android.car.EXTENSIONS", bundle3);
            this.d.putBundle("android.car.EXTENSIONS", bundle3);
        }
        if (i >= 24) {
            this.a.setExtras(kVar.m).setRemoteInputHistory(null);
        }
        if (i >= 26) {
            this.a.setBadgeIconType(0).setShortcutId(null).setTimeoutAfter(0).setGroupAlertBehavior(0);
            if (!TextUtils.isEmpty(kVar.p)) {
                this.a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i >= 29) {
            this.a.setAllowSystemGeneratedContextualActions(kVar.q);
            this.a.setBubbleMetadata(null);
        }
    }
}
