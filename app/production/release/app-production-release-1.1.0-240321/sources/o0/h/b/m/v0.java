package o0.h.b.m;

import com.google.firebase.iid.FirebaseInstanceId;

public final /* synthetic */ class v0 implements Runnable {
    public final FirebaseInstanceId f;

    public v0(FirebaseInstanceId firebaseInstanceId) {
        this.f = firebaseInstanceId;
    }

    public final void run() {
        FirebaseInstanceId firebaseInstanceId = this.f;
        if (firebaseInstanceId.h.a()) {
            firebaseInstanceId.o();
        }
    }
}
