package com.csdev.ekrutes.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.karumi.dexter.R;
import o0.h.b.q.b;
import o0.h.b.q.w;
import p0.q;
import p0.z.c.i;
import u0.h.b.k;

public final class MyFirebaseMessagingService extends FirebaseMessagingService {
    public static final String l = MyFirebaseMessagingService.class.getSimpleName();

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void e(b bVar) {
        if (bVar.g == null && w.d(bVar.f)) {
            bVar.g = new b.a(new w(bVar.f), null);
        }
        b.a aVar = bVar.g;
        if (aVar != null) {
            String string = getString(R.string.default_notification_channel_id);
            i.b(string, "getString(R.string.defau…_notification_channel_id)");
            String string2 = getString(R.string.default_notification_channel_name);
            i.b(string2, "getString(R.string.defau…otification_channel_name)");
            Intent intent = new Intent(this, MainIndustriActivity.class);
            intent.addFlags(67108864);
            PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 1073741824);
            Uri defaultUri = RingtoneManager.getDefaultUri(2);
            k kVar = new k(this, string);
            kVar.r.icon = R.mipmap.ic_launcher;
            kVar.e(aVar.a);
            kVar.d(aVar.b);
            kVar.c(true);
            kVar.h(defaultUri);
            kVar.f = activity;
            kVar.g(-65536, 1000, 300);
            kVar.r.defaults = 2;
            Object systemService = getSystemService("notification");
            if (systemService != null) {
                NotificationManager notificationManager = (NotificationManager) systemService;
                if (Build.VERSION.SDK_INT >= 26) {
                    NotificationChannel notificationChannel = new NotificationChannel(string, string2, 3);
                    kVar.p = string;
                    notificationManager.createNotificationChannel(notificationChannel);
                }
                notificationManager.notify(0, kVar.a());
                return;
            }
            throw new q("null cannot be cast to non-null type android.app.NotificationManager");
        }
        throw new q("null cannot be cast to non-null type com.google.firebase.messaging.RemoteMessage.Notification");
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void g(String str) {
        if (str != null) {
            String str2 = l;
            Log.d(str2, "Refreshed token: " + str);
            return;
        }
        i.f("token");
        throw null;
    }
}
