package o0.a.a.d.h;

import android.text.Editable;
import android.text.TextWatcher;
import o0.a.a.e.f;
import p0.t;
import p0.z.c.j;

public final class m implements TextWatcher {
    public final /* synthetic */ c f;

    public static final class a extends j implements p0.z.b.a<t> {
        public final /* synthetic */ m g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(m mVar) {
            super(0);
            this.g = mVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public t invoke() {
            if (this.g.f.c0.length() == 0) {
                this.g.f.x0().j(this.g.f.h0, 0);
            }
            return t.a;
        }
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public m(c cVar) {
        this.f = cVar;
    }

    public void afterTextChanged(Editable editable) {
        this.f.c0 = String.valueOf(editable);
        f.b((x0.a.j.a) this.f.j0.getValue(), 200, new a(this));
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
