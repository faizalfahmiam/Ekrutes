package com.karumi.dexter;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import s0.h.b.a;
import s0.h.b.c;

public class AndroidPermissionService {
    public int checkSelfPermission(Context context, String str) {
        return c.g(context, str);
    }

    public void requestPermissions(Activity activity, String[] strArr, int i) {
        if (activity != null) {
            a.c(activity, strArr, i);
        }
    }

    public boolean shouldShowRequestPermissionRationale(Activity activity, String str) {
        if (activity == null) {
            return false;
        }
        int i = a.b;
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }
}
