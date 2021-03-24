package o0.a.a.d.f.w0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.data.model.lokasiHarapan;
import com.csdev.ekrutes.industriui.editprofiletalent.EditProfileTalentViewModel;
import com.karumi.dexter.R;
import java.util.ArrayList;

public final class i extends RecyclerView.g<a> {
    public final ArrayList<lokasiHarapan> c;
    public final EditProfileTalentViewModel d;

    public static final class a extends RecyclerView.d0 {
        public a(View view) {
            super(view);
        }
    }

    public i(ArrayList<lokasiHarapan> arrayList, EditProfileTalentViewModel editProfileTalentViewModel) {
        if (editProfileTalentViewModel != null) {
            this.c = arrayList;
            this.d = editProfileTalentViewModel;
            return;
        }
        p0.z.c.i.f("viewModel");
        throw null;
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
            lokasiHarapan lokasiharapan = this.c.get(i);
            p0.z.c.i.b(lokasiharapan, "bahasanya[position]");
            lokasiHarapan lokasiharapan2 = lokasiharapan;
            EditProfileTalentViewModel editProfileTalentViewModel = this.d;
            if (editProfileTalentViewModel != null) {
                View view = aVar2.a;
                p0.z.c.i.b(view, "itemView");
                TextView textView = (TextView) view.findViewById(R.id.tv_nama);
                p0.z.c.i.b(textView, "itemView.tv_nama");
                textView.setText(lokasiharapan2.getNamaKota() + "," + lokasiharapan2.getNamaProvinsi());
                View view2 = aVar2.a;
                p0.z.c.i.b(view2, "itemView");
                ((ImageView) view2.findViewById(R.id.iv_hapus)).setOnClickListener(new h(editProfileTalentViewModel, lokasiharapan2));
                return;
            }
            p0.z.c.i.f("viewModel");
            throw null;
        }
        p0.z.c.i.f("holder");
        throw null;
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$d0' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.g
    public a g(ViewGroup viewGroup, int i) {
        if (viewGroup != null) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_lokasi, viewGroup, false);
            p0.z.c.i.b(inflate, "LayoutInflater.from(pare…      false\n            )");
            return new a(inflate);
        }
        p0.z.c.i.f("parent");
        throw null;
    }
}
