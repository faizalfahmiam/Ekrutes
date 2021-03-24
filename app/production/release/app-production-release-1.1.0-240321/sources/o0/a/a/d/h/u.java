package o0.a.a.d.h;

import com.csdev.ekrutes.industriui.jobtalent.QrScanActivity;
import p0.z.c.i;
import z0.a.a.a.d;
import z0.a.a.b.a;

public final class u implements Runnable {
    public final /* synthetic */ QrScanActivity f;

    public u(QrScanActivity qrScanActivity) {
        this.f = qrScanActivity;
    }

    public final void run() {
        QrScanActivity qrScanActivity = this.f;
        a aVar = qrScanActivity.u;
        if (aVar != null) {
            aVar.A = qrScanActivity;
            d dVar = aVar.g;
            if (dVar != null) {
                dVar.e();
                return;
            }
            return;
        }
        i.g("mScannerView");
        throw null;
    }
}
