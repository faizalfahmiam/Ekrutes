package m0.a.a.d.g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.csdev.ekrutes.industriui.jobtalent.JobTalentViewModel;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.karumi.dexter.BuildConfig;
import java.util.HashMap;
import m0.a.a.e.f;
import m0.a.a.e.h.g;
import n0.h;
import n0.q;
import n0.z.c.i;
import n0.z.c.j;
import n0.z.c.u;
import s0.o.y;

public final class a extends g {

    /* renamed from: m0  reason: collision with root package name */
    public static final /* synthetic */ int f20m0 = 0;
    public int Y;
    public int Z;
    public int a0;
    public final int b0 = 221;
    public String c0 = BuildConfig.FLAVOR;
    public LinearLayoutManager d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public int h0 = 1;
    public final n0.g i0 = m0.k.a.a.X1(h.NONE, new C0020a(this, null, null));
    public final n0.g j0 = m0.k.a.a.Y1(b.g);
    public final BroadcastReceiver k0 = new c(this);
    public HashMap l0;

    /* renamed from: m0.a.a.d.g.a$a  reason: collision with other inner class name */
    public static final class C0020a extends j implements n0.z.b.a<JobTalentViewModel> {
        public final /* synthetic */ y g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0020a(y yVar, a1.a.c.n.a aVar, n0.z.b.a aVar2) {
            super(0);
            this.g = yVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public JobTalentViewModel invoke() {
            return n0.a.a.a.u0.m.o1.c.J(this.g, u.a(JobTalentViewModel.class), null, null);
        }
    }

    public static final class b extends j implements n0.z.b.a<v0.a.j.a> {
        public static final b g = new b();

        public b() {
            super(0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // n0.z.b.a
        public v0.a.j.a invoke() {
            return new v0.a.j.a();
        }
    }

    public static final class c extends BroadcastReceiver {
        public final /* synthetic */ a a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(a aVar) {
            this.a = aVar;
        }

        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                i.f("intent");
                throw null;
            } else if (context != null && this.a.y()) {
                a aVar = this.a;
                aVar.h0 = 1;
                aVar.x0().j(this.a.h0, 0);
            }
        }
    }

    public static final /* synthetic */ LinearLayoutManager w0(a aVar) {
        LinearLayoutManager linearLayoutManager = aVar.d0;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        i.g("linearLayoutManager");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void D(int i, int i2, Intent intent) {
        String str;
        String str2;
        JobTalentViewModel jobTalentViewModel;
        String str3;
        String str4;
        if (i2 == -1 && i == this.b0) {
            Integer valueOf = intent != null ? Integer.valueOf(intent.getIntExtra("gajiDari", 0)) : null;
            if (valueOf != null) {
                this.Z = valueOf.intValue();
                this.a0 = intent.getIntExtra("gajiSampai", 0);
                this.Y = intent.getIntExtra("idKota", 0);
                if ((this.c0.length() == 0) && this.Z == 0 && this.a0 == 0 && this.Y == 0) {
                    this.h0 = 1;
                    x0().j(this.h0, 0);
                    return;
                }
                int i3 = this.Y;
                this.g0 = true;
                if (i3 == 0) {
                    jobTalentViewModel = x0();
                    str2 = this.c0;
                    str = String.valueOf(this.Z);
                    str4 = String.valueOf(this.a0);
                    str3 = BuildConfig.FLAVOR;
                } else {
                    jobTalentViewModel = x0();
                    str2 = this.c0;
                    str = String.valueOf(this.Z);
                    str4 = String.valueOf(this.a0);
                    str3 = String.valueOf(this.Y);
                }
                jobTalentViewModel.k(str2, str, str4, str3);
                return;
            }
            throw new q("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View L(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (layoutInflater != null) {
            return layoutInflater.inflate(2131558481, viewGroup, false);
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
        HashMap hashMap = this.l0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void t0() {
        HashMap hashMap = this.l0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // m0.a.a.e.h.g
    public void u0() {
        Context h = h();
        if (h != null) {
            s0.q.a.a.a(h).b(this.k0, new IntentFilter("jobtalent"));
        }
        x0().g.d(this, new e(this));
        x0().d.d(this, new f(this));
        x0().f.d(this, new g(this));
        x0().e.d(this, new h(this));
        ((EditText) v0(2131362076)).setOnEditorActionListener(new i(this));
        ((EditText) v0(2131362076)).addTextChangedListener(new j(this));
        this.h0 = 1;
        x0().j(this.h0, 0);
        ((ImageView) v0(2131362211)).setOnClickListener(new d(0, this));
        ((ExtendedFloatingActionButton) v0(2131362063)).setOnClickListener(new d(1, this));
    }

    public View v0(int i) {
        if (this.l0 == null) {
            this.l0 = new HashMap();
        }
        View view = (View) this.l0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = this.I;
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.l0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final JobTalentViewModel x0() {
        return (JobTalentViewModel) this.i0.getValue();
    }
}
