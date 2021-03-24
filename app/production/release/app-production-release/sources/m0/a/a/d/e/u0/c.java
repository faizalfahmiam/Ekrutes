package m0.a.a.d.e.u0;

import android.widget.SeekBar;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.editprofiletalent.bahasa.KelolaBahasaActivity;
import n0.z.c.i;

public final class c implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ KelolaBahasaActivity a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public c(KelolaBahasaActivity kelolaBahasaActivity) {
        this.a = kelolaBahasaActivity;
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar != null) {
            KelolaBahasaActivity kelolaBahasaActivity = this.a;
            kelolaBahasaActivity.y = i;
            TextView textView = (TextView) kelolaBahasaActivity.y(2131362545);
            i.b(textView, "tv_level_tulisan");
            textView.setText(String.valueOf(i));
            return;
        }
        i.f("seekBar");
        throw null;
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        if (seekBar == null) {
            i.f("seekBar");
            throw null;
        }
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        if (seekBar == null) {
            i.f("seekBar");
            throw null;
        }
    }
}
