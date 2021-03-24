package m0.a.a.d.g;

import android.text.Editable;
import android.text.TextWatcher;
import m0.a.a.e.f;
import n0.t;

public final class j implements TextWatcher {
    public final /* synthetic */ a f;

    public static final class a extends n0.z.c.j implements n0.z.b.a<t> {
        public final /* synthetic */ j g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(j jVar) {
            super(0);
            this.g = jVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public t invoke() {
            if (this.g.f.c0.length() == 0) {
                this.g.f.x0().j(this.g.f.h0, 0);
            }
            return t.a;
        }
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public j(a aVar) {
        this.f = aVar;
    }

    public void afterTextChanged(Editable editable) {
        this.f.c0 = String.valueOf(editable);
        f.b((v0.a.j.a) this.f.j0.getValue(), 200, new a(this));
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
