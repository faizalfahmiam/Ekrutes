package o0.k.a;

import android.view.View;
import com.yalantis.ucrop.UCropActivity;
import com.yalantis.ucrop.view.GestureCropImageView;

public class e implements View.OnClickListener {
    public final /* synthetic */ UCropActivity f;

    public e(UCropActivity uCropActivity) {
        this.f = uCropActivity;
    }

    public void onClick(View view) {
        UCropActivity uCropActivity = this.f;
        GestureCropImageView gestureCropImageView = uCropActivity.G;
        gestureCropImageView.k(-gestureCropImageView.getCurrentAngle());
        uCropActivity.G.setImageToWrapCropBounds(true);
    }
}
