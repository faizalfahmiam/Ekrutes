package d1;

import java.lang.reflect.Array;
import javax.annotation.Nullable;

public class v extends w<Object> {
    public final /* synthetic */ w a;

    public v(w wVar) {
        this.a = wVar;
    }

    @Override // d1.w
    public void a(y yVar, @Nullable Object obj) {
        if (obj != null) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                this.a.a(yVar, Array.get(obj, i));
            }
        }
    }
}
