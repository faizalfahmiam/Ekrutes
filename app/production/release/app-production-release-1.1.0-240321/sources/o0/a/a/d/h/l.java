package o0.a.a.d.h;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.csdev.ekrutes.industriui.jobtalent.JobTalentViewModel;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import o0.b.a.a.a;

public final class l implements TextView.OnEditorActionListener {
    public final /* synthetic */ c a;

    public l(c cVar) {
        this.a = cVar;
    }

    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String str;
        String str2;
        JobTalentViewModel jobTalentViewModel;
        String str3;
        String str4;
        if (i != 3) {
            return false;
        }
        c cVar = this.a;
        cVar.c0 = a.H((EditText) cVar.v0(R.id.et_cari_lowongan), "et_cari_lowongan");
        if (this.a.c0.length() >= 3) {
            c cVar2 = this.a;
            if (cVar2.Y == 0) {
                jobTalentViewModel = cVar2.x0();
                c cVar3 = this.a;
                str = cVar3.c0;
                str2 = String.valueOf(cVar3.Z);
                str4 = String.valueOf(this.a.a0);
                str3 = BuildConfig.FLAVOR;
            } else {
                jobTalentViewModel = cVar2.x0();
                c cVar4 = this.a;
                str = cVar4.c0;
                str2 = String.valueOf(cVar4.Z);
                str4 = String.valueOf(this.a.a0);
                str3 = String.valueOf(this.a.Y);
            }
            jobTalentViewModel.l(str, str2, str4, str3);
        } else {
            Toast.makeText(this.a.h(), "Harus lebih dari 3 karakter", 0).show();
        }
        return true;
    }
}
