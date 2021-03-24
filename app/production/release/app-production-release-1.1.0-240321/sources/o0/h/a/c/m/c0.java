package o0.h.a.c.m;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.R;
import java.util.Calendar;
import java.util.Locale;

public class c0 extends RecyclerView.g<a> {
    public final g<?> c;

    public static class a extends RecyclerView.d0 {
        public final TextView t;

        public a(TextView textView) {
            super(textView);
            this.t = textView;
        }
    }

    public c0(g<?> gVar) {
        this.c = gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.b0.j;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        a aVar2 = aVar;
        int i2 = this.c.b0.f.i + i;
        String string = aVar2.t.getContext().getString(R.string.mtrl_picker_navigate_to_year_description);
        aVar2.t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        aVar2.t.setContentDescription(String.format(string, Integer.valueOf(i2)));
        c cVar = this.c.e0;
        Calendar d = a0.d();
        b bVar = d.get(1) == i2 ? cVar.f : cVar.d;
        for (Long l : this.c.a0.p()) {
            d.setTimeInMillis(l.longValue());
            if (d.get(1) == i2) {
                bVar = cVar.e;
            }
        }
        bVar.b(aVar2.t);
        aVar2.t.setOnClickListener(new b0(this, i2));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        return new a((TextView) o0.b.a.a.a.m(viewGroup, R.layout.mtrl_calendar_year, viewGroup, false));
    }

    public int l(int i) {
        return i - this.c.b0.f.i;
    }
}
