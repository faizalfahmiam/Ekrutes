package s0.s;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import s0.s.q;

@q.b("activity")
public class a extends q<C0228a> {
    public Context a;
    public Activity b;

    /* renamed from: s0.s.a$a  reason: collision with other inner class name */
    public static class C0228a extends j {
        public Intent n;
        public String o;

        public C0228a(q<? extends C0228a> qVar) {
            super(qVar);
        }

        @Override // s0.s.j
        public void l(Context context, AttributeSet attributeSet) {
            super.l(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s.a);
            String string = obtainAttributes.getString(4);
            if (string != null) {
                string = string.replace("${applicationId}", context.getPackageName());
            }
            if (this.n == null) {
                this.n = new Intent();
            }
            this.n.setPackage(string);
            String string2 = obtainAttributes.getString(0);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                ComponentName componentName = new ComponentName(context, string2);
                if (this.n == null) {
                    this.n = new Intent();
                }
                this.n.setComponent(componentName);
            }
            String string3 = obtainAttributes.getString(1);
            if (this.n == null) {
                this.n = new Intent();
            }
            this.n.setAction(string3);
            String string4 = obtainAttributes.getString(2);
            if (string4 != null) {
                Uri parse = Uri.parse(string4);
                if (this.n == null) {
                    this.n = new Intent();
                }
                this.n.setData(parse);
            }
            this.o = obtainAttributes.getString(3);
            obtainAttributes.recycle();
        }

        @Override // s0.s.j
        public boolean m() {
            return false;
        }

        @Override // s0.s.j
        public String toString() {
            Intent intent = this.n;
            String str = null;
            ComponentName component = intent == null ? null : intent.getComponent();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (component != null) {
                sb.append(" class=");
                sb.append(component.getClassName());
            } else {
                Intent intent2 = this.n;
                if (intent2 != null) {
                    str = intent2.getAction();
                }
                if (str != null) {
                    sb.append(" action=");
                    sb.append(str);
                }
            }
            return sb.toString();
        }
    }

    public static final class b implements q.a {
    }

    public a(Context context) {
        this.a = context;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.b = (Activity) context;
                return;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
    }

    /* Return type fixed from 's0.s.j' to match base method */
    @Override // s0.s.q
    public C0228a a() {
        return new C0228a(this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [s0.s.j, android.os.Bundle, s0.s.o, s0.s.q$a] */
    @Override // s0.s.q
    public j b(C0228a aVar, Bundle bundle, o oVar, q.a aVar2) {
        Activity activity;
        Intent intent;
        int intExtra;
        C0228a aVar3 = aVar;
        if (aVar3.n != null) {
            Intent intent2 = new Intent(aVar3.n);
            if (bundle != null) {
                intent2.putExtras(bundle);
                String str = aVar3.o;
                if (!TextUtils.isEmpty(str)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(str);
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        if (bundle.containsKey(group)) {
                            matcher.appendReplacement(stringBuffer, BuildConfig.FLAVOR);
                            stringBuffer.append(Uri.encode(bundle.get(group).toString()));
                        } else {
                            throw new IllegalArgumentException("Could not find " + group + " in " + bundle + " to fill data pattern " + str);
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    intent2.setData(Uri.parse(stringBuffer.toString()));
                }
            }
            boolean z = aVar2 instanceof b;
            int i = 0;
            if (z) {
                Objects.requireNonNull((b) aVar2);
                intent2.addFlags(0);
            }
            if (!(this.a instanceof Activity)) {
                intent2.addFlags(268435456);
            }
            if (oVar != null && oVar.a) {
                intent2.addFlags(536870912);
            }
            Activity activity2 = this.b;
            if (!(activity2 == null || (intent = activity2.getIntent()) == null || (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) == 0)) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
            }
            intent2.putExtra("android-support-navigation:ActivityNavigator:current", aVar3.h);
            if (oVar != null) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", oVar.f);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", oVar.g);
            }
            if (z) {
                Objects.requireNonNull((b) aVar2);
            }
            this.a.startActivity(intent2);
            if (oVar == null || (activity = this.b) == null) {
                return null;
            }
            int i2 = oVar.d;
            int i3 = oVar.e;
            if (i2 == -1 && i3 == -1) {
                return null;
            }
            if (i2 == -1) {
                i2 = 0;
            }
            if (i3 != -1) {
                i = i3;
            }
            activity.overridePendingTransition(i2, i);
            return null;
        }
        throw new IllegalStateException(m0.b.a.a.a.k(m0.b.a.a.a.s("Destination "), aVar3.h, " does not have an Intent set."));
    }

    @Override // s0.s.q
    public boolean e() {
        Activity activity = this.b;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }
}
