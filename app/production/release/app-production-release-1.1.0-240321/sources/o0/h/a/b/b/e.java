package o0.h.a.b.b;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.h.a.b.b.m.c;
import o0.h.a.b.b.m.n;
import o0.h.a.b.b.p.d;
import u0.h.b.h;
import u0.h.b.j;
import u0.h.b.k;
import u0.l.b.q;

public class e extends f {
    public static final Object c = new Object();
    public static final e d = new e();

    @SuppressLint({"HandlerLeak"})
    public class a extends o0.h.a.b.e.b.a {
        public final Context a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.a = context.getApplicationContext();
        }

        public final void handleMessage(Message message) {
            int i = message.what;
            boolean z = true;
            if (i != 1) {
                StringBuilder sb = new StringBuilder(50);
                sb.append("Don't know how to handle this message: ");
                sb.append(i);
                Log.w("GoogleApiAvailability", sb.toString());
                return;
            }
            int b2 = e.this.b(this.a);
            Objects.requireNonNull(e.this);
            boolean z2 = i.a;
            if (!(b2 == 1 || b2 == 2 || b2 == 3 || b2 == 9)) {
                z = false;
            }
            if (z) {
                e eVar = e.this;
                Context context = this.a;
                Intent a2 = eVar.a(context, b2, "n");
                eVar.e(context, b2, a2 == null ? null : PendingIntent.getActivity(context, 0, a2, 134217728));
            }
        }
    }

    @Override // o0.h.a.b.b.f
    public Intent a(Context context, int i, String str) {
        return super.a(context, i, str);
    }

    @Override // o0.h.a.b.b.f
    public int b(Context context) {
        return c(context, f.a);
    }

    @Override // o0.h.a.b.b.f
    public int c(Context context, int i) {
        return super.c(context, i);
    }

    public boolean d(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialog;
        n nVar = new n(super.a(activity, i, "d"), activity, i2);
        if (i == 0) {
            alertDialog = null;
        } else {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(16843529, typedValue, true);
            AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
            if (builder == null) {
                builder = new AlertDialog.Builder(activity);
            }
            builder.setMessage(c.b(activity, i));
            builder.setOnCancelListener(onCancelListener);
            String string = activity.getResources().getString(i != 1 ? i != 2 ? i != 3 ? 17039370 : R.string.common_google_play_services_enable_button : R.string.common_google_play_services_update_button : R.string.common_google_play_services_install_button);
            if (string != null) {
                builder.setPositiveButton(string, nVar);
            }
            String c2 = c.c(activity, i);
            if (c2 != null) {
                builder.setTitle(c2);
            }
            alertDialog = builder.create();
        }
        if (alertDialog == null) {
            return false;
        }
        if (activity instanceof u0.l.b.e) {
            q n = ((u0.l.b.e) activity).n();
            k kVar = new k();
            o0.g.a.a.c.i(alertDialog, "Cannot display null dialog");
            alertDialog.setOnCancelListener(null);
            alertDialog.setOnDismissListener(null);
            kVar.m0 = alertDialog;
            kVar.n0 = onCancelListener;
            kVar.k0 = false;
            kVar.l0 = true;
            u0.l.b.a aVar = new u0.l.b.a(n);
            aVar.g(0, kVar, "GooglePlayServicesErrorDialog", 1);
            aVar.c();
        } else {
            FragmentManager fragmentManager = activity.getFragmentManager();
            c cVar = new c();
            o0.g.a.a.c.i(alertDialog, "Cannot display null dialog");
            alertDialog.setOnCancelListener(null);
            alertDialog.setOnDismissListener(null);
            cVar.f = alertDialog;
            cVar.g = onCancelListener;
            cVar.show(fragmentManager, "GooglePlayServicesErrorDialog");
        }
        return true;
    }

    @TargetApi(20)
    public final void e(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        if (i == 18) {
            new a(context).sendEmptyMessageDelayed(1, 120000);
        } else if (pendingIntent != null) {
            String d2 = i == 6 ? c.d(context, "common_google_play_services_resolution_required_title") : c.c(context, i);
            if (d2 == null) {
                d2 = context.getResources().getString(R.string.common_google_play_services_notification_ticker);
            }
            String e = i == 6 ? c.e(context, "common_google_play_services_resolution_required_text", c.a(context)) : c.b(context, i);
            Resources resources = context.getResources();
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            k kVar = new k(context, null);
            kVar.l = true;
            kVar.c(true);
            kVar.e(d2);
            j jVar = new j();
            jVar.b = k.b(e);
            kVar.i(jVar);
            if (d.h(context)) {
                o0.g.a.a.c.j(true);
                kVar.r.icon = context.getApplicationInfo().icon;
                kVar.i = 2;
                if (d.i(context)) {
                    kVar.b.add(new h(R.drawable.common_full_open_on_phone, resources.getString(R.string.common_open_on_phone), pendingIntent));
                } else {
                    kVar.f = pendingIntent;
                }
            } else {
                kVar.r.icon = 17301642;
                kVar.r.tickerText = k.b(resources.getString(R.string.common_google_play_services_notification_ticker));
                kVar.r.when = System.currentTimeMillis();
                kVar.f = pendingIntent;
                kVar.d(e);
            }
            if (d.e()) {
                o0.g.a.a.c.j(d.e());
                synchronized (c) {
                }
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                u0.e.h<String, String> hVar = c.a;
                String string = context.getResources().getString(R.string.common_google_play_services_notification_channel_name);
                if (notificationChannel == null) {
                    notificationChannel = new NotificationChannel("com.google.android.gms.availability", string, 4);
                } else {
                    if (!string.contentEquals(notificationChannel.getName())) {
                        notificationChannel.setName(string);
                    }
                    kVar.p = "com.google.android.gms.availability";
                }
                notificationManager.createNotificationChannel(notificationChannel);
                kVar.p = "com.google.android.gms.availability";
            }
            Notification a2 = kVar.a();
            if (i == 1 || i == 2 || i == 3) {
                i2 = 10436;
                i.c.set(false);
            } else {
                i2 = 39789;
            }
            notificationManager.notify(i2, a2);
        } else if (i == 6) {
            Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
        }
    }
}
