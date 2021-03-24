package o0.h.b.q;

import com.google.firebase.messaging.FirebaseMessaging;
import o0.h.a.b.h.e;

public final /* synthetic */ class p implements e {
    public final FirebaseMessaging a;

    public p(FirebaseMessaging firebaseMessaging) {
        this.a = firebaseMessaging;
    }

    @Override // o0.h.a.b.h.e
    public final void c(Object obj) {
        boolean z;
        e eVar = (e) obj;
        if (this.a.b.h.a()) {
            if (eVar.h.a() != null) {
                synchronized (eVar) {
                    z = eVar.g;
                }
                if (!z) {
                    eVar.b(0);
                }
            }
        }
    }
}
