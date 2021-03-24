package b1;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

public interface i extends z, ReadableByteChannel {
    String I(long j);

    long J(x xVar);

    void M(long j);

    long Q();

    String R(Charset charset);

    InputStream S();

    int T(q qVar);

    void b(long j);

    f c();

    j p(long j);

    boolean r(long j);

    byte readByte();

    int readInt();

    short readShort();

    String v();

    boolean x();

    byte[] z(long j);
}
