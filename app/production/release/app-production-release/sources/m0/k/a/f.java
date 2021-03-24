package m0.k.a;

import android.view.View;
import com.yalantis.ucrop.UCropActivity;

public class f implements View.OnClickListener {
    public final /* synthetic */ UCropActivity f;

    public f(UCropActivity uCropActivity) {
        this.f = uCropActivity;
    }

    public void onClick(View view) {
        UCropActivity uCropActivity = this.f;
        uCropActivity.G.k((float) 90);
        uCropActivity.G.setImageToWrapCropBounds(true);
    }
}
