package o0.a.a.c.a;

import android.view.View;
import com.csdev.ekrutes.data.model.ListData;
import p0.q;
import p0.z.b.p;

public final class u implements View.OnClickListener {
    public final /* synthetic */ ListData f;
    public final /* synthetic */ p g;

    public u(ListData listData, p pVar) {
        this.f = listData;
        this.g = pVar;
    }

    public final void onClick(View view) {
        p pVar = this.g;
        String text = this.f.getText();
        if (text != null) {
            pVar.h(text, this.f.getId());
            return;
        }
        throw new q("null cannot be cast to non-null type kotlin.String");
    }
}
