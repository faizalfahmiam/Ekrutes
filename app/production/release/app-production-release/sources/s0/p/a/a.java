package s0.p.a;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import s0.o.j;
import s0.o.y;

public abstract class a {
    public static <T extends j & y> a b(T t) {
        return new b(t, t.i());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);
}
