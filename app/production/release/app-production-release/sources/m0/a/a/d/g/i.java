package m0.a.a.d.g;

import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.csdev.ekrutes.industriui.jobtalent.JobTalentViewModel;
import com.karumi.dexter.BuildConfig;
import m0.b.a.a.a;

public final class i implements TextView.OnEditorActionListener {
    public final /* synthetic */ a a;

    public i(a aVar) {
        this.a = aVar;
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
        a aVar = this.a;
        aVar.c0 = a.H((EditText) aVar.v0(2131362076), "et_cari_lowongan");
        if (this.a.c0.length() >= 3) {
            a aVar2 = this.a;
            if (aVar2.Y == 0) {
                jobTalentViewModel = aVar2.x0();
                a aVar3 = this.a;
                str = aVar3.c0;
                str2 = String.valueOf(aVar3.Z);
                str4 = String.valueOf(this.a.a0);
                str3 = BuildConfig.FLAVOR;
            } else {
                jobTalentViewModel = aVar2.x0();
                a aVar4 = this.a;
                str = aVar4.c0;
                str2 = String.valueOf(aVar4.Z);
                str4 = String.valueOf(this.a.a0);
                str3 = String.valueOf(this.a.Y);
            }
            jobTalentViewModel.k(str, str2, str4, str3);
        } else {
            Toast.makeText(this.a.h(), "Harus lebih dari 3 karakter", 0).show();
        }
        return true;
    }
}
