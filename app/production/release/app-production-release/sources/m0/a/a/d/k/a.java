package m0.a.a.d.k;

import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import m0.a.a.e.f;
import n0.z.c.i;
import s0.a.b;

public final class a extends b {
    public final /* synthetic */ MainIndustriActivity c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(MainIndustriActivity mainIndustriActivity, boolean z) {
        super(z);
        this.c = mainIndustriActivity;
    }

    @Override // s0.a.b
    public void a() {
        MainIndustriActivity mainIndustriActivity = this.c;
        if (mainIndustriActivity == null) {
            i.f("activity");
            throw null;
        } else if (System.currentTimeMillis() - f.a > ((long) RecyclerView.MAX_SCROLL_DURATION)) {
            Toast.makeText(mainIndustriActivity, "Sentuh sekali lagi untuk keluar aplikasi", 0).show();
            f.a = System.currentTimeMillis();
        } else {
            mainIndustriActivity.finish();
        }
    }
}
