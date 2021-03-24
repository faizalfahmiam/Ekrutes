package m0.a.a.d.a;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.bookmarktalent.BookmarkViewModel;
import m0.a.a.d.a.c;
import m0.a.a.e.f;
import m0.d.a.b;
import m0.d.a.g;
import n0.z.c.i;
import n0.z.c.t;

public final class a implements View.OnClickListener {
    public final /* synthetic */ c.a f;
    public final /* synthetic */ t g;
    public final /* synthetic */ BookmarkViewModel h;
    public final /* synthetic */ Lowongan i;

    public a(c.a aVar, t tVar, BookmarkViewModel bookmarkViewModel, Lowongan lowongan) {
        this.f = aVar;
        this.g = tVar;
        this.h = bookmarkViewModel;
        this.i = lowongan;
    }

    public final void onClick(View view) {
        t tVar;
        int i2;
        m0.a.a.b.c.a aVar = m0.a.a.b.c.a.f;
        T t = this.g.f;
        if (t != null && t.intValue() == 0) {
            BookmarkViewModel bookmarkViewModel = this.h;
            if (bookmarkViewModel != null) {
                String valueOf = String.valueOf(this.i.getIdLowongan());
                String J = m0.b.a.a.a.J(bookmarkViewModel.g, m0.b.a.a.a.s("Bearer "));
                bookmarkViewModel.e.i(aVar);
                f.e(bookmarkViewModel.i(), bookmarkViewModel.g.a(J, valueOf), new i(bookmarkViewModel), null, new j(bookmarkViewModel), 4);
            }
            View view2 = this.f.a;
            i.b(view2, "itemView");
            ImageView imageView = (ImageView) view2.findViewById(2131362193);
            i.b(imageView, "itemView.iv_bookmark");
            g<Drawable> n = b.e(imageView.getContext()).n(2131230925);
            View view3 = this.f.a;
            i.b(view3, "itemView");
            n.B((ImageView) view3.findViewById(2131362193));
            tVar = this.g;
            i2 = 1;
        } else {
            BookmarkViewModel bookmarkViewModel2 = this.h;
            if (bookmarkViewModel2 != null) {
                String valueOf2 = String.valueOf(this.i.getIdLowongan());
                String J2 = m0.b.a.a.a.J(bookmarkViewModel2.g, m0.b.a.a.a.s("Bearer "));
                bookmarkViewModel2.e.i(aVar);
                f.e(bookmarkViewModel2.i(), bookmarkViewModel2.g.b(J2, valueOf2), new k(bookmarkViewModel2), null, new l(bookmarkViewModel2), 4);
            }
            View view4 = this.f.a;
            i.b(view4, "itemView");
            ImageView imageView2 = (ImageView) view4.findViewById(2131362193);
            i.b(imageView2, "itemView.iv_bookmark");
            g<Drawable> n2 = b.e(imageView2.getContext()).n(2131230927);
            View view5 = this.f.a;
            i.b(view5, "itemView");
            n2.B((ImageView) view5.findViewById(2131362193));
            tVar = this.g;
            i2 = 0;
        }
        tVar.f = (T) Integer.valueOf(i2);
    }
}
