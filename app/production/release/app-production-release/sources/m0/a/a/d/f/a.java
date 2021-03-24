package m0.a.a.d.f;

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
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.HashMap;
import java.util.Objects;
import m0.a.a.e.f;
import m0.a.a.e.h.g;
import n0.a.a.a.u0.m.o1.c;
import n0.h;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class a extends g {
    public final n0.g Y = m0.k.a.a.X1(h.NONE, new C0018a(this, null, null));
    public final BroadcastReceiver Z = new b(this);
    public HashMap a0;

    /* renamed from: m0.a.a.d.f.a$a  reason: collision with other inner class name */
    public static final class C0018a extends j implements n0.z.b.a<HomeTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0018a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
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
            return layoutInflater.inflate(2131558462, viewGroup, false);
        }
        i.f("inflater");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void M() {
        this.G = true;
        f.c();
    }

    @Override // androidx.fragment.app.Fragment, m0.a.a.e.h.g
    public void N() {
        super.N();
        HashMap hashMap = this.a0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.a0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void u0() {
        w0().g.d(this, new b(this));
        w0().d.d(this, new c(this));
        w0().f.d(this, new d(this));
        w0().e.d(this, new e(this));
        Context h = h();
        if (h != null) {
            s0.q.a.a.a(h).b(this.Z, new IntentFilter("hometalent"));
        }
        ((CardView) v0(2131362023)).setOnClickListener(new t(0, this));
        ((CardView) v0(2131362016)).setOnClickListener(new t(1, this));
        ((CardView) v0(2131362026)).setOnClickListener(new t(2, this));
        ((CircleImageView) v0(2131362221)).setOnClickListener(new t(3, this));
        ((CardView) v0(2131362032)).setOnClickListener(new t(4, this));
        ((ImageView) v0(2131362208)).setOnClickListener(new t(5, this));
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
        String J = m0.b.a.a.a.J(w02.h, sb);
        w02.e.i(m0.a.a.b.c.a.f);
        v0.a.j.a i = w02.i();
        m0.a.a.b.d.a aVar = w02.h;
        if (J != null) {
            f.e(i, aVar.a.a.J(J), new f(w02), null, new g(w02), 4);
        } else {
            i.f("token");
            throw null;
        }
    }
}
