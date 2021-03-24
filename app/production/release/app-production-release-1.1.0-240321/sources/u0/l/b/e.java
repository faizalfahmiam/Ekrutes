package u0.l.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import u0.a.c;
import u0.e.d;
import u0.e.i;
import u0.h.b.a;
import u0.o.e;
import u0.o.k;
import u0.o.x;
import u0.o.y;

public class e extends ComponentActivity implements a.b, a.c {
    public final l l;
    public final k m = new k(this);
    public boolean n;
    public boolean o;
    public boolean p = true;
    public boolean q;
    public int r;
    public i<String> s;

    public class a extends n<e> implements y, c {
        public a() {
            super(e.this);
        }

        @Override // u0.o.j
        public u0.o.e a() {
            return e.this.m;
        }

        @Override // u0.l.b.k
        public View b(int i) {
            return e.this.findViewById(i);
        }

        @Override // u0.a.c
        public OnBackPressedDispatcher c() {
            return e.this.j;
        }

        @Override // u0.l.b.k
        public boolean e() {
            Window window = e.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // u0.l.b.n
        public void f(Fragment fragment) {
            e.this.p();
        }

        @Override // u0.l.b.n
        public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            e.this.dump(str, null, printWriter, strArr);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // u0.l.b.n
        public e h() {
            return e.this;
        }

        @Override // u0.o.y
        public x i() {
            return e.this.i();
        }

        @Override // u0.l.b.n
        public LayoutInflater j() {
            return e.this.getLayoutInflater().cloneInContext(e.this);
        }

        @Override // u0.l.b.n
        public boolean k(Fragment fragment) {
            return !e.this.isFinishing();
        }

        @Override // u0.l.b.n
        public void l(Fragment fragment, Intent intent, int i, Bundle bundle) {
            e eVar = e.this;
            eVar.q = true;
            if (i == -1) {
                try {
                    int i2 = u0.h.b.a.b;
                    eVar.startActivityForResult(intent, -1, bundle);
                } catch (Throwable th) {
                    eVar.q = false;
                    throw th;
                }
            } else {
                e.m(i);
                int l = ((eVar.l(fragment) + 1) << 16) + (i & 65535);
                int i3 = u0.h.b.a.b;
                eVar.startActivityForResult(intent, l, bundle);
            }
            eVar.q = false;
        }

        @Override // u0.l.b.n
        public void m() {
            e.this.q();
        }
    }

    public e() {
        a aVar = new a();
        u0.h.b.c.f(aVar, "callbacks == null");
        this.l = new l(aVar);
    }

    public static void m(int i) {
        if ((i & -65536) != 0) {
            throw new IllegalArgumentException("Can only use lower 16 bits for requestCode");
        }
    }

    public static boolean o(q qVar, e.b bVar) {
        e.b bVar2 = e.b.STARTED;
        boolean z = false;
        for (Fragment fragment : qVar.L()) {
            if (fragment != null) {
                n<?> nVar = fragment.w;
                if ((nVar == null ? null : nVar.h()) != null) {
                    z |= o(fragment.g(), bVar);
                }
                l0 l0Var = fragment.T;
                if (l0Var != null) {
                    if (((k) l0Var.a()).b.compareTo(bVar2) >= 0) {
                        fragment.T.f.f(bVar);
                        z = true;
                    }
                }
                if (fragment.S.b.compareTo(bVar2) >= 0) {
                    fragment.S.f(bVar);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // u0.h.b.a.c
    public final void b(int i) {
        if (i != -1) {
            m(i);
        }
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.n);
        printWriter.print(" mResumed=");
        printWriter.print(this.o);
        printWriter.print(" mStopped=");
        printWriter.print(this.p);
        if (getApplication() != null) {
            u0.p.a.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.l.a.i.x(str, fileDescriptor, printWriter, strArr);
    }

    public final int l(Fragment fragment) {
        if (this.s.o() < 65534) {
            while (true) {
                i<String> iVar = this.s;
                int i = this.r;
                if (iVar.f) {
                    iVar.d();
                }
                if (d.a(iVar.g, iVar.i, i) >= 0) {
                    this.r = (this.r + 1) % 65534;
                } else {
                    int i2 = this.r;
                    this.s.m(i2, fragment.i);
                    this.r = (this.r + 1) % 65534;
                    return i2;
                }
            }
        } else {
            throw new IllegalStateException("Too many pending Fragment activity results.");
        }
    }

    public q n() {
        return this.l.a.i;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        this.l.a();
        int i3 = i >> 16;
        if (i3 != 0) {
            int i4 = i3 - 1;
            String e = this.s.e(i4);
            this.s.n(i4);
            if (e == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment I = this.l.a.i.I(e);
            if (I == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + e);
                return;
            }
            I.D(i & 65535, i2, intent);
            return;
        }
        int i5 = u0.h.b.a.b;
        super.onActivityResult(i, i2, intent);
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.l.a();
        this.l.a.i.j(configuration);
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f
    public void onCreate(Bundle bundle) {
        n<?> nVar = this.l.a;
        nVar.i.c(nVar, nVar, null);
        if (bundle != null) {
            Parcelable parcelable = bundle.getParcelable("android:support:fragments");
            n<?> nVar2 = this.l.a;
            if (nVar2 instanceof y) {
                nVar2.i.c0(parcelable);
                if (bundle.containsKey("android:support:next_request_index")) {
                    this.r = bundle.getInt("android:support:next_request_index");
                    int[] intArray = bundle.getIntArray("android:support:request_indicies");
                    String[] stringArray = bundle.getStringArray("android:support:request_fragment_who");
                    if (intArray == null || stringArray == null || intArray.length != stringArray.length) {
                        Log.w("FragmentActivity", "Invalid requestCode mapping in savedInstanceState.");
                    } else {
                        this.s = new i<>(intArray.length);
                        for (int i = 0; i < intArray.length; i++) {
                            this.s.m(intArray[i], stringArray[i]);
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
        }
        if (this.s == null) {
            this.s = new i<>(10);
            this.r = 0;
        }
        super.onCreate(bundle);
        this.m.d(e.a.ON_CREATE);
        this.l.a.i.l();
    }

    public boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0) {
            return super.onCreatePanelMenu(i, menu);
        }
        boolean onCreatePanelMenu = super.onCreatePanelMenu(i, menu);
        l lVar = this.l;
        return onCreatePanelMenu | lVar.a.i.m(menu, getMenuInflater());
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.l.a.i.f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    public void onDestroy() {
        super.onDestroy();
        this.l.a.i.n();
        this.m.d(e.a.ON_DESTROY);
    }

    public void onLowMemory() {
        super.onLowMemory();
        this.l.a.i.o();
    }

    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.l.a.i.q(menuItem);
        }
        if (i != 6) {
            return false;
        }
        return this.l.a.i.k(menuItem);
    }

    public void onMultiWindowModeChanged(boolean z) {
        this.l.a.i.p(z);
    }

    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.l.a();
    }

    public void onPanelClosed(int i, Menu menu) {
        if (i == 0) {
            this.l.a.i.r(menu);
        }
        super.onPanelClosed(i, menu);
    }

    public void onPause() {
        super.onPause();
        this.o = false;
        this.l.a.i.v(3);
        this.m.d(e.a.ON_PAUSE);
    }

    public void onPictureInPictureModeChanged(boolean z) {
        this.l.a.i.t(z);
    }

    public void onPostResume() {
        super.onPostResume();
        this.m.d(e.a.ON_RESUME);
        q qVar = this.l.a.i;
        qVar.t = false;
        qVar.u = false;
        qVar.v(4);
    }

    public boolean onPreparePanel(int i, View view, Menu menu) {
        if (i == 0) {
            return super.onPreparePanel(0, view, menu) | this.l.a.i.u(menu);
        }
        return super.onPreparePanel(i, view, menu);
    }

    @Override // u0.h.b.a.b
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.l.a();
        int i2 = (i >> 16) & 65535;
        if (i2 != 0) {
            int i3 = i2 - 1;
            String e = this.s.e(i3);
            this.s.n(i3);
            if (e == null) {
                Log.w("FragmentActivity", "Activity result delivered for unknown Fragment.");
                return;
            }
            Fragment I = this.l.a.i.I(e);
            if (I == null) {
                Log.w("FragmentActivity", "Activity result no fragment exists for who: " + e);
                return;
            }
            I.W();
        }
    }

    public void onResume() {
        super.onResume();
        this.o = true;
        this.l.a();
        this.l.a.i.B(true);
    }

    @Override // androidx.activity.ComponentActivity, u0.h.b.f
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        do {
        } while (o(n(), e.b.CREATED));
        this.m.d(e.a.ON_STOP);
        Parcelable d0 = this.l.a.i.d0();
        if (d0 != null) {
            bundle.putParcelable("android:support:fragments", d0);
        }
        if (this.s.o() > 0) {
            bundle.putInt("android:support:next_request_index", this.r);
            int[] iArr = new int[this.s.o()];
            String[] strArr = new String[this.s.o()];
            for (int i = 0; i < this.s.o(); i++) {
                iArr[i] = this.s.k(i);
                strArr[i] = this.s.p(i);
            }
            bundle.putIntArray("android:support:request_indicies", iArr);
            bundle.putStringArray("android:support:request_fragment_who", strArr);
        }
    }

    public void onStart() {
        super.onStart();
        this.p = false;
        if (!this.n) {
            this.n = true;
            q qVar = this.l.a.i;
            qVar.t = false;
            qVar.u = false;
            qVar.v(2);
        }
        this.l.a();
        this.l.a.i.B(true);
        this.m.d(e.a.ON_START);
        q qVar2 = this.l.a.i;
        qVar2.t = false;
        qVar2.u = false;
        qVar2.v(3);
    }

    public void onStateNotSaved() {
        this.l.a();
    }

    public void onStop() {
        super.onStop();
        this.p = true;
        do {
        } while (o(n(), e.b.CREATED));
        q qVar = this.l.a.i;
        qVar.u = true;
        qVar.v(2);
        this.m.d(e.a.ON_STOP);
    }

    public void p() {
    }

    @Deprecated
    public void q() {
        invalidateOptionsMenu();
    }

    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i) {
        if (!this.q && i != -1) {
            m(i);
        }
        super.startActivityForResult(intent, i);
    }

    public void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i, Bundle bundle) {
        if (!this.q && i != -1) {
            m(i);
        }
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        if (i != -1) {
            m(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(@SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i != -1) {
            m(i);
        }
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public e(int i) {
        super(i);
        a aVar = new a();
        u0.h.b.c.f(aVar, "callbacks == null");
        this.l = new l(aVar);
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = this.l.a.i.f.onCreateView(null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
