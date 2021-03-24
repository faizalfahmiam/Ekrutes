package b1;

import java.nio.channels.WritableByteChannel;

public interface h extends x, WritableByteChannel {
    h C(byte[] bArr);

    h E(j jVar);

    h F();

    h O(String str);

    h P(long j);

    f c();

    h e(byte[] bArr, int i, int i2);

    @Override // b1.x, java.io.Flushable
    void flush();

    long n(z zVar);

    h o(long j);

    h q(int i);

    h s(int i);

    h y(int i);
}
