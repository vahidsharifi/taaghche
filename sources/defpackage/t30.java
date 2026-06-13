package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.y30;

/* JADX INFO: loaded from: classes2.dex */
public class t30 extends FrameLayout implements y30 {

    @NonNull
    public final v30 a;

    public t30(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new v30(this);
    }

    @Override // defpackage.y30
    public final void a() {
        this.a.a();
    }

    @Override // defpackage.y30
    public final void c() {
        this.a.b();
    }

    @Override // v30.a
    public final void d(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        v30 v30Var = this.a;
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
        return this.a.g;
    }

    @Override // defpackage.y30
    public int getCircularRevealScrimColor() {
        return this.a.d();
    }

    @Override // defpackage.y30
    @Nullable
    public y30.d getRevealInfo() {
        return this.a.f();
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        v30 v30Var = this.a;
        return v30Var != null ? v30Var.g() : super.isOpaque();
    }

    @Override // defpackage.y30
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        this.a.h(drawable);
    }

    @Override // defpackage.y30
    public void setCircularRevealScrimColor(@ColorInt int i) {
        this.a.i(i);
    }

    @Override // defpackage.y30
    public void setRevealInfo(@Nullable y30.d dVar) {
        this.a.j(dVar);
    }
}
