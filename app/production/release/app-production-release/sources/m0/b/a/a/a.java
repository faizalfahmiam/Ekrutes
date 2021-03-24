package m0.b.a.a;

import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Type;
import java.util.List;
import m0.h.b.h.e.b;
import n0.a.a.a.b0;
import n0.a.a.a.u0.e.q;
import n0.a.a.a.u0.e.z.b;
import n0.a.a.a.u0.m.f1;
import n0.a.a.a.u0.m.n1.g;
import n0.a.a.a.u0.m.n1.j;
import n0.z.c.i;
import n0.z.c.u;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: outline */
public class a {
    public static q A(q qVar, q qVar2) {
        q.c x = q.x(qVar);
        x.o(qVar2);
        return x.q();
    }

    public static void B(String str, int i, String str2) {
        Log.d(str2, str + i);
    }

    public static void C(String str, String str2, b bVar) {
        bVar.b(str + str2);
    }

    public static void D(StringBuilder sb, Fragment fragment, String str) {
        sb.append(fragment);
        Log.d(str, sb.toString());
    }

    public static boolean E(b0.a aVar) {
        return f1.g(aVar.m().f().b());
    }

    public static boolean F(b.C0164b bVar, int i, String str) {
        Boolean f = bVar.d(i);
        i.b(f, str);
        return f.booleanValue();
    }

    public static String G(int i, String str, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    public static String H(EditText editText, String str) {
        i.b(editText, str);
        return editText.getText().toString();
    }

    public static String I(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String J(m0.a.a.b.d.a aVar, StringBuilder sb) {
        sb.append(aVar.c());
        return sb.toString();
    }

    public static String K(Class cls, StringBuilder sb, String str, String str2) {
        sb.append(cls.getSimpleName());
        sb.append(str);
        sb.append(cls.getSimpleName());
        sb.append(str2);
        return sb.toString();
    }

    public static String L(String str, char c, String str2) {
        return str + c + str2;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int b(String str, int i) {
        return String.valueOf(str).length() + i;
    }

    public static String c(String str, int i) {
        return str + i;
    }

    public static String d(String str, int i, String str2, int i2) {
        return str + i + str2 + i2;
    }

    public static String e(String str, long j) {
        return str + j;
    }

    public static String f(String str, Uri uri) {
        return str + uri;
    }

    public static String g(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String h(String str, String str2) {
        return str + str2;
    }

    public static String i(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String j(String str, Type type) {
        return str + type;
    }

    public static String k(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static View m(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }

    public static String n(g gVar, StringBuilder sb) {
        sb.append(u.a(gVar.getClass()));
        return sb.toString();
    }

    public static String o(j jVar, StringBuilder sb) {
        sb.append(u.a(jVar.getClass()));
        return sb.toString();
    }

    public static String p(XmlPullParser xmlPullParser, StringBuilder sb, String str) {
        sb.append(xmlPullParser.getPositionDescription());
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder q(char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        return sb;
    }

    public static StringBuilder r(TextView textView, String str) {
        i.b(textView, str);
        return new StringBuilder();
    }

    public static StringBuilder s(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder t(String str, int i, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder u(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder v(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder w(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static Object x(StringBuilder sb, String str, String str2, List list, int i) {
        sb.append(str);
        sb.append(str2);
        return list.get(i);
    }

    public static StringBuilder y(String str, g gVar, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(gVar);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder z(String str, j jVar, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(jVar);
        sb.append(str2);
        return sb;
    }
}
