package defpackage;

import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import ir.taaghche.taaghche_epub.view.EpubReaderView;

/* JADX INFO: loaded from: classes3.dex */
public final class ns0 implements Animation.AnimationListener {
    public final /* synthetic */ String a;
    public final /* synthetic */ EpubReaderView b;

    public ns0(EpubReaderView epubReaderView, String str) {
        this.b = epubReaderView;
        this.a = str;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.b.m.setText(this.a);
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, this.b.m.getWidth() / 2, this.b.m.getHeight() / 2);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(100L);
        this.b.m.startAnimation(scaleAnimation);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
