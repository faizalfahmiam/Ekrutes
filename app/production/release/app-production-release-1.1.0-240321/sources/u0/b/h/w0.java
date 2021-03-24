package u0.b.h;

import android.view.View;
import android.view.Window;
import u0.b.g.i.a;

public class w0 implements View.OnClickListener {
    public final a f;
    public final /* synthetic */ x0 g;

    public w0(x0 x0Var) {
        this.g = x0Var;
        this.f = new a(x0Var.a.getContext(), 0, 16908332, 0, x0Var.i);
    }

    public void onClick(View view) {
        x0 x0Var = this.g;
        Window.Callback callback = x0Var.l;
        if (callback != null && x0Var.m) {
            callback.onMenuItemSelected(0, this.f);
        }
    }
}
