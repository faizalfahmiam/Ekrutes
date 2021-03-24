package o0.d.a.l;

import java.nio.charset.Charset;
import java.security.MessageDigest;

public interface m {
    public static final Charset a = Charset.forName("UTF-8");

    void b(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
