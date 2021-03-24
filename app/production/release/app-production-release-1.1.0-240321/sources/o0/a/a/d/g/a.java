package o0.a.a.d.g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.csdev.ekrutes.industriui.hometalent.HomeTalentViewModel;
import com.karumi.dexter.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.HashMap;
import java.util.Objects;
import o0.a.a.e.f;
import o0.a.a.e.h.g;
import p0.a.a.a.u0.m.o1.c;
import p0.h;
import p0.z.c.i;
import p0.z.c.j;
import p0.z.c.u;
import u0.o.y;

public final class a extends g {
    public final p0.g Y = o0.k.a.a.X1(h.NONE, new C0032a(this, null, null));
    public final BroadcastReceiver Z = new b(this);
    public HashMap a0;

    /* renamed from: o0.a.a.d.g.a$a  reason: collision with other inner class name */
    public static final class C0032a extends j implements p0.z.b.a<HomeTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0032a(y yVar, c1.a.c.n.a aVar, p0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // p0.z.b.a
        public HomeTalentViewModel invoke() {
            return c.J(this.g, u.a(HomeTalentViewModel.class), null, null);
        }
    }

    public static final class b extends BroadcastReceiver {
        public final /* synthetic */ a a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(a aVar) {
            this.a = aVar;
        }

        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                i.f("intent");
                throw null;
            } else if (context != null && this.a.y()) {
                this.a.x0();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(R.layout.home_talent_fragment, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void M() {
        this.G = true;
        f.c();
    }

    @Override // androidx.fragment.app.Fragment, o0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.a0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.a0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // o0.a.a.e.h.g
    public void u0() {
        w0().g.d(this, new b(this));
        w0().d.d(this, new c(this));
        w0().f.d(this, new d(this));
        w0().e.d(this, new e(this));
        Context h = h();
        if (h != null) {
            u0.q.a.a.a(h).b(this.Z, new IntentFilter("hometalent"));
        }
        ((CardView) v0(R.id.cv_lamaran)).setOnClickListener(new t(0, this));
        ((CardView) v0(R.id.cv_bookmark)).setOnClickListener(new t(1, this));
        ((CardView) v0(R.id.cv_profil)).setOnClickListener(new t(2, this));
        ((CircleImageView) v0(R.id.iv_user)).setOnClickListener(new t(3, this));
        ((CardView) v0(R.id.cv_wawancara)).setOnClickListener(new t(4, this));
        ((ImageView) v0(R.id.iv_more_menu)).setOnClickListener(new t(5, this));
        x0();
    }

    public View v0(int i) {
        if (this.a0 == null) {
            this.a0 = new HashMap();
        }
        View view = (View) this.a0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.I;
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.a0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final HomeTalentViewModel w0() {
        return (HomeTalentViewModel) this.Y.getValue();
    }

    public final void x0() {
        HomeTalentViewModel w02 = w0();
        Objects.requireNonNull(w02);
        StringBuilder sb = new StringBuilder();
        sb.append("Bearer ");
        String J = o0.b.a.a.a.J(w02.h, sb);
        w02.e.i(o0.a.a.b.c.a.f);
        x0.a.j.a i = w02.i();
        o0.a.a.b.d.a aVar = w02.h;
        if (J != null) {
            f.e(i, aVar.a.a.L(J), new f(w02), null, new g(w02), 4);
        } else {
            i.f("token");
            throw null;
        }
    }
}
