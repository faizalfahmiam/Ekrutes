package o0.h.a.c.z;

import android.view.View;
import android.widget.AdapterView;
import u0.b.h.i0;

public class o implements AdapterView.OnItemClickListener {
    public final /* synthetic */ p f;

    public o(p pVar) {
        this.f = pVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Object obj;
        p pVar = this.f;
        if (i < 0) {
            i0 i0Var = pVar.i;
            obj = !i0Var.c() ? null : i0Var.h.getSelectedItem();
        } else {
            obj = pVar.getAdapter().getItem(i);
        }
        p.a(this.f, obj);
        AdapterView.OnItemClickListener onItemClickListener = this.f.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                i0 i0Var2 = this.f.i;
                view = !i0Var2.c() ? null : i0Var2.h.getSelectedView();
                i0 i0Var3 = this.f.i;
                i = !i0Var3.c() ? -1 : i0Var3.h.getSelectedItemPosition();
                i0 i0Var4 = this.f.i;
                j = !i0Var4.c() ? Long.MIN_VALUE : i0Var4.h.getSelectedItemId();
            }
            onItemClickListener.onItemClick(this.f.i.h, view, i, j);
        }
        this.f.i.dismiss();
    }
}
