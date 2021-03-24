package m0.h.a.c.z;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

public class j implements View.OnTouchListener {
    public final /* synthetic */ AutoCompleteTextView f;
    public final /* synthetic */ h g;

    public j(h hVar, AutoCompleteTextView autoCompleteTextView) {
        this.g = hVar;
        this.f = autoCompleteTextView;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.g.i()) {
                this.g.i = false;
            }
            h.g(this.g, this.f);
        }
        return false;
    }
}
