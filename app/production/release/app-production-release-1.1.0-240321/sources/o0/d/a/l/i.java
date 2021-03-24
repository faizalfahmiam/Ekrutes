package o0.d.a.l;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import o0.d.a.l.u.c0.b;

public class i implements k {
    public final /* synthetic */ InputStream a;
    public final /* synthetic */ b b;

    public i(InputStream inputStream, b bVar) {
        this.a = inputStream;
        this.b = bVar;
    }

    @Override // o0.d.a.l.k
    public int a(ImageHeaderParser imageHeaderParser) {
        try {
            return imageHeaderParser.b(this.a, this.b);
        } finally {
            this.a.reset();
        }
    }
}
