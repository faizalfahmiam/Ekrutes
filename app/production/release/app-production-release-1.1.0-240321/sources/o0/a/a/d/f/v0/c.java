package o0.a.a.d.f.v0;

import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.csdev.ekrutes.data.model.Auth;
import com.csdev.ekrutes.industriui.editprofiletalent.cv.ProfileCvActivity;
import com.karumi.dexter.R;
import p0.z.c.i;
import u0.o.p;

public final class c<T> implements p<Auth> {
    public final /* synthetic */ ProfileCvActivity a;

    public c(ProfileCvActivity profileCvActivity) {
        this.a = profileCvActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(Auth auth) {
        Auth auth2 = auth;
        if (auth2.getUrlCv() != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) this.a.y(R.id.cv_adacv);
            i.b(constraintLayout, "cv_adacv");
            constraintLayout.setVisibility(0);
            ConstraintLayout constraintLayout2 = (ConstraintLayout) this.a.y(R.id.cv_upload);
            i.b(constraintLayout2, "cv_upload");
            constraintLayout2.setVisibility(8);
            TextView textView = (TextView) this.a.y(R.id.tv_urlcv);
            i.b(textView, "tv_urlcv");
            textView.setText(auth2.getNamaCv());
            this.a.v = auth2.getUrlCv().toString();
            return;
        }
        ConstraintLayout constraintLayout3 = (ConstraintLayout) this.a.y(R.id.cv_adacv);
        i.b(constraintLayout3, "cv_adacv");
        constraintLayout3.setVisibility(8);
        ConstraintLayout constraintLayout4 = (ConstraintLayout) this.a.y(R.id.cv_upload);
        i.b(constraintLayout4, "cv_upload");
        constraintLayout4.setVisibility(0);
    }
}
