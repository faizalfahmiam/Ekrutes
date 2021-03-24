package m0.h.b.h.e.k;

import android.os.Bundle;
import java.util.concurrent.Callable;

public class w implements Callable<Void> {
    public final /* synthetic */ long f;
    public final /* synthetic */ t g;

    public w(t tVar, long j) {
        this.g = tVar;
        this.f = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public Void call() {
        Bundle bundle = new Bundle();
        bundle.putInt("fatal", 1);
        bundle.putLong("timestamp", this.f);
        this.g.r.a("_ae", bundle);
        return null;
    }
}
