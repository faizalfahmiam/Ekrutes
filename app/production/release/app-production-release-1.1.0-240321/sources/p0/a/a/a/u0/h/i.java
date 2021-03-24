package p0.a.a.a.u0.h;

import java.nio.ByteBuffer;

public class i {
    public static final byte[] a;

    public interface a {
        int g();
    }

    public interface b<T extends a> {
        T a(int i);
    }

    static {
        byte[] bArr = new byte[0];
        a = bArr;
        ByteBuffer.wrap(bArr);
    }
}
