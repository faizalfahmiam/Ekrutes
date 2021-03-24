package o0.d.a.p.h;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

public class d extends e<Drawable> {
    public d(ImageView imageView) {
        super(imageView);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // o0.d.a.p.h.e
    public void l(Drawable drawable) {
        ((ImageView) this.f).setImageDrawable(drawable);
    }
}
