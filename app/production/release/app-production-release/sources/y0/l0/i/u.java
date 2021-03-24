package y0.l0.i;

import java.io.IOException;
import n0.z.c.i;

public final class u extends IOException {
    public final b f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u(b bVar) {
        super("stream was reset: " + bVar);
        if (bVar != null) {
            this.f = bVar;
            return;
        }
        i.f("errorCode");
        throw null;
    }
}
