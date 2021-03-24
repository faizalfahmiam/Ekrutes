package m0.a.a.c.c;

import com.csdev.ekrutes.generalui.splash.SplashActivity;
import com.csdev.ekrutes.generalui.splash.SplashViewModel;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import java.util.List;
import m0.a.a.e.f;
import m0.a.a.e.g;
import n0.t;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class b implements MultiplePermissionsListener {
    public final /* synthetic */ SplashActivity a;

    public static final class a extends j implements l<String, t> {
        public final /* synthetic */ b g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(b bVar) {
            super(1);
            this.g = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // n0.z.b.l
        public t i(String str) {
            String str2 = str;
            if (str2 != null) {
                f.b(this.g.a.v, 1500, new a(this, str2));
                return t.a;
            }
            i.f("it");
            throw null;
        }
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public b(SplashActivity splashActivity) {
        this.a = splashActivity;
    }

    @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
        if (list == null) {
            i.f("permissions");
            throw null;
        } else if (permissionToken != null) {
            for (PermissionRequest permissionRequest : list) {
                StringBuilder s = m0.b.a.a.a.s("Permission");
                s.append(permissionRequest.getName().toString());
                f.d(s.toString());
            }
            permissionToken.continuePermissionRequest();
        } else {
            i.f("token");
            throw null;
        }
    }

    @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
    public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {
        if (multiplePermissionsReport != null) {
            if (multiplePermissionsReport.areAllPermissionsGranted()) {
                SplashActivity splashActivity = this.a;
                g<String> gVar = ((SplashViewModel) splashActivity.u.getValue()).d;
                a aVar = new a(this);
                if (splashActivity == null) {
                    i.f("$this$observe");
                    throw null;
                } else if (gVar != null) {
                    gVar.d(splashActivity, new m0.a.a.e.i.a(aVar));
                } else {
                    i.f("liveData");
                    throw null;
                }
            }
            if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
                f.d("All permission permanently denied");
                return;
            }
            return;
        }
        i.f("report");
        throw null;
    }
}
