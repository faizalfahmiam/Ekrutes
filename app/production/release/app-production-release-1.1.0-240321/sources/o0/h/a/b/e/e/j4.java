package o0.h.a.b.e.e;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;
import o0.h.a.b.e.e.g4;

public final class j4 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        int i = length + 0;
        if (length < 0) {
            throw n4.b();
        } else if (length + 0 <= Integer.MAX_VALUE) {
            int i2 = i + 0 + 0;
        } else {
            try {
                throw n4.a();
            } catch (n4 e) {
                throw new IllegalArgumentException(e);
            }
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static int b(boolean z) {
        return z ? 1231 : 1237;
    }

    public static Object c(Object obj, Object obj2) {
        o5 o5Var = (o5) obj2;
        w2 w2Var = (w2) ((o5) obj).j();
        Objects.requireNonNull(w2Var);
        g4.a aVar = (g4.a) w2Var;
        if (aVar.f.getClass().isInstance(o5Var)) {
            aVar.n((g4) ((x2) o5Var));
            return aVar.q();
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
