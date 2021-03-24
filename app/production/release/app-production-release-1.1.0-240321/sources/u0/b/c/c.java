package u0.b.c;

import android.view.View;
import androidx.appcompat.app.AlertController;

public class c implements Runnable {
    public final /* synthetic */ View f;
    public final /* synthetic */ View g;
    public final /* synthetic */ AlertController h;

    public c(AlertController alertController, View view, View view2) {
        this.h = alertController;
        this.f = view;
        this.g = view2;
    }

    public void run() {
        AlertController.c(this.h.A, this.f, this.g);
    }
}
