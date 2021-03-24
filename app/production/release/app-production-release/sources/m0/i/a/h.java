package m0.i.a;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Objects;

public class h implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final x f;
    public final WeakReference<ImageView> g;
    public e h;

    public boolean onPreDraw() {
        ImageView imageView = this.g.get();
        if (imageView == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        if (width > 0 && height > 0) {
            imageView.removeOnAttachStateChangeListener(this);
            viewTreeObserver.removeOnPreDrawListener(this);
            this.g.clear();
            x xVar = this.f;
            Objects.requireNonNull(xVar);
            xVar.b.a(width, height);
            xVar.a(imageView, this.h);
        }
        return true;
    }

    public void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this);
    }
}
