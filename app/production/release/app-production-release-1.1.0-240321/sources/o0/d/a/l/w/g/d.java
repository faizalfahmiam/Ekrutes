package o0.d.a.l.w.g;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import o0.d.a.l.c;
import o0.d.a.l.o;
import o0.d.a.l.r;
import o0.d.a.l.u.w;
import o0.d.a.r.a;

public class d implements r<c> {
    @Override // o0.d.a.l.d
    public boolean a(Object obj, File file, o oVar) {
        try {
            a.b(((c) ((w) obj).get()).f.a.a.g().asReadOnlyBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }

    @Override // o0.d.a.l.r
    public c b(o oVar) {
        return c.SOURCE;
    }
}
