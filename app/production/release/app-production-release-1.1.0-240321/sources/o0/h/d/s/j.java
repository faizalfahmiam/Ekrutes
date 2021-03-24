package o0.h.d.s;

import java.nio.charset.Charset;

public final class j {
    public static final String a;
    public static final boolean b;

    static {
        String name = Charset.defaultCharset().name();
        a = name;
        b = "SJIS".equalsIgnoreCase(name) || "EUC_JP".equalsIgnoreCase(name);
    }
}
