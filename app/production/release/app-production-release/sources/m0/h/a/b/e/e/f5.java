package m0.h.a.b.e.e;

import java.nio.charset.Charset;

public final class f5 implements e6 {
    public static final p5 b = new e5();
    public final p5 a;

    public f5() {
        p5 p5Var;
        p5[] p5VarArr = new p5[2];
        p5VarArr[0] = e4.a;
        try {
            p5Var = (p5) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            p5Var = b;
        }
        p5VarArr[1] = p5Var;
        h5 h5Var = new h5(p5VarArr);
        Charset charset = j4.a;
        this.a = h5Var;
    }
}
