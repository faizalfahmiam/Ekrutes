package o0.a.a.d.a;

import android.widget.TextView;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.bookmarktalent.BookmarkTalentFragment;
import com.karumi.dexter.R;
import java.util.List;
import o0.b.a.a.a;
import p0.z.c.i;
import u0.o.p;

public final class f<T> implements p<List<? extends Lowongan>> {
    public final /* synthetic */ BookmarkTalentFragment a;

    public f(BookmarkTalentFragment bookmarkTalentFragment) {
        this.a = bookmarkTalentFragment;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // u0.o.p
    public void a(List<? extends Lowongan> list) {
        List<? extends Lowongan> list2 = list;
        i.b(list2, "it");
        if (!list2.isEmpty()) {
            TextView textView = (TextView) this.a.v0(R.id.tv_lowongan_disimpan);
            StringBuilder r = a.r(textView, "tv_lowongan_disimpan");
            r.append(String.valueOf(list2.size()));
            r.append(" Lowongan Disimpan");
            textView.setText(r.toString());
            BookmarkTalentFragment bookmarkTalentFragment = this.a;
            c cVar = bookmarkTalentFragment.Z;
            if (cVar != null) {
                cVar.c.clear();
                cVar.c.addAll(list2);
                c cVar2 = bookmarkTalentFragment.Z;
                if (cVar2 != null) {
                    cVar2.a.b();
                } else {
                    i.g("adapter");
                    throw null;
                }
            } else {
                i.g("adapter");
                throw null;
            }
        }
    }
}
