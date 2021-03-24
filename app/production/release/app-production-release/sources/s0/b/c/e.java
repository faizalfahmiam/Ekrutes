package s0.b.c;

import android.view.View;
import androidx.appcompat.app.AlertController;

public class e implements Runnable {
    public final /* synthetic */ View f;
    public final /* synthetic */ View g;
    public final /* synthetic */ AlertController h;

    public e(AlertController alertController, View view, View view2) {
        this.h = alertController;
        this.f = view;
        this.g = view2;
    }

    public void run() {
        AlertController.c(this.h.g, this.f, this.g);
    }
}
