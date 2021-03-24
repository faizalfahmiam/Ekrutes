package o0.h.b.q;

import android.content.Intent;
import o0.h.a.b.h.i;

public final /* synthetic */ class n implements Runnable {
    public final l f;
    public final Intent g;
    public final i h;

    public n(l lVar, Intent intent, i iVar) {
        this.f = lVar;
        this.g = intent;
        this.h = iVar;
    }

    public final void run() {
        l lVar = this.f;
        Intent intent = this.g;
        i iVar = this.h;
        try {
            lVar.b(intent);
        } finally {
            iVar.a.p(null);
        }
    }
}
