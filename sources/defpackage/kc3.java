package defpackage;

import android.view.View;
import android.view.animation.TranslateAnimation;
import ir.taaghche.taaghche_epub.view.EpubReaderView;

/* JADX INFO: loaded from: classes2.dex */
public final class kc3 extends h8 {
    public float l;
    public float m;
    public float n;

    public kc3(boolean z) {
        super(z);
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0.0f;
        this.b = null;
    }

    @Override // defpackage.h8
    public final void c() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(0L);
        translateAnimation.setFillAfter(true);
        zd2.this.d.startAnimation(translateAnimation);
        zd2.this.d.getShadowView().startAnimation(translateAnimation);
        zd2.this.d.getReaderView().startAnimation(translateAnimation);
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0.0f;
    }

    public final void d(boolean z) {
        h(0.0f, zd2.this.d.getWidth() * (z ? 1 : -1), z, zd2.this.d);
    }

    public final void e(float f) {
        if (this.m != f) {
            this.m = f;
            g(zd2.this.d.getReaderView(), f);
        }
    }

    public final void f(float f) {
        if (this.n != f) {
            this.n = f;
            g(zd2.this.d.getShadowView(), f);
        }
    }

    public final void g(View view, float f) {
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f, 0.0f, 0.0f);
        translateAnimation.setDuration(0L);
        translateAnimation.setFillAfter(true);
        view.startAnimation(translateAnimation);
    }

    public final void h(float f, float f2, boolean z, EpubReaderView epubReaderView) {
        float fAbs = Math.abs(f);
        float f3 = this.c;
        if (fAbs < f3) {
            if (!z) {
                f3 = -f3;
            }
            e(f3);
        }
        f(0.0f);
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, 0.0f, 0.0f);
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration((int) ((Math.abs(f - f2) * 200) / epubReaderView.getWidth()));
        translateAnimation.setAnimationListener(new ic3(this));
        epubReaderView.startAnimation(translateAnimation);
    }
}
