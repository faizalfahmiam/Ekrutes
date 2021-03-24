package o0.d.a.l.w;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import o0.d.a.l.b;
import o0.d.a.l.n;
import o0.d.a.l.o;
import o0.d.a.l.p;
import o0.d.a.l.q;
import o0.d.a.l.u.w;
import o0.d.a.l.w.c.d;
import o0.d.a.l.w.c.e;
import o0.d.a.l.w.c.l;
import o0.d.a.l.w.c.m;
import o0.d.a.l.w.c.r;

public abstract class a<T> implements q<ImageDecoder.Source, T> {
    public final r a = r.a();

    /* renamed from: o0.d.a.l.w.a$a  reason: collision with other inner class name */
    public class C0054a implements ImageDecoder.OnHeaderDecodedListener {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ b d;
        public final /* synthetic */ l e;
        public final /* synthetic */ p f;

        /* renamed from: o0.d.a.l.w.a$a$a  reason: collision with other inner class name */
        public class C0055a implements ImageDecoder.OnPartialImageListener {
            public C0055a(C0054a aVar) {
            }

            public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return false;
            }
        }

        public C0054a(int i, int i2, boolean z, b bVar, l lVar, p pVar) {
            this.a = i;
            this.b = i2;
            this.c = z;
            this.d = bVar;
            this.e = lVar;
            this.f = pVar;
        }

        @SuppressLint({"Override"})
        public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            ColorSpace.Named named;
            boolean z = false;
            if (a.this.a.b(this.a, this.b, this.c, false)) {
                imageDecoder.setAllocator(3);
            } else {
                imageDecoder.setAllocator(1);
            }
            if (this.d == b.PREFER_RGB_565) {
                imageDecoder.setMemorySizePolicy(0);
            }
            imageDecoder.setOnPartialImageListener(new C0055a(this));
            Size size = imageInfo.getSize();
            int i = this.a;
            if (i == Integer.MIN_VALUE) {
                i = size.getWidth();
            }
            int i2 = this.b;
            if (i2 == Integer.MIN_VALUE) {
                i2 = size.getHeight();
            }
            float b2 = this.e.b(size.getWidth(), size.getHeight(), i, i2);
            int round = Math.round(((float) size.getWidth()) * b2);
            int round2 = Math.round(((float) size.getHeight()) * b2);
            if (Log.isLoggable("ImageDecoder", 2)) {
                StringBuilder s = o0.b.a.a.a.s("Resizing from [");
                s.append(size.getWidth());
                s.append("x");
                s.append(size.getHeight());
                s.append("] to [");
                s.append(round);
                s.append("x");
                s.append(round2);
                s.append("] scaleFactor: ");
                s.append(b2);
                Log.v("ImageDecoder", s.toString());
            }
            imageDecoder.setTargetSize(round, round2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 28) {
                if (this.f == p.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) {
                    z = true;
                }
                if (z) {
                    named = ColorSpace.Named.DISPLAY_P3;
                    imageDecoder.setTargetColorSpace(ColorSpace.get(named));
                }
            } else if (i3 < 26) {
                return;
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public /* bridge */ /* synthetic */ boolean b(ImageDecoder.Source source, o oVar) {
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r13v0, resolved type: o0.d.a.l.o */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final w<T> a(ImageDecoder.Source source, int i, int i2, o oVar) {
        b bVar = (b) oVar.c(m.f);
        l lVar = (l) oVar.c(l.f);
        n<Boolean> nVar = m.i;
        boolean z = oVar.c(nVar) != null && ((Boolean) oVar.c(nVar)).booleanValue();
        d dVar = (d) this;
        Bitmap decodeBitmap = ImageDecoder.decodeBitmap(source, new C0054a(i, i2, z, bVar, lVar, (p) oVar.c(m.g)));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            StringBuilder s = o0.b.a.a.a.s("Decoded [");
            s.append(decodeBitmap.getWidth());
            s.append("x");
            s.append(decodeBitmap.getHeight());
            s.append("] for [");
            s.append(i);
            s.append("x");
            s.append(i2);
            s.append("]");
            Log.v("BitmapImageDecoder", s.toString());
        }
        return new e(decodeBitmap, dVar.b);
    }
}
