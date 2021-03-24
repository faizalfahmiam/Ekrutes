package m0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import m0.d.a.l.h;
import m0.d.a.l.j;
import m0.d.a.l.t.k;
import m0.d.a.l.t.m;
import s0.x.f;

public interface s {

    public static final class a implements s {
        public final k a;
        public final m0.d.a.l.u.c0.b b;
        public final List<ImageHeaderParser> c;

        public a(InputStream inputStream, List<ImageHeaderParser> list, m0.d.a.l.u.c0.b bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.b = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.c = list;
            this.a = new k(inputStream, bVar);
        }

        @Override // m0.d.a.l.w.c.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.a.a(), null, options);
        }

        @Override // m0.d.a.l.w.c.s
        public void b() {
            w wVar = this.a.a;
            synchronized (wVar) {
                wVar.h = wVar.f.length;
            }
        }

        @Override // m0.d.a.l.w.c.s
        public int c() {
            return f.b(this.c, this.a.a(), this.b);
        }

        @Override // m0.d.a.l.w.c.s
        public ImageHeaderParser.ImageType d() {
            return f.d(this.c, this.a.a(), this.b);
        }
    }

    public static final class b implements s {
        public final m0.d.a.l.u.c0.b a;
        public final List<ImageHeaderParser> b;
        public final m c;

        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, m0.d.a.l.u.c0.b bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.a = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.b = list;
            this.c = new m(parcelFileDescriptor);
        }

        @Override // m0.d.a.l.w.c.s
        public Bitmap a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.c.a().getFileDescriptor(), null, options);
        }

        @Override // m0.d.a.l.w.c.s
        public void b() {
        }

        @Override // m0.d.a.l.w.c.s
        public int c() {
            return f.c(this.b, new j(this.c, this.a));
        }

        @Override // m0.d.a.l.w.c.s
        public ImageHeaderParser.ImageType d() {
            return f.e(this.b, new h(this.c, this.a));
        }
    }

    Bitmap a(BitmapFactory.Options options);

    void b();

    int c();

    ImageHeaderParser.ImageType d();
}
