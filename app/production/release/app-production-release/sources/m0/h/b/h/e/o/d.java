package m0.h.b.h.e.o;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Comparator;

public final /* synthetic */ class d implements Comparator {
    public static final d f = new d();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Charset charset = g.g;
        String name = ((File) obj).getName();
        int i = g.h;
        return name.substring(0, i).compareTo(((File) obj2).getName().substring(0, i));
    }
}
