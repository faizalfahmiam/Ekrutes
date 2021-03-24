package m0.h.b.m;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.Callable;

public final /* synthetic */ class n0 implements Callable {
    public final Context f;
    public final Intent g;

    public n0(Context context, Intent intent) {
        this.f = context;
        this.g = intent;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        int i;
        ComponentName componentName;
        Context context = this.f;
        Intent intent = this.g;
        y a = y.a();
        Objects.requireNonNull(a);
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Starting service");
        }
        a.d.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        synchronized (a) {
            String str2 = a.a;
            if (str2 == null) {
                ResolveInfo resolveService = context.getPackageManager().resolveService(intent2, 0);
                str = null;
                if (resolveService != null) {
                    ServiceInfo serviceInfo = resolveService.serviceInfo;
                    if (serviceInfo != null) {
                        if (context.getPackageName().equals(serviceInfo.packageName)) {
                            String str3 = serviceInfo.name;
                            if (str3 != null) {
                                if (str3.startsWith(".")) {
                                    String valueOf = String.valueOf(context.getPackageName());
                                    String valueOf2 = String.valueOf(serviceInfo.name);
                                    str2 = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                                } else {
                                    str2 = serviceInfo.name;
                                }
                                a.a = str2;
                            }
                        }
                        String str4 = serviceInfo.packageName;
                        String str5 = serviceInfo.name;
                        StringBuilder sb = new StringBuilder(String.valueOf(str4).length() + 94 + String.valueOf(str5).length());
                        sb.append("Error resolving target intent service, skipping classname enforcement. Resolved service was: ");
                        sb.append(str4);
                        sb.append("/");
                        sb.append(str5);
                        Log.e("FirebaseInstanceId", sb.toString());
                    }
                }
                Log.e("FirebaseInstanceId", "Failed to resolve target intent service, skipping classname enforcement");
            }
            str = str2;
        }
        if (str != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", str.length() != 0 ? "Restricting intent to a specific service: ".concat(str) : new String("Restricting intent to a specific service: "));
            }
            intent2.setClassName(context.getPackageName(), str);
        }
        try {
            if (a.b(context)) {
                componentName = g0.a(context, intent2);
            } else {
                componentName = context.startService(intent2);
                Log.d("FirebaseInstanceId", "Missing wake lock permission, service start may be delayed");
            }
            if (componentName == null) {
                Log.e("FirebaseInstanceId", "Error while delivering the message: ServiceIntent not found.");
                i = 404;
            } else {
                i = -1;
            }
        } catch (SecurityException e) {
            Log.e("FirebaseInstanceId", "Error while delivering the message to the serviceIntent", e);
            i = 401;
        } catch (IllegalStateException e2) {
            String valueOf3 = String.valueOf(e2);
            StringBuilder sb2 = new StringBuilder(valueOf3.length() + 45);
            sb2.append("Failed to start service while in background: ");
            sb2.append(valueOf3);
            Log.e("FirebaseInstanceId", sb2.toString());
            i = 402;
        }
        return Integer.valueOf(i);
    }
}
