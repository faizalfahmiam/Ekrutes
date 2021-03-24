package m0.h.a.b.e.e;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;
import m0.h.a.b.e.e.n3;
import m0.h.a.b.e.e.w2;
import m0.h.a.b.e.e.x2;

public abstract class x2<MessageType extends x2<MessageType, BuilderType>, BuilderType extends w2<MessageType, BuilderType>> implements o5 {
    public int zza = 0;

    public static <T> void f(Iterable<T> iterable, List<? super T> list) {
        Charset charset = j4.a;
        Objects.requireNonNull(iterable);
        if (iterable instanceof z4) {
            List<?> d = ((z4) iterable).d();
            z4 z4Var = (z4) list;
            int size = list.size();
            for (Object obj : d) {
                if (obj == null) {
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(z4Var.size() - size);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    int size2 = z4Var.size();
                    while (true) {
                        size2--;
                        if (size2 >= size) {
                            z4Var.remove(size2);
                        } else {
                            throw new NullPointerException(sb2);
                        }
                    }
                } else if (obj instanceof g3) {
                    z4Var.y((g3) obj);
                } else {
                    z4Var.add((String) obj);
                }
            }
        } else if (iterable instanceof z5) {
            list.addAll((Collection) iterable);
        } else {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size3 = list.size();
            for (T t : iterable) {
                if (t == null) {
                    StringBuilder sb3 = new StringBuilder(37);
                    sb3.append("Element at index ");
                    sb3.append(list.size() - size3);
                    sb3.append(" is null.");
                    String sb4 = sb3.toString();
                    int size4 = list.size();
                    while (true) {
                        size4--;
                        if (size4 >= size3) {
                            list.remove(size4);
                        } else {
                            throw new NullPointerException(sb4);
                        }
                    }
                } else {
                    list.add(t);
                }
            }
        }
    }

    public final byte[] g() {
        g4 g4Var = (g4) this;
        try {
            int e = g4Var.e();
            byte[] bArr = new byte[e];
            Logger logger = n3.b;
            n3.a aVar = new n3.a(bArr, e);
            g4Var.d(aVar);
            if (aVar.a() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(10 + name.length() + 62);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    public int h() {
        throw new UnsupportedOperationException();
    }

    public void i(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // m0.h.a.b.e.e.o5
    public final g3 k() {
        g4 g4Var = (g4) this;
        try {
            int e = g4Var.e();
            g3 g3Var = g3.g;
            byte[] bArr = new byte[e];
            Logger logger = n3.b;
            n3.a aVar = new n3.a(bArr, e);
            g4Var.d(aVar);
            if (aVar.a() == 0) {
                return new l3(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 62 + 10);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }
}
