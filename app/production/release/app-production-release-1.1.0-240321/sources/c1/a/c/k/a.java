package c1.a.c.k;

import java.io.PrintStream;
import p0.z.c.i;

public final class a extends c {
    public a() {
        super(b.NONE);
    }

    @Override // c1.a.c.k.c
    public void f(b bVar, String str) {
        if (bVar == null) {
            i.f("level");
            throw null;
        } else if (str != null) {
            PrintStream printStream = System.err;
            printStream.println("should not see this - " + bVar + " - " + str);
        } else {
            i.f("msg");
            throw null;
        }
    }
}
