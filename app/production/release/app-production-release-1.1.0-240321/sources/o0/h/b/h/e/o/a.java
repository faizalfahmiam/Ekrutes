package o0.h.b.h.e.o;

import java.io.File;
import java.io.FilenameFilter;
import java.nio.charset.Charset;

public final /* synthetic */ class a implements FilenameFilter {
    public final String a;

    public a(String str) {
        this.a = str;
    }

    public boolean accept(File file, String str) {
        String str2 = this.a;
        Charset charset = g.g;
        return str.startsWith(str2);
    }
}
