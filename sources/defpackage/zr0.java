package defpackage;

import android.view.animation.Animation;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class zr0 implements Animation.AnimationListener {
    public final /* synthetic */ Cdo a;
    public final /* synthetic */ int b;
    public final /* synthetic */ EpubReaderActivity c;

    public zr0(EpubReaderActivity epubReaderActivity, Cdo cdo, int i) {
        this.c = epubReaderActivity;
        this.a = cdo;
        this.b = i;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        EpubReaderActivity epubReaderActivity = this.c;
        epubReaderActivity.j0(this.a, this.b, epubReaderActivity.s0);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
