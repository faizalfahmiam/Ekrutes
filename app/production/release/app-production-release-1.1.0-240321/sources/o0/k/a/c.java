package o0.k.a;

import android.view.View;
import android.view.ViewGroup;
import com.yalantis.ucrop.UCropActivity;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import java.util.Iterator;

public class c implements View.OnClickListener {
    public final /* synthetic */ UCropActivity f;

    public c(UCropActivity uCropActivity) {
        this.f = uCropActivity;
    }

    public void onClick(View view) {
        GestureCropImageView gestureCropImageView = this.f.G;
        AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) ((ViewGroup) view).getChildAt(0);
        if (view.isSelected()) {
            if (aspectRatioTextView.i != 0.0f) {
                float f2 = aspectRatioTextView.k;
                float f3 = aspectRatioTextView.l;
                aspectRatioTextView.k = f3;
                aspectRatioTextView.l = f2;
                aspectRatioTextView.i = f3 / f2;
            }
            aspectRatioTextView.b();
        }
        gestureCropImageView.setTargetAspectRatio(aspectRatioTextView.i);
        this.f.G.setImageToWrapCropBounds(true);
        if (!view.isSelected()) {
            Iterator<ViewGroup> it = this.f.O.iterator();
            while (it.hasNext()) {
                ViewGroup next = it.next();
                next.setSelected(next == view);
            }
        }
    }
}
