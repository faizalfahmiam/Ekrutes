package n0.a.a.a.t0;

import java.util.Arrays;
import java.util.Map;
import m0.b.a.a.a;
import n0.z.b.l;
import n0.z.c.i;
import n0.z.c.j;

public final class e extends j implements l<Map.Entry<? extends String, ? extends Object>, String> {
    public static final e g = new e();

    public e() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // n0.z.b.l
    public String i(Map.Entry<? extends String, ? extends Object> entry) {
        Map.Entry<? extends String, ? extends Object> entry2 = entry;
        if (entry2 != null) {
            String str = (String) entry2.getKey();
            Object value = entry2.getValue();
            return a.L(str, '=', value instanceof boolean[] ? Arrays.toString((boolean[]) value) : value instanceof char[] ? Arrays.toString((char[]) value) : value instanceof byte[] ? Arrays.toString((byte[]) value) : value instanceof short[] ? Arrays.toString((short[]) value) : value instanceof int[] ? Arrays.toString((int[]) value) : value instanceof float[] ? Arrays.toString((float[]) value) : value instanceof long[] ? Arrays.toString((long[]) value) : value instanceof double[] ? Arrays.toString((double[]) value) : value instanceof Object[] ? Arrays.toString((Object[]) value) : value.toString());
        }
        i.f("entry");
        throw null;
    }
}
