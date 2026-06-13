package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.XmlRes;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.mu;
import defpackage.nu;
import defpackage.sv3;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class ColorStateListInflaterCompat {
    private static final ThreadLocal<TypedValue> sTempTypedValue = new ThreadLocal<>();

    private ColorStateListInflaterCompat() {
    }

    @NonNull
    public static ColorStateList createFromXml(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return createFromXmlInner(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    @NonNull
    public static ColorStateList createFromXmlInner(@NonNull Resources resources, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return inflate(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    @NonNull
    private static TypedValue getTypedValue() {
        ThreadLocal<TypedValue> threadLocal = sTempTypedValue;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    @Nullable
    public static ColorStateList inflate(@NonNull Resources resources, @XmlRes int i, @Nullable Resources.Theme theme) {
        try {
            return createFromXml(resources, resources.getXml(i), theme);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean isColorInt(@NonNull Resources resources, @ColorRes int i) {
        TypedValue typedValue = getTypedValue();
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        return i2 >= 28 && i2 <= 31;
    }

    @ColorInt
    private static int modulateColorAlpha(@ColorInt int i, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f, @FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 100.0d) float f2) {
        int iB;
        float f3;
        char c = 1;
        float f4 = 100.0f;
        char c2 = 0;
        boolean z = f2 >= 0.0f && f2 <= 100.0f;
        if (f == 1.0f && !z) {
            return i;
        }
        int iClamp = MathUtils.clamp((int) ((Color.alpha(i) * f) + 0.5f), 0, 255);
        if (z) {
            mu muVarA = mu.a(i);
            float f5 = muVarA.a;
            float f6 = muVarA.b;
            sv3 sv3Var = sv3.k;
            if (f6 < 1.0d || Math.round(f2) <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || Math.round(f2) >= 100.0d) {
                iB = nu.b(f2);
            } else {
                float fMin = f5 < 0.0f ? 0.0f : Math.min(360.0f, f5);
                float f7 = f6;
                float f8 = 0.0f;
                mu muVar = null;
                boolean z2 = true;
                while (true) {
                    if (Math.abs(f8 - f6) >= 0.4f) {
                        float f9 = 1000.0f;
                        float f10 = 1000.0f;
                        float f11 = 0.0f;
                        float f12 = 100.0f;
                        mu muVar2 = null;
                        while (true) {
                            if (Math.abs(f11 - f12) <= 0.01f) {
                                f3 = fMin;
                                break;
                            }
                            float f13 = ((f12 - f11) / 2.0f) + f11;
                            int iC = mu.b(f13, f7, fMin).c(sv3.k);
                            float fD = nu.d(Color.red(iC));
                            float fD2 = nu.d(Color.green(iC));
                            float fD3 = nu.d(Color.blue(iC));
                            float[][] fArr = nu.d;
                            float f14 = ((fD3 * fArr[c][2]) + ((fD2 * fArr[c][c]) + (fD * fArr[c][c2]))) / f4;
                            float fCbrt = f14 <= 0.008856452f ? f14 * 903.2963f : (((float) Math.cbrt(f14)) * 116.0f) - 16.0f;
                            float fAbs = Math.abs(f2 - fCbrt);
                            if (fAbs < 0.2f) {
                                mu muVarA2 = mu.a(iC);
                                mu muVarB = mu.b(muVarA2.c, muVarA2.b, fMin);
                                float f15 = muVarA2.d - muVarB.d;
                                f3 = fMin;
                                float f16 = muVarA2.e - muVarB.e;
                                float f17 = muVarA2.f - muVarB.f;
                                float fPow = (float) (Math.pow(Math.sqrt((f17 * f17) + (f16 * f16) + (f15 * f15)), 0.63d) * 1.41d);
                                if (fPow <= 1.0f) {
                                    f10 = fAbs;
                                    f9 = fPow;
                                    muVar2 = muVarA2;
                                }
                            } else {
                                f3 = fMin;
                            }
                            if (f10 == 0.0f && f9 == 0.0f) {
                                break;
                            }
                            if (fCbrt < f2) {
                                f11 = f13;
                            } else {
                                f12 = f13;
                            }
                            fMin = f3;
                            c = 1;
                            f4 = 100.0f;
                            c2 = 0;
                        }
                        mu muVar3 = muVar2;
                        if (!z2) {
                            if (muVar3 == null) {
                                f6 = f7;
                            } else {
                                muVar = muVar3;
                                f8 = f7;
                            }
                            f7 = ((f6 - f8) / 2.0f) + f8;
                            fMin = f3;
                            c = 1;
                            f4 = 100.0f;
                            c2 = 0;
                        } else {
                            if (muVar3 != null) {
                                iB = muVar3.c(sv3Var);
                                break;
                            }
                            f7 = ((f6 - f8) / 2.0f) + f8;
                            fMin = f3;
                            c = 1;
                            f4 = 100.0f;
                            c2 = 0;
                            z2 = false;
                        }
                    } else {
                        iB = muVar == null ? nu.b(f2) : muVar.c(sv3Var);
                    }
                }
            }
        } else {
            iB = i;
        }
        return (iB & ViewCompat.MEASURED_SIZE_MASK) | (iClamp << 24);
    }

    private static TypedArray obtainAttributes(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.content.res.ColorStateList inflate(@androidx.annotation.NonNull android.content.res.Resources r17, @androidx.annotation.NonNull org.xmlpull.v1.XmlPullParser r18, @androidx.annotation.NonNull android.util.AttributeSet r19, @androidx.annotation.Nullable android.content.res.Resources.Theme r20) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ColorStateListInflaterCompat.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):android.content.res.ColorStateList");
    }
}
