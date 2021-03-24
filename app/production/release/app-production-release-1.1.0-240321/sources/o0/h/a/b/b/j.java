package o0.h.a.b.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import java.util.Objects;
import javax.annotation.CheckReturnValue;
import o0.h.a.b.b.m.x;

@CheckReturnValue
public class j {
    public static j b;
    public final Context a;

    public j(Context context) {
        this.a = context.getApplicationContext();
    }

    public static j a(Context context) {
        Objects.requireNonNull(context, "null reference");
        synchronized (j.class) {
            if (b == null) {
                x xVar = t.a;
                synchronized (t.class) {
                    if (t.c == null) {
                        t.c = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                b = new j(context);
            }
        }
        return b;
    }

    public static v c(PackageInfo packageInfo, v... vVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        w wVar = new w(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < vVarArr.length; i++) {
            if (vVarArr[i].equals(wVar)) {
                return vVarArr[i];
            }
        }
        return null;
    }

    public static boolean d(PackageInfo packageInfo, boolean z) {
        v vVar;
        if (!(packageInfo == null || packageInfo.signatures == null)) {
            if (z) {
                vVar = c(packageInfo, y.a);
            } else {
                vVar = c(packageInfo, y.a[0]);
            }
            if (vVar != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b0 A[LOOP:0: B:5:0x001b->B:45:0x00b0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ba A[EDGE_INSN: B:58:0x00ba->B:47:0x00ba ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(int r11) {
        /*
        // Method dump skipped, instructions count: 223
        */
        throw new UnsupportedOperationException("Method not decompiled: o0.h.a.b.b.j.b(int):boolean");
    }
}
