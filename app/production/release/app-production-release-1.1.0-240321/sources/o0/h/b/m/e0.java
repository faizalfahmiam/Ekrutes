package o0.h.b.m;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.IOException;
import o0.h.b.c;

public final class e0 implements Runnable {
    public final long f;
    public final PowerManager.WakeLock g;
    public final FirebaseInstanceId h;

    public e0(FirebaseInstanceId firebaseInstanceId, long j) {
        this.h = firebaseInstanceId;
        this.f = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) a().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.g = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final Context a() {
        c cVar = this.h.b;
        cVar.a();
        return cVar.a;
    }

    public final boolean b() {
        ConnectivityManager connectivityManager = (ConnectivityManager) a().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean c() {
        String str;
        FirebaseInstanceId firebaseInstanceId = this.h;
        a0 k = firebaseInstanceId.k(r.b(firebaseInstanceId.b), "*");
        boolean z = true;
        if (!this.h.i(k)) {
            return true;
        }
        try {
            String l = this.h.l();
            if (l == null) {
                Log.e("FirebaseInstanceId", "Token retrieval failed: null");
                return false;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "Token successfully retrieved");
            }
            if (k == null || !l.equals(k.a)) {
                c cVar = this.h.b;
                cVar.a();
                if ("[DEFAULT]".equals(cVar.b)) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        c cVar2 = this.h.b;
                        cVar2.a();
                        String valueOf = String.valueOf(cVar2.b);
                        Log.d("FirebaseInstanceId", valueOf.length() != 0 ? "Invoking onNewToken for app: ".concat(valueOf) : new String("Invoking onNewToken for app: "));
                    }
                    Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                    intent.putExtra("token", l);
                    Context a = a();
                    Intent intent2 = new Intent(a, FirebaseInstanceIdReceiver.class);
                    intent2.setAction("com.google.firebase.MESSAGING_EVENT");
                    intent2.putExtra("wrapped_intent", intent);
                    a.sendBroadcast(intent2);
                }
            }
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                z = false;
            }
            if (z) {
                String message2 = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message2).length() + 52);
                sb.append("Token retrieval failed: ");
                sb.append(message2);
                sb.append(". Will retry token retrieval");
                str = sb.toString();
            } else if (e.getMessage() == null) {
                str = "Token retrieval failed without exception message. Will retry token retrieval";
            } else {
                throw e;
            }
            Log.w("FirebaseInstanceId", str);
            return false;
        } catch (SecurityException unused) {
            str = "Token retrieval failed with SecurityException. Will retry token retrieval";
            Log.w("FirebaseInstanceId", str);
            return false;
        }
    }

    @SuppressLint({"Wakelock"})
    public final void run() {
        if (y.a().b(a())) {
            this.g.acquire();
        }
        try {
            boolean z = true;
            this.h.h(true);
            if (this.h.c.c() == 0) {
                z = false;
            }
            if (!z) {
                this.h.h(false);
                if (y.a().b(a())) {
                    this.g.release();
                }
            } else if (!y.a().c(a()) || b()) {
                if (c()) {
                    this.h.h(false);
                } else {
                    this.h.e(this.f);
                }
                if (!y.a().b(a())) {
                    return;
                }
                this.g.release();
            } else {
                new d0(this).a();
                if (y.a().b(a())) {
                    this.g.release();
                }
            }
        } catch (IOException e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 93);
            sb.append("Topic sync or token retrieval failed on hard failure exceptions: ");
            sb.append(message);
            sb.append(". Won't retry the operation.");
            Log.e("FirebaseInstanceId", sb.toString());
            this.h.h(false);
            if (!y.a().b(a())) {
            }
        } catch (Throwable th) {
            if (y.a().b(a())) {
                this.g.release();
            }
            throw th;
        }
    }
}
