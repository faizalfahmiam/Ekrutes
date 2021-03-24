package o0.h.b.h.e.o;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

public final /* synthetic */ class f implements FilenameFilter {
    public static final f a = new f();

    public boolean accept(File file, String str) {
        Charset charset = g.g;
        return str.startsWith("event");
    }
}
