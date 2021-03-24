package o0.a.a.e;

import android.app.TimePickerDialog;
import android.widget.EditText;
import android.widget.TimePicker;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import p0.z.c.i;

public final class d implements TimePickerDialog.OnTimeSetListener {
    public final /* synthetic */ Calendar a;
    public final /* synthetic */ EditText b;

    public d(Calendar calendar, EditText editText) {
        this.a = calendar;
        this.b = editText;
    }

    public final void onTimeSet(TimePicker timePicker, int i, int i2) {
        this.a.set(11, i);
        this.a.set(12, i2);
        EditText editText = this.b;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        Calendar calendar = this.a;
        i.b(calendar, "cal");
        editText.setText(simpleDateFormat.format(calendar.getTime()));
    }
}
