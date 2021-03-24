package o0.a.a.d.n;

import android.app.AlertDialog;
import android.content.Context;
import com.csdev.ekrutes.App;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import com.karumi.dexter.R;
import java.util.Objects;
import o0.a.a.b.c.a;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.o.p;

public final class c<T> implements p<a> {
    public final /* synthetic */ MainIndustriActivity a;

    public c(MainIndustriActivity mainIndustriActivity) {
        this.a = mainIndustriActivity;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(a aVar) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            int ordinal = aVar2.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        f.c();
                        MainIndustriActivity mainIndustriActivity = this.a;
                        int i = MainIndustriActivity.x;
                        Objects.requireNonNull(mainIndustriActivity);
                        AlertDialog.Builder builder = new AlertDialog.Builder(mainIndustriActivity);
                        builder.setMessage(mainIndustriActivity.v);
                        builder.setPositiveButton("Perbaharui", new d(mainIndustriActivity));
                        builder.setCancelable(false);
                        builder.show();
                        return;
                    } else if (ordinal != 4) {
                        return;
                    }
                }
                f.c();
                return;
            }
            Context context = App.f;
            if (context != null) {
                String string = this.a.getString(R.string.str_menuunggu);
                i.b(string, "getString(R.string.str_menuunggu)");
                f.f(context, string);
            }
        }
    }
}
