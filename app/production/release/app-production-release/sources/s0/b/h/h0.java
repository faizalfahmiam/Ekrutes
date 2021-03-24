package s0.b.h;

import android.view.View;
import android.widget.AdapterView;

public class h0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ i0 f;

    public h0(i0 i0Var) {
        this.f = i0Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
        d0 d0Var;
        if (i != -1 && (d0Var = this.f.h) != null) {
            d0Var.setListSelectionHidden(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
