package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.AppBarLayout;
import defpackage.z02;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ z02 a;
    public final /* synthetic */ AppBarLayout b;

    public a(AppBarLayout appBarLayout, z02 z02Var) {
        this.b = appBarLayout;
        this.a = z02Var;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList, java.util.List<com.google.android.material.appbar.AppBarLayout$f>] */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.a.q(fFloatValue);
        Drawable drawable = this.b.r;
        if (drawable instanceof z02) {
            ((z02) drawable).q(fFloatValue);
        }
        for (AppBarLayout.f fVar : this.b.p) {
            int i = this.a.z;
            fVar.onUpdate();
        }
    }
}
