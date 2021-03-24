package u0.l.b;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import u0.l.b.q;

public class c extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler Y;
    public Runnable Z = new a();
    public DialogInterface.OnCancelListener a0 = new b();
    public DialogInterface.OnDismissListener b0 = new DialogInterface$OnDismissListenerC0238c();
    public int c0 = 0;
    public int d0 = 0;
    public boolean e0 = true;
    public boolean f0 = true;
    public int g0 = -1;
    public boolean h0;
    public Dialog i0;
    public boolean j0;
    public boolean k0;
    public boolean l0;

    public class a implements Runnable {
        public a() {
        }

        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            c cVar = c.this;
            cVar.b0.onDismiss(cVar.i0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            c cVar = c.this;
            Dialog dialog = cVar.i0;
            if (dialog != null) {
                cVar.onCancel(dialog);
            }
        }
    }

    /* renamed from: u0.l.b.c$c  reason: collision with other inner class name */
    public class DialogInterface$OnDismissListenerC0238c implements DialogInterface.OnDismissListener {
        public DialogInterface$OnDismissListenerC0238c() {
        }

        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            c cVar = c.this;
            Dialog dialog = cVar.i0;
            if (dialog != null) {
                cVar.onDismiss(dialog);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void C(Bundle bundle) {
        Bundle bundle2;
        this.G = true;
        if (this.f0) {
            View view = this.I;
            if (this.i0 != null) {
                if (view != null) {
                    if (view.getParent() == null) {
                        this.i0.setContentView(view);
                    } else {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                }
                e e = e();
                if (e != null) {
                    this.i0.setOwnerActivity(e);
                }
                this.i0.setCancelable(this.e0);
                this.i0.setOnCancelListener(this.a0);
                this.i0.setOnDismissListener(this.b0);
                if (bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
                    this.i0.onRestoreInstanceState(bundle2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void F(Context context) {
        super.F(context);
        if (!this.l0) {
            this.k0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void I(Bundle bundle) {
        super.I(bundle);
        this.Y = new Handler();
        this.f0 = this.A == 0;
        if (bundle != null) {
            this.c0 = bundle.getInt("android:style", 0);
            this.d0 = bundle.getInt("android:theme", 0);
            this.e0 = bundle.getBoolean("android:cancelable", true);
            this.f0 = bundle.getBoolean("android:showsDialog", this.f0);
            this.g0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void N() {
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            this.j0 = true;
            dialog.setOnDismissListener(null);
            this.i0.dismiss();
            if (!this.k0) {
                onDismiss(this.i0);
            }
            this.i0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O() {
        this.G = true;
        if (!this.l0 && !this.k0) {
            this.k0 = true;
        }
    }

    /* JADX INFO: finally extract failed */
    @Override // androidx.fragment.app.Fragment
    public LayoutInflater P(Bundle bundle) {
        LayoutInflater n = n();
        if (!this.f0 || this.h0) {
            return n;
        }
        try {
            this.h0 = true;
            Dialog u02 = u0(bundle);
            this.i0 = u02;
            int i = this.c0;
            if (!(i == 1 || i == 2)) {
                if (i != 3) {
                    this.h0 = false;
                    return n.cloneInContext(v0().getContext());
                }
                Window window = u02.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            }
            u02.requestWindowFeature(1);
            this.h0 = false;
            return n.cloneInContext(v0().getContext());
        } catch (Throwable th) {
            this.h0 = false;
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Y(Bundle bundle) {
        Dialog dialog = this.i0;
        if (dialog != null) {
            bundle.putBundle("android:savedDialogState", dialog.onSaveInstanceState());
        }
        int i = this.c0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.d0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.e0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.g0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void Z() {
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            this.j0 = false;
            dialog.show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void a0() {
        this.G = true;
        Dialog dialog = this.i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.j0) {
            t0(true, true);
        }
    }

    public final void t0(boolean z, boolean z2) {
        if (!this.k0) {
            this.k0 = true;
            this.l0 = false;
            Dialog dialog = this.i0;
            if (dialog != null) {
                dialog.setOnDismissListener(null);
                this.i0.dismiss();
                if (!z2) {
                    if (Looper.myLooper() == this.Y.getLooper()) {
                        onDismiss(this.i0);
                    } else {
                        this.Y.post(this.Z);
                    }
                }
            }
            this.j0 = true;
            if (this.g0 >= 0) {
                q p = p();
                int i = this.g0;
                if (i >= 0) {
                    p.z(new q.g(null, i, 1), false);
                    this.g0 = -1;
                    return;
                }
                throw new IllegalArgumentException(o0.b.a.a.a.c("Bad id: ", i));
            }
            a aVar = new a(p());
            aVar.n(this);
            if (z) {
                aVar.f(true);
            } else {
                aVar.c();
            }
        }
    }

    public Dialog u0(Bundle bundle) {
        return new Dialog(h0(), this.d0);
    }

    public final Dialog v0() {
        Dialog dialog = this.i0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void w0(q qVar, String str) {
        this.k0 = false;
        this.l0 = true;
        a aVar = new a(qVar);
        aVar.g(0, this, str, 1);
        aVar.c();
    }
}
