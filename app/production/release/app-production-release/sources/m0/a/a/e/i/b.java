package m0.a.a.e.i;

import android.annotation.SuppressLint;
import java.text.SimpleDateFormat;
import java.util.Locale;

@SuppressLint({"ConstantLocale"})
public final class b {
    public static final SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    public static final b b = null;

    static {
        new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
        new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        new SimpleDateFormat("dd MMMM yyyy", Locale.getDefault());
        new SimpleDateFormat("hh:mm a", Locale.getDefault());
    }
}
