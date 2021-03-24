package n0.d0;

import java.nio.charset.Charset;
import n0.z.c.i;

public final class a {
    public static final Charset a;
    public static Charset b;
    public static Charset c;
    public static final a d = null;

    static {
        Charset forName = Charset.forName("UTF-8");
        i.b(forName, "Charset.forName(\"UTF-8\")");
        a = forName;
        i.b(Charset.forName("UTF-16"), "Charset.forName(\"UTF-16\")");
        i.b(Charset.forName("UTF-16BE"), "Charset.forName(\"UTF-16BE\")");
        i.b(Charset.forName("UTF-16LE"), "Charset.forName(\"UTF-16LE\")");
        i.b(Charset.forName("US-ASCII"), "Charset.forName(\"US-ASCII\")");
        i.b(Charset.forName("ISO-8859-1"), "Charset.forName(\"ISO-8859-1\")");
    }
}
