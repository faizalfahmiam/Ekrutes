package m0.h.b.h.e.k;

import java.io.File;
import java.util.HashSet;
import java.util.Objects;
import m0.h.b.h.e.b;
import m0.h.b.h.e.k.t;

public class o implements Runnable {
    public final /* synthetic */ t f;

    public o(t tVar) {
        this.f = tVar;
    }

    public void run() {
        t tVar = this.f;
        File[] q = tVar.q(new t.i());
        Objects.requireNonNull(tVar);
        b bVar = b.a;
        HashSet hashSet = new HashSet();
        for (File file : q) {
            bVar.b("Found invalid session part file: " + file);
            hashSet.add(t.n(file));
        }
        if (!hashSet.isEmpty()) {
            File[] q2 = tVar.q(new p(tVar, hashSet));
            for (File file2 : q2) {
                bVar.b("Deleting invalid session file: " + file2);
                file2.delete();
            }
        }
    }
}
