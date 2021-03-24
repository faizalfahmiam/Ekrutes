package o0.d.a.l.w.c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import o0.d.a.l.o;
import o0.d.a.l.q;
import o0.d.a.l.u.w;

public class a<DataType> implements q<DataType, BitmapDrawable> {
    public final q<DataType, Bitmap> a;
    public final Resources b;

    public a(Resources resources, q<DataType, Bitmap> qVar) {
        this.b = resources;
        this.a = qVar;
    }

    @Override // o0.d.a.l.q
    public w<BitmapDrawable> a(DataType datatype, int i, int i2, o oVar) {
        return u.e(this.b, this.a.a(datatype, i, i2, oVar));
    }

    @Override // o0.d.a.l.q
    public boolean b(DataType datatype, o oVar) {
        return this.a.b(datatype, oVar);
    }
}
