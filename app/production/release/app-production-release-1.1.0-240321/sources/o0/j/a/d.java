package o0.j.a;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.DatePicker;
import androidx.appcompat.app.AlertController;
import com.karumi.dexter.R;
import com.whiteelephant.monthpicker.MonthPickerView;
import u0.b.c.g;

public class d extends g implements DialogInterface.OnClickListener, DatePicker.OnDateChangedListener {
    public final MonthPickerView i;
    public final c j;
    public View k;

    public static class a {
        public Context a;
        public c b;
        public int c;
        public int d;
        public int e = 11;
        public int f;
        public int g;
        public boolean h;
        public String i = null;
        public d j;

        public a(Context context, c cVar, int i2, int i3) {
            if (i3 < 0 || i3 > 11) {
                throw new IllegalArgumentException("Month range should be between 0 (Calender.JANUARY) to 11 (Calendar.DECEMBER)");
            }
            this.c = i3;
            if (i2 >= 1) {
                this.d = i2;
                this.a = context;
                this.b = cVar;
                int i4 = MonthPickerView.w;
                if (i2 > i4) {
                    this.f = i4;
                } else {
                    this.f = i2;
                    MonthPickerView.w = i2;
                }
                int i5 = MonthPickerView.x;
                if (i2 > i5) {
                    this.g = i2;
                    MonthPickerView.x = i2;
                    return;
                }
                this.g = i5;
                return;
            }
            throw new IllegalArgumentException("Selected year should be > 1");
        }
    }

    public interface b {
    }

    public interface c {
        void a(int i, int i2);
    }

    /* renamed from: o0.j.a.d$d  reason: collision with other inner class name */
    public interface AbstractC0119d {
        void a(int i);
    }

    public interface e {
        void a(int i);
    }

    public d(Context context, c cVar, int i2, int i3, a aVar) {
        super(context, 0);
        this.j = cVar;
        View inflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.month_picker_dialog, (ViewGroup) null);
        this.k = inflate;
        AlertController alertController = this.h;
        alertController.h = inflate;
        alertController.i = 0;
        alertController.n = false;
        MonthPickerView monthPickerView = (MonthPickerView) inflate.findViewById(R.id.monthPicker);
        this.i = monthPickerView;
        monthPickerView.s = new a(this);
        monthPickerView.t = new b(this);
        monthPickerView.v = new c(this);
        monthPickerView.p = i2;
        monthPickerView.o = i3;
    }

    public void onClick(DialogInterface dialogInterface, int i2) {
        if (this.j != null) {
            this.i.clearFocus();
            c cVar = this.j;
            MonthPickerView monthPickerView = this.i;
            cVar.a(monthPickerView.o, monthPickerView.p);
        }
    }

    public void onDateChanged(DatePicker datePicker, int i2, int i3, int i4) {
        MonthPickerView monthPickerView = this.i;
        monthPickerView.p = i2;
        monthPickerView.o = i3;
    }

    @Override // u0.b.c.p
    public void onStop() {
        super.onStop();
    }

    public void show() {
        if (this.k != null) {
            if (getContext().getResources().getConfiguration().orientation == 2) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                if (getWindow() != null) {
                    layoutParams.copyFrom(getWindow().getAttributes());
                    layoutParams.width = (int) (((double) getContext().getResources().getDisplayMetrics().widthPixels) * 0.94d);
                    layoutParams.height = (int) (((double) getContext().getResources().getDisplayMetrics().heightPixels) * 0.94d);
                    super.show();
                    getWindow().setLayout(layoutParams.width, layoutParams.height);
                    return;
                }
                return;
            }
            dismiss();
        }
        super.show();
    }
}
