package m0.a.a.c.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.ListData;
import java.util.ArrayList;
import java.util.List;
import n0.t;
import n0.z.b.p;
import n0.z.c.i;

public final class v extends RecyclerView.g<a> {
    public ArrayList<ListData> c = new ArrayList<>();
    public final p<String, String, t> d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: n0.z.b.p<? super java.lang.String, ? super java.lang.String, n0.t> */
    /* JADX WARN: Multi-variable type inference failed */
    public v(p<? super String, ? super String, t> pVar) {
        this.d = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        int i2;
        ImageView imageView;
        a aVar2 = aVar;
        if (aVar2 != null) {
            ListData listData = this.c.get(i);
            i.b(listData, "listData[position]");
            ListData listData2 = listData;
            p<String, String, t> pVar = this.d;
            if (pVar != null) {
                View view = aVar2.a;
                if (listData2.getText() != null) {
                    TextView textView = (TextView) view.findViewById(2131362555);
                    i.b(textView, "tv_nama");
                    textView.setText(listData2.getText());
                }
                if (listData2.getIschecked()) {
                    imageView = (ImageView) view.findViewById(2131362198);
                    i.b(imageView, "iv_hapus");
                    i2 = 0;
                } else {
                    imageView = (ImageView) view.findViewById(2131362198);
                    i.b(imageView, "iv_hapus");
                    i2 = 8;
                }
                imageView.setVisibility(i2);
                view.setOnClickListener(new u(listData2, pVar));
                return;
            }
            i.f("onItemClicked");
            throw null;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View m = m0.b.a.a.a.m(viewGroup, 2131558470, viewGroup, false);
            i.b(m, "view");
            return new a(m);
        }
        i.f("parent");
        throw null;
    }

    public final void l(List<ListData> list) {
        if (list != null) {
            this.c.clear();
            this.c.addAll(list);
        }
    }
}
