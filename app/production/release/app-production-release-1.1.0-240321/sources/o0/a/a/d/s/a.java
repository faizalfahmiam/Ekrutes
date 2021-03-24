package o0.a.a.d.s;

import android.content.Intent;
import com.csdev.ekrutes.data.model.UndanganTes;
import com.csdev.ekrutes.industriui.undangantes.UndanganTesActivity;
import com.csdev.ekrutes.industriui.webviewtes.WebviewTesActivity;
import p0.t;
import p0.z.b.p;
import p0.z.c.i;
import p0.z.c.j;

public final class a extends j implements p<UndanganTes, Integer, t> {
    public final /* synthetic */ UndanganTesActivity g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(UndanganTesActivity undanganTesActivity) {
        super(2);
        this.g = undanganTesActivity;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // p0.z.b.p
    public t h(UndanganTes undanganTes, Integer num) {
        UndanganTes undanganTes2 = undanganTes;
        num.intValue();
        if (undanganTes2 != null) {
            Intent intent = new Intent(this.g, WebviewTesActivity.class);
            intent.putExtra("url", undanganTes2.getUrl());
            this.g.startActivity(intent);
            return t.a;
        }
        i.f("data");
        throw null;
    }
}
