package o0.j.a;

import android.view.View;
import com.whiteelephant.monthpicker.MonthPickerView;

public class i implements View.OnClickListener {
    public final /* synthetic */ MonthPickerView f;

    public i(MonthPickerView monthPickerView) {
        this.f = monthPickerView;
    }

    public void onClick(View view) {
        if (this.f.g.getVisibility() == 8) {
            this.f.f.setVisibility(8);
            this.f.g.setVisibility(0);
            MonthPickerView monthPickerView = this.f;
            monthPickerView.j.setTextColor(monthPickerView.m);
            MonthPickerView monthPickerView2 = this.f;
            monthPickerView2.i.setTextColor(monthPickerView2.l);
        }
    }
}
