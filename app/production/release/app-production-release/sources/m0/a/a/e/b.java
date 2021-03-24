package m0.a.a.e;

import android.app.DatePickerDialog;
import android.widget.DatePicker;
import android.widget.EditText;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import n0.z.c.i;

public final class b implements DatePickerDialog.OnDateSetListener {
    public final /* synthetic */ EditText a;

    public b(EditText editText) {
        this.a = editText;
    }

    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        Calendar instance = Calendar.getInstance();
        instance.set(i, i2, i3);
        EditText editText = this.a;
        m0.a.a.e.i.b bVar = m0.a.a.e.i.b.b;
        SimpleDateFormat simpleDateFormat = m0.a.a.e.i.b.a;
        i.b(instance, "newDate");
        editText.setText(simpleDateFormat.format(instance.getTime()));
    }
}
