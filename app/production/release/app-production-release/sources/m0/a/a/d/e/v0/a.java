package m0.a.a.d.e.v0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.cv.ProfileCvActivity;
import m0.a.a.d.e.i;
import m0.a.a.d.e.j;
import m0.a.a.e.f;

public final class a implements View.OnClickListener {
    public final /* synthetic */ ProfileCvActivity f;

    /* renamed from: m0.a.a.d.e.v0.a$a  reason: collision with other inner class name */
    public static final class DialogInterface$OnClickListenerC0016a implements DialogInterface.OnClickListener {
        public final /* synthetic */ a f;

        public DialogInterface$OnClickListenerC0016a(a aVar) {
            this.f = aVar;
        }

        public final void onClick(DialogInterface dialogInterface, int i) {
            ProfileCvActivity profileCvActivity = this.f.f;
            int i2 = ProfileCvActivity.x;
            EditProfileTalentViewModel z = profileCvActivity.z();
            z.m.i(m0.a.a.b.c.a.f);
            v0.a.j.a i3 = z.i();
            m0.a.a.b.d.a aVar = z.t;
            String str = z.s;
            if (str != null) {
                f.e(i3, aVar.a.a.p(str), new i(z), null, new j(z), 4);
            } else {
                n0.z.c.i.f("token");
                throw null;
            }
        }
    }

    public static final class b implements DialogInterface.OnClickListener {
        public static final b f = new b();

        public final void onClick(DialogInterface dialogInterface, int i) {
        }
    }

    public a(ProfileCvActivity profileCvActivity) {
        this.f = profileCvActivity;
    }

    public final void onClick(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f);
        builder.setTitle("Pemberitahuan");
        builder.setMessage("Apakah anda yakin akan menghapus/memperbaharui CV?");
        builder.setPositiveButton("Iya", new DialogInterface$OnClickListenerC0016a(this));
        builder.setNegativeButton("Tidak", b.f);
        builder.show();
    }
}
