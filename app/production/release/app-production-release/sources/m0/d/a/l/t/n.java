package m0.d.a.l.t;

import android.content.res.AssetManager;
import java.io.InputStream;

public class n extends b<InputStream> {
    public n(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // m0.d.a.l.t.d
    public Class<InputStream> a() {
        return InputStream.class;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m0.d.a.l.t.b
    public void c(InputStream inputStream) {
        inputStream.close();
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // m0.d.a.l.t.b
    public InputStream d(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
