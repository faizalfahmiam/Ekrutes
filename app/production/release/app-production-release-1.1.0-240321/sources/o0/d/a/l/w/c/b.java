package o0.d.a.l.w.c;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import o0.d.a.l.c;
import o0.d.a.l.o;
import o0.d.a.l.r;
import o0.d.a.l.u.c0.d;
import o0.d.a.l.u.w;

public class b implements r<BitmapDrawable> {
    public final d a;
    public final r<Bitmap> b;

    public b(d dVar, r<Bitmap> rVar) {
        this.a = dVar;
        this.b = rVar;
    }

    @Override // o0.d.a.l.d
    public boolean a(Object obj, File file, o oVar) {
        return this.b.a(new e(((BitmapDrawable) ((w) obj).get()).getBitmap(), this.a), file, oVar);
    }

    @Override // o0.d.a.l.r
    public c b(o oVar) {
        return this.b.b(oVar);
    }
}
