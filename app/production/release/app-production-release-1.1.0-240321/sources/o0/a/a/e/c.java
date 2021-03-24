package o0.a.a.e;

import android.app.TimePickerDialog;
import android.content.Context;
import android.view.View;
import java.util.Calendar;

public final class c implements View.OnClickListener {
    public final /* synthetic */ Context f;
    public final /* synthetic */ TimePickerDialog.OnTimeSetListener g;
    public final /* synthetic */ Calendar h;

    public c(Context context, TimePickerDialog.OnTimeSetListener onTimeSetListener, Calendar calendar) {
        this.f = context;
        this.g = onTimeSetListener;
        this.h = calendar;
    }

    public final void onClick(View view) {
        new TimePickerDialog(this.f, this.g, this.h.get(11), this.h.get(12), true).show();
    }
}
