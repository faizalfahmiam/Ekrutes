package u0.b.c;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

public class f implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController f;
    public final /* synthetic */ AlertController.b g;

    public f(AlertController.b bVar, AlertController alertController) {
        this.g = bVar;
        this.f = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.g.k.onClick(this.f.b, i);
        if (!this.g.m) {
            this.f.b.dismiss();
        }
    }
}
