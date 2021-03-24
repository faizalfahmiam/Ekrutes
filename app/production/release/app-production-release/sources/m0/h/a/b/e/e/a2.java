package m0.h.a.b.e.e;

import android.net.Uri;
import s0.e.a;

public final class a2 {
    public static final a<String, Uri> a = new a<>();

    public static synchronized Uri a(String str) {
        Uri orDefault;
        synchronized (a2.class) {
            a<String, Uri> aVar = a;
            orDefault = aVar.getOrDefault(str, null);
            if (orDefault == null) {
                String valueOf = String.valueOf(Uri.encode(str));
                orDefault = Uri.parse(valueOf.length() != 0 ? "content://com.google.android.gms.phenotype/".concat(valueOf) : new String("content://com.google.android.gms.phenotype/"));
                aVar.put(str, orDefault);
            }
        }
        return orDefault;
    }
}
