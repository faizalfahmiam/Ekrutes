package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import java.util.concurrent.ExecutorService;
import o0.h.b.m.b1;
import o0.h.b.m.c;
import o0.h.b.m.h1;
import o0.h.b.m.r0;
import u0.n.a.a;

public final class FirebaseInstanceIdReceiver extends a {
    public static final /* synthetic */ int d = 0;
    public final ExecutorService c = r0.a();

    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            Parcelable parcelableExtra = intent.getParcelableExtra("wrapped_intent");
            Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
            if (intent2 != null) {
                intent = intent2;
            }
            intent.setComponent(null);
            intent.setPackage(context.getPackageName());
            ("google.com/iid".equals(intent.getStringExtra("from")) ? new h1(this.c) : new c(context, this.c)).a(intent).b(this.c, new b1(isOrderedBroadcast(), goAsync()));
        }
    }
}
