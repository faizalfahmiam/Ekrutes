package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import m0.h.a.b.b.e;
import m0.h.a.b.b.l.c.b;

@KeepName
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {
    public static final /* synthetic */ int g = 0;
    public int f = 0;

    public void onActivityResult(int i, int i2, Intent intent) {
        b bVar;
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f = 0;
            setResult(i2, intent);
            if (booleanExtra) {
                synchronized (b.l) {
                    if (b.m == null) {
                        HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                        handlerThread.start();
                        Looper looper = handlerThread.getLooper();
                        Context applicationContext = getApplicationContext();
                        Object obj = e.c;
                        b.m = new b(applicationContext, looper, e.d);
                    }
                    bVar = b.m;
                }
                if (i2 == -1) {
                    Handler handler = bVar.i;
                    handler.sendMessage(handler.obtainMessage(3));
                } else if (i2 == 0) {
                    m0.h.a.b.b.b bVar2 = new m0.h.a.b.b.b(13, null);
                    int intExtra = getIntent().getIntExtra("failing_client_id", -1);
                    if (!bVar.b(bVar2, intExtra)) {
                        Handler handler2 = bVar.i;
                        handler2.sendMessage(handler2.obtainMessage(5, intExtra, 0, bVar2));
                    }
                }
            }
        } else if (i == 2) {
            this.f = 0;
            setResult(i2, intent);
        }
        finish();
    }

    public void onCancel(DialogInterface dialogInterface) {
        this.f = 0;
        setResult(0);
        finish();
    }

    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f = bundle.getInt("resolution");
        }
        if (this.f != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                str = "Activity started without extras";
            } else {
                PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
                Integer num = (Integer) extras.get("error_code");
                if (pendingIntent == null && num == null) {
                    str = "Activity started without resolution";
                } else if (pendingIntent != null) {
                    try {
                        startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                        this.f = 1;
                        return;
                    } catch (IntentSender.SendIntentException e) {
                        Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e);
                    }
                } else {
                    Object obj = e.c;
                    e.d.d(this, num.intValue(), 2, this);
                    this.f = 1;
                    return;
                }
            }
            Log.e("GoogleApiActivity", str);
            finish();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f);
        super.onSaveInstanceState(bundle);
    }
}
