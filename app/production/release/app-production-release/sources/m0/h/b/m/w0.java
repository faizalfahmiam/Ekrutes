package m0.h.b.m;

import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.CountDownLatch;
import m0.h.a.b.h.c;
import m0.h.a.b.h.h;

public final /* synthetic */ class w0 implements c {
    public final CountDownLatch a;

    public w0(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    @Override // m0.h.a.b.h.c
    public final void a(h hVar) {
        CountDownLatch countDownLatch = this.a;
        b0 b0Var = FirebaseInstanceId.j;
        countDownLatch.countDown();
    }
}
