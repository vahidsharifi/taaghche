package ir.mservices.mybook.reader.epub.ui;

import android.view.animation.Animation;
import defpackage.my1;
import ir.mservices.mybook.core.MyBookApplication;
import ir.mservices.mybook.reader.epub.EpubReaderActivity;
import ir.mservices.mybook.reader.epub.ui.EpubContentDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Animation.AnimationListener {
    public final /* synthetic */ EpubContentDialogFragment a;

    public a(EpubContentDialogFragment epubContentDialogFragment) {
        this.a = epubContentDialogFragment;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        EpubContentDialogFragment.f fVar = this.a.s;
        if (fVar != null) {
            EpubReaderActivity epubReaderActivity = (EpubReaderActivity) fVar;
            if (epubReaderActivity.L) {
                MyBookApplication.k(new my1(epubReaderActivity, 2));
            }
        }
        this.a.dismiss();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
