package o0.h.b.m;

import com.google.firebase.iid.FirebaseInstanceId;
import o0.h.a.b.h.a;
import o0.h.a.b.h.h;

public final /* synthetic */ class u0 implements a {
    public final FirebaseInstanceId a;
    public final String b;
    public final String c;

    public u0(FirebaseInstanceId firebaseInstanceId, String str, String str2) {
        this.a = firebaseInstanceId;
        this.b = str;
        this.c = str2;
    }

    @Override // o0.h.a.b.h.a
    public final Object a(h hVar) {
        return this.a.j(this.b, this.c);
    }
}
