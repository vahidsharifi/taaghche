package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import defpackage.y30;

/* JADX INFO: loaded from: classes2.dex */
public class p30 extends MaterialCardView implements y30 {

    @NonNull
    public final v30 i;

    public p30(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = new v30(this);
    }

    @Override // defpackage.y30
    public final void a() {
        this.i.a();
    }

    @Override // defpackage.y30
    public final void c() {
        this.i.b();
    }

    @Override // v30.a
    public final void d(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        v30 v30Var = this.i;
        if (v30Var != null) {
            v30Var.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // v30.a
    public final boolean e() {
        return super.isOpaque();
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.i.g;
    }

    @Override // defpackage.y30
    public int getCircularRevealScrimColor() {
        return this.i.d();
    }

    @Override // defpackage.y30
    @Nullable
    public y30.d getRevealInfo() {
        return this.i.f();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        v30 v30Var = this.i;
        return v30Var != null ? v30Var.g() : super.isOpaque();
    }

    @Override // defpackage.y30
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.i.h(drawable);
    }

    @Override // defpackage.y30
    public void setCircularRevealScrimColor(@ColorInt int i) {
        this.i.i(i);
    }

    @Override // defpackage.y30
    public void setRevealInfo(@Nullable y30.d dVar) {
        this.i.j(dVar);
    }
}
