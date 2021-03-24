package m0.h.a.b.e.e;

import java.io.IOException;

public class n4 extends IOException {
    public static final /* synthetic */ int f = 0;

    public n4(String str) {
        super(str);
    }

    public static n4 a() {
        return new n4("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static n4 b() {
        return new n4("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static n4 c() {
        return new n4("Protocol message contained an invalid tag (zero).");
    }

    public static n4 d() {
        return new n4("Failed to parse the message.");
    }

    public static n4 e() {
        return new n4("Protocol message had invalid UTF-8.");
    }
}
