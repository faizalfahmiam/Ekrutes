package o0.h.b.h.e.o;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;

public final /* synthetic */ class e implements Comparator {
    public static final e f = new e();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Charset charset = g.g;
        return ((File) obj2).getName().compareTo(((File) obj).getName());
    }
}
