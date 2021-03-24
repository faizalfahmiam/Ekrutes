package m0.h.a.b.b.l.c;

import android.os.Handler;
import m0.h.a.b.b.l.c.a;

public final class h implements a.AbstractC0059a {
    public final /* synthetic */ b a;

    public h(b bVar) {
        this.a = bVar;
    }

    @Override // m0.h.a.b.b.l.c.a.AbstractC0059a
    public final void a(boolean z) {
        Handler handler = this.a.i;
        handler.sendMessage(handler.obtainMessage(1, Boolean.valueOf(z)));
    }
}
