package m0.h.b.h.e.k;

import java.io.File;
import java.io.FilenameFilter;
import java.util.Set;

public class p implements FilenameFilter {
    public final /* synthetic */ Set a;

    public p(t tVar, Set set) {
        this.a = set;
    }

    public boolean accept(File file, String str) {
        if (str.length() < 35) {
            return false;
        }
        return this.a.contains(str.substring(0, 35));
    }
}
