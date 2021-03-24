package u0.h.j.v;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

public final class a extends ClickableSpan {
    public final int f;
    public final b g;
    public final int h;

    public a(int i, b bVar, int i2) {
        this.f = i;
        this.g = bVar;
        this.h = i2;
    }

    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f);
        b bVar = this.g;
        bVar.a.performAction(this.h, bundle);
    }
}
