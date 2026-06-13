package defpackage;

import android.view.animation.Animation;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class bs0 implements Animation.AnimationListener {
    public final /* synthetic */ Cdo a;
    public final /* synthetic */ EpubReaderActivity b;

    public bs0(EpubReaderActivity epubReaderActivity, Cdo cdo) {
        this.b = epubReaderActivity;
        this.a = cdo;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        EpubReaderActivity epubReaderActivity = this.b;
        epubReaderActivity.j0(this.a, epubReaderActivity.r0, epubReaderActivity.s0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
