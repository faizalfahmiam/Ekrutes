package o0.a.a.d.f.v0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.csdev.ekrutes.industriui.editprofiletalent.cv.ProfileCvActivity;
import o0.a.a.d.f.i;
import o0.a.a.d.f.j;
import o0.a.a.e.f;

public final class a implements View.OnClickListener {
    public final /* synthetic */ ProfileCvActivity f;

    /* renamed from: o0.a.a.d.f.v0.a$a  reason: collision with other inner class name */
    public static final class DialogInterface$OnClickListenerC0030a implements DialogInterface.OnClickListener {
        public final /* synthetic */ a f;

        public DialogInterface$OnClickListenerC0030a(a aVar) {
            this.f = aVar;
        }

        public final void onClick(DialogInterface dialogInterface, int i) {
            ProfileCvActivity profileCvActivity = this.f.f;
            int i2 = ProfileCvActivity.x;
            EditProfileTalentViewModel z = profileCvActivity.z();
            z.m.i(o0.a.a.b.c.a.f);
            x0.a.j.a i3 = z.i();
            o0.a.a.b.d.a aVar = z.t;
            String str = z.s;
            if (str != null) {
                f.e(i3, aVar.a.a.p(str), new i(z), null, new j(z), 4);
            } else {
                p0.z.c.i.f("token");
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
        builder.setPositiveButton("Iya", new DialogInterface$OnClickListenerC0030a(this));
        builder.setNegativeButton("Tidak", b.f);
        builder.show();
    }
}
