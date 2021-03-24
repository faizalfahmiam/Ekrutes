package o0.a.a.d.d;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.gallery;
import com.karumi.dexter.R;
import java.util.ArrayList;
import p0.z.c.i;

public final class m extends RecyclerView.g<a> {
    public final ArrayList<gallery> c;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    public m(ArrayList<gallery> arrayList) {
        this.c = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$d0, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void f(a aVar, int i) {
        a aVar2 = aVar;
        if (aVar2 != null) {
            gallery gallery = this.c.get(i);
            i.b(gallery, "lowongan[position]");
            View view = aVar2.a;
            i.b(view, "itemView");
            TextView textView = (TextView) view.findViewById(R.id.tv_des);
            i.b(textView, "itemView.tv_des");
            textView.setText(gallery.getDeskripsi());
            return;
        }
        i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_galeri, viewGroup, false);
            i.b(inflate, "LayoutInflater.from(pare…      false\n            )");
            return new a(inflate);
        }
        i.f("parent");
        throw null;
    }
}
