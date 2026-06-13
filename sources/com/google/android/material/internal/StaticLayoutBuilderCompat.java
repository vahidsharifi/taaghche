package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import defpackage.p12;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class StaticLayoutBuilderCompat {
    public static final int m;
    public static boolean n;

    @Nullable
    public static Constructor<StaticLayout> o;

    @Nullable
    public static Object p;
    public CharSequence a;
    public final TextPaint b;
    public final int c;
    public int d;
    public boolean k;
    public Layout.Alignment e = Layout.Alignment.ALIGN_NORMAL;
    public int f = Integer.MAX_VALUE;
    public float g = 0.0f;
    public float h = 1.0f;
    public int i = m;
    public boolean j = true;

    @Nullable
    public TextUtils.TruncateAt l = null;

    public static class StaticLayoutBuilderCompatException extends Exception {
        /* JADX WARN: Illegal instructions before constructor call */
        public StaticLayoutBuilderCompatException(Throwable th) {
            StringBuilder sbA = p12.a("Error thrown initializing StaticLayout ");
            sbA.append(th.getMessage());
            super(sbA.toString(), th);
        }
    }

    static {
        m = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
        this.d = charSequence.length();
    }

    public final StaticLayout a() throws StaticLayoutBuilderCompatException {
        Class<?> cls;
        if (this.a == null) {
            this.a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.a;
        if (this.f == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.b, iMax, this.l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.d);
        this.d = iMin;
        int i = Build.VERSION.SDK_INT;
        if (i >= 23) {
            if (this.k && this.f == 1) {
                this.e = Layout.Alignment.ALIGN_OPPOSITE;
            }
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, this.b, iMax);
            builderObtain.setAlignment(this.e);
            builderObtain.setIncludePad(this.j);
            builderObtain.setTextDirection(this.k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            TextUtils.TruncateAt truncateAt = this.l;
            if (truncateAt != null) {
                builderObtain.setEllipsize(truncateAt);
            }
            builderObtain.setMaxLines(this.f);
            float f = this.g;
            if (f != 0.0f || this.h != 1.0f) {
                builderObtain.setLineSpacing(f, this.h);
            }
            if (this.f > 1) {
                builderObtain.setHyphenationFrequency(this.i);
            }
            return builderObtain.build();
        }
        if (!n) {
            try {
                boolean z = this.k && i >= 23;
                if (i >= 18) {
                    cls = TextDirectionHeuristic.class;
                    p = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                } else {
                    ClassLoader classLoader = StaticLayoutBuilderCompat.class.getClassLoader();
                    String str = this.k ? "RTL" : "LTR";
                    Class<?> clsLoadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                    Class<?> clsLoadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                    p = clsLoadClass2.getField(str).get(clsLoadClass2);
                    cls = clsLoadClass;
                }
                Class cls2 = Integer.TYPE;
                Class cls3 = Float.TYPE;
                Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
                o = declaredConstructor;
                declaredConstructor.setAccessible(true);
                n = true;
            } catch (Exception e) {
                throw new StaticLayoutBuilderCompatException(e);
            }
        }
        try {
            return (StaticLayout) ((Constructor) Preconditions.checkNotNull(o)).newInstance(charSequenceEllipsize, 0, Integer.valueOf(this.d), this.b, Integer.valueOf(iMax), this.e, Preconditions.checkNotNull(p), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.j), null, Integer.valueOf(iMax), Integer.valueOf(this.f));
        } catch (Exception e2) {
            throw new StaticLayoutBuilderCompatException(e2);
        }
    }
}
