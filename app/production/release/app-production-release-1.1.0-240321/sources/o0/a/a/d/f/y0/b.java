package o0.a.a.d.f.y0;

import android.widget.SeekBar;
import android.widget.TextView;
import com.csdev.ekrutes.industriui.editprofiletalent.keahlian.KelolaKeahlianActivity;
import com.karumi.dexter.R;
import p0.z.c.i;

public final class b implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ KelolaKeahlianActivity a;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public b(KelolaKeahlianActivity kelolaKeahlianActivity) {
        this.a = kelolaKeahlianActivity;
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (seekBar != null) {
            KelolaKeahlianActivity kelolaKeahlianActivity = this.a;
            kelolaKeahlianActivity.y = i;
            TextView textView = (TextView) kelolaKeahlianActivity.y(R.id.tv_level);
            i.b(textView, "tv_level");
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
