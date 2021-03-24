package o0.h.b.m;

import com.google.firebase.iid.FirebaseInstanceId;
import o0.h.b.k.a;
import o0.h.b.k.b;

public final /* synthetic */ class a1 implements b {
    public final FirebaseInstanceId.a a;

    public a1(FirebaseInstanceId.a aVar) {
        this.a = aVar;
    }

    @Override // o0.h.b.k.b
    public final void a(a aVar) {
        FirebaseInstanceId.a aVar2 = this.a;
        synchronized (aVar2) {
            if (aVar2.a()) {
                FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.this;
                b0 b0Var = FirebaseInstanceId.j;
                firebaseInstanceId.o();
            }
        }
    }
}
