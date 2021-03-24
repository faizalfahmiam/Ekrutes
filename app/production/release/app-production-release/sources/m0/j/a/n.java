package m0.j.a;

import com.whiteelephant.monthpicker.YearPickerView;

public class n implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ YearPickerView g;

    public n(YearPickerView yearPickerView, int i) {
        this.g = yearPickerView;
        this.f = i;
    }

    public void run() {
        YearPickerView yearPickerView = this.g;
        int i = this.f - yearPickerView.f.i;
        if (i >= 0) {
            yearPickerView.setSelectionFromTop(i, (yearPickerView.g / 2) - (yearPickerView.h / 2));
        }
    }
}
