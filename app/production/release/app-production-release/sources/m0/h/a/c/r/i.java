package m0.h.a.c.r;

import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
import m0.h.a.c.t.d;

public class i {
    public final TextPaint a = new TextPaint(1);
    public final d b = new a();
    public float c;
    public boolean d = true;
    public WeakReference<b> e = new WeakReference<>(null);
    public m0.h.a.c.t.b f;

    public class a extends d {
        public a() {
        }

        @Override // m0.h.a.c.t.d
        public void a(int i) {
            i iVar = i.this;
            iVar.d = true;
            b bVar = iVar.e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // m0.h.a.c.t.d
        public void b(Typeface typeface, boolean z) {
            if (!z) {
                i iVar = i.this;
                iVar.d = true;
                b bVar = iVar.e.get();
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public i(b bVar) {
        this.e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.d) {
            return this.c;
        }
        float measureText = str == null ? 0.0f : this.a.measureText((CharSequence) str, 0, str.length());
        this.c = measureText;
        this.d = false;
        return measureText;
    }
}
