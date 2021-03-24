package o0.a.a.d.a;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.csdev.ekrutes.data.model.Lowongan;
import com.csdev.ekrutes.industriui.bookmarktalent.BookmarkViewModel;
import com.karumi.dexter.R;
import o0.a.a.d.a.c;
import o0.a.a.e.f;
import o0.d.a.b;
import o0.d.a.g;
import p0.z.c.i;
import p0.z.c.t;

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
        o0.a.a.b.c.a aVar = o0.a.a.b.c.a.f;
        T t = this.g.f;
        if (t != null && t.intValue() == 0) {
            BookmarkViewModel bookmarkViewModel = this.h;
            if (bookmarkViewModel != null) {
                String valueOf = String.valueOf(this.i.getIdLowongan());
                String J = o0.b.a.a.a.J(bookmarkViewModel.g, o0.b.a.a.a.s("Bearer "));
                bookmarkViewModel.e.i(aVar);
                f.e(bookmarkViewModel.i(), bookmarkViewModel.g.a(J, valueOf), new i(bookmarkViewModel), null, new j(bookmarkViewModel), 4);
            }
            View view2 = this.f.a;
            i.b(view2, "itemView");
            ImageView imageView = (ImageView) view2.findViewById(R.id.iv_bookmark);
            i.b(imageView, "itemView.iv_bookmark");
            g<Drawable> n = b.e(imageView.getContext()).n(Integer.valueOf((int) R.drawable.icon_bookmark_active));
            View view3 = this.f.a;
            i.b(view3, "itemView");
            n.B((ImageView) view3.findViewById(R.id.iv_bookmark));
            tVar = this.g;
            i2 = 1;
        } else {
            BookmarkViewModel bookmarkViewModel2 = this.h;
            if (bookmarkViewModel2 != null) {
                String valueOf2 = String.valueOf(this.i.getIdLowongan());
                String J2 = o0.b.a.a.a.J(bookmarkViewModel2.g, o0.b.a.a.a.s("Bearer "));
                bookmarkViewModel2.e.i(aVar);
                f.e(bookmarkViewModel2.i(), bookmarkViewModel2.g.b(J2, valueOf2), new k(bookmarkViewModel2), null, new l(bookmarkViewModel2), 4);
            }
            View view4 = this.f.a;
            i.b(view4, "itemView");
            ImageView imageView2 = (ImageView) view4.findViewById(R.id.iv_bookmark);
            i.b(imageView2, "itemView.iv_bookmark");
            g<Drawable> n2 = b.e(imageView2.getContext()).n(Integer.valueOf((int) R.drawable.icon_bookmark_grey));
            View view5 = this.f.a;
            i.b(view5, "itemView");
            n2.B((ImageView) view5.findViewById(R.id.iv_bookmark));
            tVar = this.g;
            i2 = 0;
        }
        tVar.f = (T) Integer.valueOf(i2);
    }
}
