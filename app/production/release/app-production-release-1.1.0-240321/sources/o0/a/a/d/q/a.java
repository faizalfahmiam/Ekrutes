package o0.a.a.d.q;

import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import com.csdev.ekrutes.industriui.registertalent.RegisterTalentActivity;
import com.karumi.dexter.R;
import p0.z.c.i;

public final class a implements View.OnTouchListener {
    public final /* synthetic */ RegisterTalentActivity f;

    public a(RegisterTalentActivity registerTalentActivity) {
        this.f = registerTalentActivity;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        PasswordTransformationMethod passwordTransformationMethod;
        EditText editText;
        i.b(motionEvent, "motionEvent");
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX();
            EditText editText2 = (EditText) this.f.y(R.id.et_password);
            i.b(editText2, "et_password");
            float paddingRight = rawX + ((float) editText2.getPaddingRight());
            EditText editText3 = (EditText) this.f.y(R.id.et_password);
            i.b(editText3, "et_password");
            int right = editText3.getRight();
            EditText editText4 = (EditText) this.f.y(R.id.et_password);
            i.b(editText4, "et_password");
            Drawable drawable = editText4.getCompoundDrawables()[2];
            i.b(drawable, "et_password.compoundDrawables[drawableRight]");
            if (paddingRight >= ((float) (right - drawable.getBounds().width()))) {
                RegisterTalentActivity registerTalentActivity = this.f;
                if (registerTalentActivity.v) {
                    registerTalentActivity.v = false;
                    editText = (EditText) registerTalentActivity.y(R.id.et_password);
                    i.b(editText, "et_password");
                    passwordTransformationMethod = new PasswordTransformationMethod();
                } else {
                    registerTalentActivity.v = true;
                    editText = (EditText) registerTalentActivity.y(R.id.et_password);
                    i.b(editText, "et_password");
                    passwordTransformationMethod = null;
                }
                editText.setTransformationMethod(passwordTransformationMethod);
                return true;
            }
        }
        return false;
    }
}
