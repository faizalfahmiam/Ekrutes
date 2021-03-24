package m0.h.b.h.e.k;

import java.io.File;
import java.io.IOException;
import m0.b.a.a.a;
import m0.h.b.h.e.b;
import m0.h.b.h.e.o.h;

public class i0 {
    public final String a;
    public final h b;

    public i0(String str, h hVar) {
        this.a = str;
        this.b = hVar;
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (IOException e) {
            b bVar = b.a;
            StringBuilder s = a.s("Error creating marker: ");
            s.append(this.a);
            bVar.e(s.toString(), e);
            return false;
        }
    }

    public final File b() {
        return new File(this.b.a(), this.a);
    }
}
