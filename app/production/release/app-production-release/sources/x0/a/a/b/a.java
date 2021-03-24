package x0.a.a.b;

import android.content.Context;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import m0.h.d.e;
import m0.h.d.i;
import m0.h.d.k;
import m0.h.d.n;
import x0.a.a.a.d;

public class a extends x0.a.a.a.a {
    public static final List<m0.h.d.a> B;
    public b A;
    public i y;
    public List<m0.h.d.a> z;

    /* renamed from: x0.a.a.b.a$a  reason: collision with other inner class name */
    public class RunnableC0251a implements Runnable {
        public final /* synthetic */ n f;

        public RunnableC0251a(n nVar) {
            this.f = nVar;
        }

        public void run() {
            a aVar = a.this;
            b bVar = aVar.A;
            aVar.A = null;
            d dVar = aVar.g;
            if (dVar != null) {
                dVar.f();
            }
            if (bVar != null) {
                bVar.g(this.f);
            }
        }
    }

    public interface b {
        void g(n nVar);
    }

    static {
        ArrayList arrayList = new ArrayList();
        B = arrayList;
        arrayList.add(m0.h.d.a.AZTEC);
        arrayList.add(m0.h.d.a.CODABAR);
        arrayList.add(m0.h.d.a.CODE_39);
        arrayList.add(m0.h.d.a.CODE_93);
        arrayList.add(m0.h.d.a.CODE_128);
        arrayList.add(m0.h.d.a.DATA_MATRIX);
        arrayList.add(m0.h.d.a.EAN_8);
        arrayList.add(m0.h.d.a.EAN_13);
        arrayList.add(m0.h.d.a.ITF);
        arrayList.add(m0.h.d.a.MAXICODE);
        arrayList.add(m0.h.d.a.PDF_417);
        arrayList.add(m0.h.d.a.QR_CODE);
        arrayList.add(m0.h.d.a.RSS_14);
        arrayList.add(m0.h.d.a.RSS_EXPANDED);
        arrayList.add(m0.h.d.a.UPC_A);
        arrayList.add(m0.h.d.a.UPC_E);
        arrayList.add(m0.h.d.a.UPC_EAN_EXTENSION);
    }

    public a(Context context) {
        super(context);
        c();
    }

    public k b(byte[] bArr, int i, int i2) {
        Rect rect;
        synchronized (this) {
            if (this.i == null) {
                Rect framingRect = this.h.getFramingRect();
                int width = this.h.getWidth();
                int height = this.h.getHeight();
                if (!(framingRect == null || width == 0)) {
                    if (height != 0) {
                        Rect rect2 = new Rect(framingRect);
                        if (i < width) {
                            rect2.left = (rect2.left * i) / width;
                            rect2.right = (rect2.right * i) / width;
                        }
                        if (i2 < height) {
                            rect2.top = (rect2.top * i2) / height;
                            rect2.bottom = (rect2.bottom * i2) / height;
                        }
                        this.i = rect2;
                    }
                }
                rect = null;
            }
            rect = this.i;
        }
        if (rect == null) {
            return null;
        }
        try {
            return new k(bArr, i, i2, rect.left, rect.top, rect.width(), rect.height(), false);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void c() {
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((Object) e.POSSIBLE_FORMATS, (Object) getFormats());
        i iVar = new i();
        this.y = iVar;
        iVar.d(enumMap);
    }

    public Collection<m0.h.d.a> getFormats() {
        List<m0.h.d.a> list = this.z;
        return list == null ? B : list;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079 A[Catch:{ RuntimeException -> 0x00ee }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onPreviewFrame(byte[] r17, android.hardware.Camera r18) {
        /*
        // Method dump skipped, instructions count: 249
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.a.a.b.a.onPreviewFrame(byte[], android.hardware.Camera):void");
    }

    public void setFormats(List<m0.h.d.a> list) {
        this.z = list;
        c();
    }

    public void setResultHandler(b bVar) {
        this.A = bVar;
    }
}
