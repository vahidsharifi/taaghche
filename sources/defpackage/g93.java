package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AttrRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;

/* JADX INFO: loaded from: classes2.dex */
public final class g93 {
    public static final bu2 m = new bu2(0.5f);
    public oa0 a;
    public oa0 b;
    public oa0 c;
    public oa0 d;
    public na0 e;
    public na0 f;
    public na0 g;
    public na0 h;
    public fp0 i;
    public fp0 j;
    public fp0 k;
    public fp0 l;

    public g93(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    @NonNull
    public static a a(Context context, @StyleRes int i, @StyleRes int i2) {
        return b(context, i, i2, new e(0));
    }

    @NonNull
    public static a b(Context context, @StyleRes int i, @StyleRes int i2, @NonNull na0 na0Var) {
        if (i2 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
            i = i2;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, b50.a0);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            na0 na0VarE = e(typedArrayObtainStyledAttributes, 5, na0Var);
            na0 na0VarE2 = e(typedArrayObtainStyledAttributes, 8, na0VarE);
            na0 na0VarE3 = e(typedArrayObtainStyledAttributes, 9, na0VarE);
            na0 na0VarE4 = e(typedArrayObtainStyledAttributes, 7, na0VarE);
            na0 na0VarE5 = e(typedArrayObtainStyledAttributes, 6, na0VarE);
            a aVar = new a();
            oa0 oa0VarD = y53.d(i4);
            aVar.a = oa0VarD;
            a.b(oa0VarD);
            aVar.e = na0VarE2;
            oa0 oa0VarD2 = y53.d(i5);
            aVar.b = oa0VarD2;
            a.b(oa0VarD2);
            aVar.f = na0VarE3;
            oa0 oa0VarD3 = y53.d(i6);
            aVar.c = oa0VarD3;
            a.b(oa0VarD3);
            aVar.g = na0VarE4;
            oa0 oa0VarD4 = y53.d(i7);
            aVar.d = oa0VarD4;
            a.b(oa0VarD4);
            aVar.h = na0VarE5;
            return aVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @NonNull
    public static a c(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        return d(context, attributeSet, i, i2, new e(0));
    }

    @NonNull
    public static a d(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2, @NonNull na0 na0Var) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b50.O, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return b(context, resourceId, resourceId2, na0Var);
    }

    @NonNull
    public static na0 e(TypedArray typedArray, int i, @NonNull na0 na0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return na0Var;
        }
        int i2 = typedValuePeekValue.type;
        return i2 == 5 ? new e(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new bu2(typedValuePeekValue.getFraction(1.0f, 1.0f)) : na0Var;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean f(@NonNull RectF rectF) {
        boolean z = this.l.getClass().equals(fp0.class) && this.j.getClass().equals(fp0.class) && this.i.getClass().equals(fp0.class) && this.k.getClass().equals(fp0.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof lz2) && (this.a instanceof lz2) && (this.c instanceof lz2) && (this.d instanceof lz2));
    }

    @NonNull
    public final g93 g(float f) {
        a aVar = new a(this);
        aVar.c(f);
        return aVar.a();
    }

    public static final class a {

        @NonNull
        public oa0 a;

        @NonNull
        public oa0 b;

        @NonNull
        public oa0 c;

        @NonNull
        public oa0 d;

        @NonNull
        public na0 e;

        @NonNull
        public na0 f;

        @NonNull
        public na0 g;

        @NonNull
        public na0 h;

        @NonNull
        public fp0 i;

        @NonNull
        public fp0 j;

        @NonNull
        public fp0 k;

        @NonNull
        public fp0 l;

        public a() {
            this.a = new lz2();
            this.b = new lz2();
            this.c = new lz2();
            this.d = new lz2();
            this.e = new e(0.0f);
            this.f = new e(0.0f);
            this.g = new e(0.0f);
            this.h = new e(0.0f);
            this.i = new fp0();
            this.j = new fp0();
            this.k = new fp0();
            this.l = new fp0();
        }

        public static void b(oa0 oa0Var) {
            if (oa0Var instanceof lz2) {
            } else if (oa0Var instanceof qc0) {
            }
        }

        @NonNull
        public final g93 a() {
            return new g93(this);
        }

        @NonNull
        public final a c(@Dimension float f) {
            i(f);
            k(f);
            g(f);
            e(f);
            return this;
        }

        @NonNull
        public final a d(@Dimension float f) {
            oa0 oa0VarD = y53.d(0);
            this.d = oa0VarD;
            b(oa0VarD);
            e(f);
            return this;
        }

        @NonNull
        public final a e(@Dimension float f) {
            this.h = new e(f);
            return this;
        }

        @NonNull
        public final a f(@Dimension float f) {
            oa0 oa0VarD = y53.d(0);
            this.c = oa0VarD;
            b(oa0VarD);
            g(f);
            return this;
        }

        @NonNull
        public final a g(@Dimension float f) {
            this.g = new e(f);
            return this;
        }

        @NonNull
        public final a h(@Dimension float f) {
            oa0 oa0VarD = y53.d(0);
            this.a = oa0VarD;
            b(oa0VarD);
            i(f);
            return this;
        }

        @NonNull
        public final a i(@Dimension float f) {
            this.e = new e(f);
            return this;
        }

        @NonNull
        public final a j(@Dimension float f) {
            oa0 oa0VarD = y53.d(0);
            this.b = oa0VarD;
            b(oa0VarD);
            k(f);
            return this;
        }

        @NonNull
        public final a k(@Dimension float f) {
            this.f = new e(f);
            return this;
        }

        public a(@NonNull g93 g93Var) {
            this.a = new lz2();
            this.b = new lz2();
            this.c = new lz2();
            this.d = new lz2();
            this.e = new e(0.0f);
            this.f = new e(0.0f);
            this.g = new e(0.0f);
            this.h = new e(0.0f);
            this.i = new fp0();
            this.j = new fp0();
            this.k = new fp0();
            this.l = new fp0();
            this.a = g93Var.a;
            this.b = g93Var.b;
            this.c = g93Var.c;
            this.d = g93Var.d;
            this.e = g93Var.e;
            this.f = g93Var.f;
            this.g = g93Var.g;
            this.h = g93Var.h;
            this.i = g93Var.i;
            this.j = g93Var.j;
            this.k = g93Var.k;
            this.l = g93Var.l;
        }
    }

    public g93() {
        this.a = new lz2();
        this.b = new lz2();
        this.c = new lz2();
        this.d = new lz2();
        this.e = new e(0.0f);
        this.f = new e(0.0f);
        this.g = new e(0.0f);
        this.h = new e(0.0f);
        this.i = new fp0();
        this.j = new fp0();
        this.k = new fp0();
        this.l = new fp0();
    }
}
