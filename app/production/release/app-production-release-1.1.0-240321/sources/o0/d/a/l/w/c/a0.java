package o0.d.a.l.w.c;

import android.graphics.Bitmap;
import o0.d.a.l.o;
import o0.d.a.l.q;
import o0.d.a.l.u.w;
import o0.d.a.r.j;

public final class a0 implements q<Bitmap, Bitmap> {

    public static final class a implements w<Bitmap> {
        public final Bitmap f;

        public a(Bitmap bitmap) {
            this.f = bitmap;
        }

        @Override // o0.d.a.l.u.w
        public int b() {
            return j.d(this.f);
        }

        @Override // o0.d.a.l.u.w
        public Class<Bitmap> c() {
            return Bitmap.class;
        }

        @Override // o0.d.a.l.u.w
        public void d() {
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // o0.d.a.l.u.w
        public Bitmap get() {
            return this.f;
        }
    }

    /* Return type fixed from 'o0.d.a.l.u.w' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public w<Bitmap> a(Bitmap bitmap, int i, int i2, o oVar) {
        return new a(bitmap);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, o0.d.a.l.o] */
    @Override // o0.d.a.l.q
    public /* bridge */ /* synthetic */ boolean b(Bitmap bitmap, o oVar) {
        return true;
    }
}
