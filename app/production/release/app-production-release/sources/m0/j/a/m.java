package m0.j.a;

import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import com.karumi.dexter.BuildConfig;
import com.whiteelephant.monthpicker.MonthPickerView;
import com.whiteelephant.monthpicker.YearPickerView;
import m0.b.a.a.a;
import m0.j.a.d;

public class m implements AdapterView.OnItemClickListener {
    public final /* synthetic */ YearPickerView f;

    public m(YearPickerView yearPickerView) {
        this.f = yearPickerView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        YearPickerView.b bVar = this.f.f;
        int i2 = bVar.i + i;
        if (bVar.h != i2) {
            bVar.h = i2;
            bVar.notifyDataSetChanged();
        }
        YearPickerView.a aVar = this.f.i;
        if (aVar != null) {
            h hVar = (h) aVar;
            a.B("selected year = ", i2, "----------------");
            MonthPickerView monthPickerView = hVar.a;
            monthPickerView.p = i2;
            TextView textView = monthPickerView.j;
            textView.setText(BuildConfig.FLAVOR + i2);
            MonthPickerView monthPickerView2 = hVar.a;
            monthPickerView2.j.setTextColor(monthPickerView2.l);
            MonthPickerView monthPickerView3 = hVar.a;
            monthPickerView3.i.setTextColor(monthPickerView3.m);
            d.e eVar = hVar.a.q;
            if (eVar != null) {
                eVar.a(i2);
            }
        }
    }
}
