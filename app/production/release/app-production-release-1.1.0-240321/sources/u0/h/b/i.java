package u0.h.b;

import android.app.Notification;
import android.graphics.Bitmap;

public class i extends l {
    public Bitmap b;
    public Bitmap c;
    public boolean d;

    @Override // u0.h.b.l
    public void a(g gVar) {
        Notification.BigPictureStyle bigPicture = new Notification.BigPictureStyle(((m) gVar).a).setBigContentTitle(null).bigPicture(this.b);
        if (this.d) {
            bigPicture.bigLargeIcon(this.c);
        }
    }
}
