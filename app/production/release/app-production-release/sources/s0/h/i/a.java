package s0.h.i;

import android.util.Log;
import java.io.Writer;

@Deprecated
public class a extends Writer {
    public final String f;
    public StringBuilder g = new StringBuilder(128);

    public a(String str) {
        this.f = str;
    }

    public final void a() {
        if (this.g.length() > 0) {
            Log.d(this.f, this.g.toString());
            StringBuilder sb = this.g;
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Closeable, java.io.Writer, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                a();
            } else {
                this.g.append(c);
            }
        }
    }
}
