package m0.a.a.d.e.x0;

import android.content.DialogInterface;
import com.csdev.ekrutes.industriui.editprofiletalent.informasipribadi.ProfileInformasiPribadiActivity;
import com.karumi.dexter.R;
import java.io.File;
import m0.g.a.a.b;
import m0.g.a.a.d.a;
import n0.z.c.i;

public final class d implements DialogInterface.OnClickListener {
    public final /* synthetic */ ProfileInformasiPribadiActivity f;

    public d(ProfileInformasiPribadiActivity profileInformasiPribadiActivity) {
        this.f = profileInformasiPribadiActivity;
    }

    public final void onClick(DialogInterface dialogInterface, int i) {
        ProfileInformasiPribadiActivity profileInformasiPribadiActivity = this.f;
        if (i == 0) {
            b bVar = new b(profileInformasiPribadiActivity);
            bVar.c = true;
            bVar.a = a.GALLERY;
            bVar.b = new String[]{"image/png", "image/jpg", "image/jpeg"};
            bVar.d = 1080;
            bVar.e = 1920;
            bVar.a(R.styleable.AppCompatTheme_textAppearanceListItemSecondary);
            return;
        }
        b bVar2 = new b(profileInformasiPribadiActivity);
        bVar2.a = a.CAMERA;
        bVar2.f = ((long) 1024) * 1024;
        File externalFilesDir = profileInformasiPribadiActivity.getExternalFilesDir("ImagePicker");
        if (externalFilesDir != null) {
            i.b(externalFilesDir, "getExternalFilesDir(\"ImagePicker\")!!");
            bVar2.g = externalFilesDir.getAbsolutePath();
            bVar2.a(R.styleable.AppCompatTheme_textAppearanceListItemSmall);
            return;
        }
        i.e();
        throw null;
    }
}
