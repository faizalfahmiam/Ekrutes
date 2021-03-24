package o0.a.a.d.r;

import android.content.Intent;
import com.csdev.ekrutes.data.model.TesTerbuka;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import u0.o.p;

public final class e<T> implements p<TesTerbuka> {
    public final /* synthetic */ b a;

    public e(b bVar) {
        this.a = bVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(TesTerbuka tesTerbuka) {
        TesTerbuka tesTerbuka2 = tesTerbuka;
        if (tesTerbuka2 != null) {
            Intent intent = new Intent(this.a.e(), WebviewTesActivity.class);
            intent.putExtra("url", tesTerbuka2.getUrl());
            intent.putExtra("idSesi", tesTerbuka2.getIdSesi());
            this.a.r0(intent);
        }
    }
}
