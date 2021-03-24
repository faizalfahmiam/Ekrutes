package m0.h.a.c.r;

import android.annotation.SuppressLint;
import android.widget.ImageButton;

@SuppressLint({"AppCompatCustomView"})
public class k extends ImageButton {
    public int f;

    public final void b(int i, boolean z) {
        super.setVisibility(i);
        if (z) {
            this.f = i;
        }
    }

    public final int getUserSetVisibility() {
        return this.f;
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f = i;
    }
}
