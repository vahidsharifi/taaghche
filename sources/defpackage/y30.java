package defpackage;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.v30;

/* JADX INFO: loaded from: classes2.dex */
public interface y30 extends v30.a {

    public static class a implements TypeEvaluator<d> {
        public static final TypeEvaluator<d> b = new a();
        public final d a = new d();

        @Override // android.animation.TypeEvaluator
        @NonNull
        public final d evaluate(float f, @NonNull d dVar, @NonNull d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            d dVar5 = this.a;
            float fN = l80.n(dVar3.a, dVar4.a, f);
            float fN2 = l80.n(dVar3.b, dVar4.b, f);
            float fN3 = l80.n(dVar3.c, dVar4.c, f);
            dVar5.a = fN;
            dVar5.b = fN2;
            dVar5.c = fN3;
            return this.a;
        }
    }

    public static class b extends Property<y30, d> {
        public static final Property<y30, d> a = new b();

        public b() {
            super(d.class, "circularReveal");
        }

        @Override // android.util.Property
        @Nullable
        public final d get(@NonNull y30 y30Var) {
            return y30Var.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(@NonNull y30 y30Var, @Nullable d dVar) {
            y30Var.setRevealInfo(dVar);
        }
    }

    public static class c extends Property<y30, Integer> {
        public static final Property<y30, Integer> a = new c();

        public c() {
            super(Integer.class, "circularRevealScrimColor");
        }

        @Override // android.util.Property
        @NonNull
        public final Integer get(@NonNull y30 y30Var) {
            return Integer.valueOf(y30Var.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(@NonNull y30 y30Var, @NonNull Integer num) {
            y30Var.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class d {
        public float a;
        public float b;
        public float c;

        public d() {
        }

        public d(float f, float f2, float f3) {
            this.a = f;
            this.b = f2;
            this.c = f3;
        }
    }

    void a();

    void c();

    @ColorInt
    int getCircularRevealScrimColor();

    @Nullable
    d getRevealInfo();

    void setCircularRevealOverlayDrawable(@Nullable Drawable drawable);

    void setCircularRevealScrimColor(@ColorInt int i);

    void setRevealInfo(@Nullable d dVar);
}
