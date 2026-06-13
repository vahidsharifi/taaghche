package defpackage;

import android.app.PendingIntent;
import android.view.animation.TranslateAnimation;
import com.google.android.gms.common.GoogleApiAvailability;
import ir.mservices.mybook.reader.epub.ui.EpubNoteDialogFragment;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import ir.taaghche.generics.base.BaseActivity;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lr0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lr0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                EpubNoteDialogFragment epubNoteDialogFragment = (EpubNoteDialogFragment) this.b;
                int i = EpubNoteDialogFragment.y;
                epubNoteDialogFragment.getClass();
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -epubNoteDialogFragment.noteBar.getHeight(), 0.0f);
                translateAnimation.setDuration(200L);
                translateAnimation.setFillAfter(true);
                epubNoteDialogFragment.noteScroll.startAnimation(translateAnimation);
                translateAnimation.setAnimationListener(new mr0(epubNoteDialogFragment));
                TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, -epubNoteDialogFragment.noteBar.getHeight(), 0.0f);
                translateAnimation2.setDuration(200L);
                translateAnimation2.setFillAfter(true);
                epubNoteDialogFragment.noteBar.startAnimation(translateAnimation2);
                return;
            case 1:
                IntroSliderActivity introSliderActivity = (IntroSliderActivity) this.b;
                int i2 = IntroSliderActivity.l;
                kb.f(introSliderActivity, "this$0");
                m92 m92Var = introSliderActivity.f;
                if (m92Var == null) {
                    kb.m("noConnectionView");
                    throw null;
                }
                NoConnectionLayoutBinding noConnectionLayoutBinding = m92Var.a;
                if (noConnectionLayoutBinding != null) {
                    noConnectionLayoutBinding.retry.a();
                    return;
                } else {
                    kb.m("binding");
                    throw null;
                }
            case 2:
                tj3 tj3Var = (tj3) this.b;
                tj3Var.R2(tj3Var.E);
                tj3Var.E = null;
                return;
            default:
                BaseActivity baseActivity = (BaseActivity) this.b;
                int i3 = BaseActivity.i;
                kb.f(baseActivity, "this$0");
                try {
                    GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
                    kb.e(googleApiAvailability, "getInstance()");
                    if (googleApiAvailability.isUserResolvableError(baseActivity.g)) {
                        PendingIntent errorResolutionPendingIntent = googleApiAvailability.getErrorResolutionPendingIntent(baseActivity, baseActivity.g, 0);
                        kb.c(errorResolutionPendingIntent);
                        errorResolutionPendingIntent.send();
                        return;
                    }
                    return;
                } catch (PendingIntent.CanceledException e) {
                    pa.d(e);
                    pa.i(e);
                    return;
                } catch (NullPointerException e2) {
                    pa.d(e2);
                    pa.i(e2);
                    return;
                }
        }
    }
}
