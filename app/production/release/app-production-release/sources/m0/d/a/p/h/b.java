package m0.d.a.p.h;

import android.graphics.Bitmap;
import android.widget.ImageView;

public class b extends e<Bitmap> {
    public b(ImageView imageView) {
        super(imageView);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.p.h.e
    public void l(Bitmap bitmap) {
        ((ImageView) this.f).setImageBitmap(bitmap);
    }
}
