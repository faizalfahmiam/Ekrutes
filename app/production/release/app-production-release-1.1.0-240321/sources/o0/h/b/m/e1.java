package o0.h.b.m;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import o0.h.a.b.h.a;
import o0.h.a.b.h.h;

public final /* synthetic */ class e1 implements a {
    public e1(d1 d1Var) {
    }

    @Override // o0.h.a.b.h.a
    public final Object a(h hVar) {
        Bundle bundle = (Bundle) hVar.j(IOException.class);
        if (bundle != null) {
            String string = bundle.getString("registration_id");
            if (string != null) {
                return string;
            }
            String string2 = bundle.getString("unregistered");
            if (string2 != null) {
                return string2;
            }
            String string3 = bundle.getString("error");
            if ("RST".equals(string3)) {
                throw new IOException("INSTANCE_ID_RESET");
            } else if (string3 != null) {
                throw new IOException(string3);
            } else {
                String valueOf = String.valueOf(bundle);
                StringBuilder sb = new StringBuilder(valueOf.length() + 21);
                sb.append("Unexpected response: ");
                sb.append(valueOf);
                Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
                throw new IOException("SERVICE_NOT_AVAILABLE");
            }
        } else {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
    }
}
