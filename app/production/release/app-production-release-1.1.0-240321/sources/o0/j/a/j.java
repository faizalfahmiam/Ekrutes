package o0.j.a;

import android.view.View;
import com.whiteelephant.monthpicker.MonthPickerView;

public class j implements View.OnClickListener {
    public final /* synthetic */ MonthPickerView f;

    public j(MonthPickerView monthPickerView) {
        this.f = monthPickerView;
    }

    public void onClick(View view) {
        if (this.f.f.getVisibility() == 8) {
            this.f.g.setVisibility(8);
            this.f.f.setVisibility(0);
            MonthPickerView monthPickerView = this.f;
            monthPickerView.j.setTextColor(monthPickerView.l);
            MonthPickerView monthPickerView2 = this.f;
            monthPickerView2.i.setTextColor(monthPickerView2.m);
        }
    }
}
