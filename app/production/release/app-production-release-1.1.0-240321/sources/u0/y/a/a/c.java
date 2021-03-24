package u0.y.a.a;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import u0.h.c.c.h;

public class c {

    public static class a implements TypeEvaluator<u0.h.d.c[]> {
        public u0.h.d.c[] a;

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
        @Override // android.animation.TypeEvaluator
        public u0.h.d.c[] evaluate(float f, u0.h.d.c[] cVarArr, u0.h.d.c[] cVarArr2) {
            u0.h.d.c[] cVarArr3 = cVarArr;
            u0.h.d.c[] cVarArr4 = cVarArr2;
            if (u0.h.b.c.d(cVarArr3, cVarArr4)) {
                if (!u0.h.b.c.d(this.a, cVarArr3)) {
                    this.a = u0.h.b.c.u(cVarArr3);
                }
                for (int i = 0; i < cVarArr3.length; i++) {
                    u0.h.d.c cVar = this.a[i];
                    u0.h.d.c cVar2 = cVarArr3[i];
                    u0.h.d.c cVar3 = cVarArr4[i];
                    Objects.requireNonNull(cVar);
                    cVar.a = cVar2.a;
                    int i2 = 0;
                    while (true) {
                        float[] fArr = cVar2.b;
                        if (i2 >= fArr.length) {
                            break;
                        }
                        cVar.b[i2] = (cVar3.b[i2] * f) + ((1.0f - f) * fArr[i2]);
                        i2++;
                    }
                }
                return this.a;
            }
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v14, resolved type: android.animation.AnimatorSet */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0326  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.animation.Animator a(android.content.Context r22, android.content.res.Resources r23, android.content.res.Resources.Theme r24, org.xmlpull.v1.XmlPullParser r25, android.util.AttributeSet r26, android.animation.AnimatorSet r27, int r28, float r29) {
        /*
        // Method dump skipped, instructions count: 888
        */
        throw new UnsupportedOperationException("Method not decompiled: u0.y.a.a.c.a(android.content.Context, android.content.res.Resources, android.content.res.Resources$Theme, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.animation.AnimatorSet, int, float):android.animation.Animator");
    }

    public static Keyframe b(Keyframe keyframe, float f) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i, int i2, int i3, String str) {
        PropertyValuesHolder propertyValuesHolder;
        PropertyValuesHolder propertyValuesHolder2;
        TypedValue peekValue = typedArray.peekValue(i2);
        boolean z = peekValue != null;
        int i4 = z ? peekValue.type : 0;
        TypedValue peekValue2 = typedArray.peekValue(i3);
        boolean z2 = peekValue2 != null;
        int i5 = z2 ? peekValue2.type : 0;
        if (i == 4) {
            i = ((!z || !d(i4)) && (!z2 || !d(i5))) ? 0 : 3;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolder3 = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            u0.h.d.c[] r = u0.h.b.c.r(string);
            u0.h.d.c[] r2 = u0.h.b.c.r(string2);
            if (r == null && r2 == null) {
                return null;
            }
            if (r != null) {
                a aVar = new a();
                if (r2 == null) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofObject(str, aVar, r);
                } else if (u0.h.b.c.d(r, r2)) {
                    propertyValuesHolder2 = PropertyValuesHolder.ofObject(str, aVar, r, r2);
                } else {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                return propertyValuesHolder2;
            } else if (r2 == null) {
                return null;
            } else {
                return PropertyValuesHolder.ofObject(str, new a(), r2);
            }
        } else {
            d dVar = i == 3 ? d.a : null;
            if (z3) {
                if (z) {
                    float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                    if (z2) {
                        propertyValuesHolder = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                    } else {
                        propertyValuesHolder = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                }
            } else if (z) {
                int dimension2 = i4 == 5 ? (int) typedArray.getDimension(i2, 0.0f) : d(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
                if (z2) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                } else {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, dimension2);
                }
            } else {
                if (z2) {
                    propertyValuesHolder = PropertyValuesHolder.ofInt(str, i5 == 5 ? (int) typedArray.getDimension(i3, 0.0f) : d(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0));
                }
                if (propertyValuesHolder3 == null && dVar != null) {
                    propertyValuesHolder3.setEvaluator(dVar);
                    return propertyValuesHolder3;
                }
            }
            propertyValuesHolder3 = propertyValuesHolder;
            return propertyValuesHolder3 == null ? propertyValuesHolder3 : propertyValuesHolder3;
        }
    }

    public static boolean d(int i) {
        return i >= 28 && i <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) {
        TypedArray typedArray;
        ValueAnimator valueAnimator2;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        PropertyValuesHolder propertyValuesHolder;
        TypedArray e = h.e(resources, theme, attributeSet, a.g);
        TypedArray e2 = h.e(resources, theme, attributeSet, a.k);
        ValueAnimator valueAnimator4 = valueAnimator == null ? new ValueAnimator() : valueAnimator;
        int i = 300;
        if (h.c(xmlPullParser, "duration")) {
            i = e.getInt(1, 300);
        }
        long j = (long) i;
        int i2 = 0;
        long j2 = (long) (!h.c(xmlPullParser, "startOffset") ? 0 : e.getInt(2, 0));
        int i3 = !h.c(xmlPullParser, "valueType") ? 4 : e.getInt(7, 4);
        if (h.c(xmlPullParser, "valueFrom") && h.c(xmlPullParser, "valueTo")) {
            if (i3 == 4) {
                TypedValue peekValue = e.peekValue(5);
                boolean z = peekValue != null;
                int i4 = z ? peekValue.type : 0;
                TypedValue peekValue2 = e.peekValue(6);
                boolean z2 = peekValue2 != null;
                i3 = ((!z || !d(i4)) && (!z2 || !d(z2 ? peekValue2.type : 0))) ? 0 : 3;
            }
            PropertyValuesHolder c = c(e, i3, 5, 6, BuildConfig.FLAVOR);
            if (c != null) {
                valueAnimator4.setValues(c);
            }
        }
        valueAnimator4.setDuration(j);
        valueAnimator4.setStartDelay(j2);
        valueAnimator4.setRepeatCount(!h.c(xmlPullParser, "repeatCount") ? 0 : e.getInt(3, 0));
        valueAnimator4.setRepeatMode(!h.c(xmlPullParser, "repeatMode") ? 1 : e.getInt(4, 1));
        if (e2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator4;
            String b = h.b(e2, xmlPullParser, "pathData", 1);
            if (b != null) {
                String b2 = h.b(e2, xmlPullParser, "propertyXName", 2);
                String b3 = h.b(e2, xmlPullParser, "propertyYName", 3);
                if (b2 == null && b3 == null) {
                    throw new InflateException(e2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path s = u0.h.b.c.s(b);
                float f2 = 0.5f * f;
                PathMeasure pathMeasure = new PathMeasure(s, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float f3 = 0.0f;
                do {
                    f3 += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(f3));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(s, false);
                int min = Math.min(100, ((int) (f3 / f2)) + 1);
                float[] fArr = new float[min];
                float[] fArr2 = new float[min];
                float[] fArr3 = new float[2];
                float f4 = f3 / ((float) (min - 1));
                valueAnimator2 = valueAnimator4;
                typedArray = e;
                int i5 = 0;
                float f5 = 0.0f;
                while (true) {
                    propertyValuesHolder = null;
                    if (i2 >= min) {
                        break;
                    }
                    pathMeasure2.getPosTan(f5 - ((Float) arrayList.get(i5)).floatValue(), fArr3, null);
                    fArr[i2] = fArr3[0];
                    fArr2[i2] = fArr3[1];
                    f5 += f4;
                    int i6 = i5 + 1;
                    if (i6 < arrayList.size() && f5 > ((Float) arrayList.get(i6)).floatValue()) {
                        pathMeasure2.nextContour();
                        i5 = i6;
                    }
                    i2++;
                    min = min;
                }
                PropertyValuesHolder ofFloat = b2 != null ? PropertyValuesHolder.ofFloat(b2, fArr) : null;
                if (b3 != null) {
                    propertyValuesHolder = PropertyValuesHolder.ofFloat(b3, fArr2);
                }
                if (ofFloat == null) {
                    i2 = 0;
                    objectAnimator.setValues(propertyValuesHolder);
                } else {
                    i2 = 0;
                    if (propertyValuesHolder == null) {
                        objectAnimator.setValues(ofFloat);
                    } else {
                        objectAnimator.setValues(ofFloat, propertyValuesHolder);
                    }
                }
            } else {
                valueAnimator2 = valueAnimator4;
                typedArray = e;
                objectAnimator.setPropertyName(h.b(e2, xmlPullParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator4;
            typedArray = e;
        }
        if (!h.c(xmlPullParser, "interpolator")) {
            typedArray2 = typedArray;
        } else {
            typedArray2 = typedArray;
            i2 = typedArray2.getResourceId(i2, i2);
        }
        if (i2 > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(AnimationUtils.loadInterpolator(context, i2));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (e2 != null) {
            e2.recycle();
        }
        return valueAnimator3;
    }
}
