package o0.j.a;

import android.view.View;
import com.whiteelephant.monthpicker.MonthPickerView;
import o0.j.a.d;

public class e implements View.OnClickListener {
    public final /* synthetic */ MonthPickerView f;

    public e(MonthPickerView monthPickerView) {
        this.f = monthPickerView;
    }

    public void onClick(View view) {
        a aVar = (a) this.f.s;
        d dVar = aVar.a;
        if (dVar.j != null) {
            dVar.i.clearFocus();
            d.c cVar = dVar.j;
            MonthPickerView monthPickerView = dVar.i;
            cVar.a(monthPickerView.o, monthPickerView.p);
        }
        aVar.a.dismiss();
    }
}
