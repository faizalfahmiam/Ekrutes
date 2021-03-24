package m0.a.a.d.g;

import com.csdev.ekrutes.industriui.jobtalent.QrScanActivity;
import n0.z.c.i;
import x0.a.a.a.d;
import x0.a.a.b.a;

public final class r implements Runnable {
    public final /* synthetic */ QrScanActivity f;

    public r(QrScanActivity qrScanActivity) {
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
