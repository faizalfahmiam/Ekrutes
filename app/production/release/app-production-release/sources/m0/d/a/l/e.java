package m0.d.a.l;

import java.io.IOException;
import m0.b.a.a.a;

public final class e extends IOException {
    public e(int i) {
        super(a.c("Http request failed with status code: ", i), null);
    }

    public e(String str) {
        super(str, null);
    }

    public e(String str, int i) {
        super(str, null);
    }
}
