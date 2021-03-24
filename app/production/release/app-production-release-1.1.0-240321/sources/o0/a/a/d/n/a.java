package o0.a.a.d.n;

import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.industriui.mainindustri.MainIndustriActivity;
import o0.a.a.e.f;
import p0.z.c.i;
import u0.a.b;

public final class a extends b {
    public final /* synthetic */ MainIndustriActivity c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(MainIndustriActivity mainIndustriActivity, boolean z) {
        super(z);
        this.c = mainIndustriActivity;
    }

    @Override // u0.a.b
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
