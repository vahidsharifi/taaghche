package defpackage;

import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.webengage.sdk.android.callbacks.LifeCycleCallbacks;
import com.webengage.sdk.android.i;
import defpackage.je;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.a;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.fragments.SendCommentNewFragment;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hg0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hg0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((DefaultAnalyticsCollector) this.b).releaseInternal();
                break;
            case 1:
                i.a((LifeCycleCallbacks) this.b);
                break;
            case 2:
                a aVar = ((qx) this.b).a;
                aVar.e = false;
                aVar.h(false);
                break;
            case 3:
                SendCommentNewFragment sendCommentNewFragment = (SendCommentNewFragment) this.b;
                float measuredWidth = sendCommentNewFragment.bookCoverL2.getMeasuredWidth() / sendCommentNewFragment.bookCoverL1.getMeasuredWidth();
                ha0 ha0VarP = qk2.p(sendCommentNewFragment.bookCoverL1);
                ha0 ha0VarP2 = qk2.p(sendCommentNewFragment.bookCoverL2);
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, measuredWidth, 1.0f, measuredWidth, 1, 0.5f, 1, 0.5f);
                scaleAnimation.setDuration(600L);
                TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, ((ha0VarP2.c / 2.0f) + ha0VarP2.a) - ((ha0VarP.c / 2.0f) + ha0VarP.a), 0.0f, (((ha0VarP2.d / 2.0f) + ha0VarP2.b) - ((ha0VarP.d / 2.0f) + ha0VarP.b)) - ((((int) ((qk2.e(sendCommentNewFragment.h).densityDpi / 160.0f) * 8.0f)) * measuredWidth) / 2.0f));
                translateAnimation.setDuration(600L);
                ha0 ha0VarP3 = qk2.p(sendCommentNewFragment.ratingBarL1);
                ha0 ha0VarP4 = qk2.p(sendCommentNewFragment.ratingBarL2);
                TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, ((ha0VarP4.c / 2.0f) + ha0VarP4.a) - ((ha0VarP3.c / 2.0f) + ha0VarP3.a), 0.0f, ((ha0VarP4.d / 2.0f) + ha0VarP4.b) - ((ha0VarP3.d / 2.0f) + ha0VarP3.b));
                translateAnimation2.setDuration(600L);
                translateAnimation2.setFillAfter(true);
                AnimationSet animationSet = new AnimationSet(false);
                sendCommentNewFragment.G = animationSet;
                animationSet.addAnimation(scaleAnimation);
                sendCommentNewFragment.G.addAnimation(translateAnimation);
                sendCommentNewFragment.G.setFillAfter(true);
                sendCommentNewFragment.G.setAnimationListener(new f73(sendCommentNewFragment));
                sendCommentNewFragment.bookCoverL1.startAnimation(sendCommentNewFragment.G);
                sendCommentNewFragment.ratingBarL1.startAnimation(translateAnimation2);
                break;
            default:
                je.f fVar = (je.f) this.b;
                fVar.a.t();
                if (!fVar.a.h.a.getBoolean("BOOKMARK_MESSAGE_FLAG", false)) {
                    MainActivity mainActivity = fVar.a.i;
                    mainActivity.U(null, mainActivity.getString(R.string.bookmark_hint_description), null, null);
                    z6.b(fVar.a.h.a, "BOOKMARK_MESSAGE_FLAG", true);
                }
                break;
        }
    }
}
