package o0.a.a.c.a;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.csdev.ekrutes.generalui.list.ListActivity;
import com.karumi.dexter.R;
import java.util.ArrayList;
import java.util.Locale;
import p0.d0.g;
import p0.q;
import p0.z.c.i;

public final class f implements TextWatcher {
    public final /* synthetic */ ListActivity f;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public f(ListActivity listActivity) {
        this.f = listActivity;
    }

    public void afterTextChanged(Editable editable) {
        Boolean bool;
        ArrayList arrayList = new ArrayList();
        if (!this.f.w.isEmpty()) {
            int size = this.f.w.size();
            for (int i = 0; i < size; i++) {
                String text = this.f.w.get(i).getText();
                if (text != null) {
                    Locale locale = Locale.getDefault();
                    i.b(locale, "Locale.getDefault()");
                    String lowerCase = text.toLowerCase(locale);
                    i.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    bool = Boolean.valueOf(g.c(lowerCase, String.valueOf(editable), false, 2));
                } else {
                    bool = null;
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        arrayList.add(this.f.w.get(i));
                    }
                } else {
                    throw new q("null cannot be cast to non-null type kotlin.Boolean");
                }
            }
            ListActivity.z(this.f).l(arrayList);
            RecyclerView recyclerView = (RecyclerView) this.f.y(R.id.rv_search);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(ListActivity.z(this.f));
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
