package o0.j.a;

import android.view.View;
import com.whiteelephant.monthpicker.MonthPickerView;

public class f implements View.OnClickListener {
    public final /* synthetic */ MonthPickerView f;

    public f(MonthPickerView monthPickerView) {
        this.f = monthPickerView;
    }

    public void onClick(View view) {
        ((b) this.f.t).a.dismiss();
    }
}
