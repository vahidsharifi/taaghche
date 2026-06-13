package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class ya implements Runnable {
    public final /* synthetic */ AppCompatDelegateImpl a;

    public class a extends ViewPropertyAnimatorListenerAdapter {
        public a() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationEnd(View view) {
            ya.this.a.m.setAlpha(1.0f);
            ya.this.a.p.setListener(null);
            ya.this.a.p = null;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationStart(View view) {
            ya.this.a.m.setVisibility(0);
        }
    }

    public ya(AppCompatDelegateImpl appCompatDelegateImpl) {
        this.a = appCompatDelegateImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        AppCompatDelegateImpl appCompatDelegateImpl = this.a;
        appCompatDelegateImpl.n.showAtLocation(appCompatDelegateImpl.m, 55, 0, 0);
        this.a.i();
        AppCompatDelegateImpl appCompatDelegateImpl2 = this.a;
        if (!(appCompatDelegateImpl2.r && (viewGroup = appCompatDelegateImpl2.s) != null && ViewCompat.isLaidOut(viewGroup))) {
            this.a.m.setAlpha(1.0f);
            this.a.m.setVisibility(0);
        } else {
            this.a.m.setAlpha(0.0f);
            AppCompatDelegateImpl appCompatDelegateImpl3 = this.a;
            appCompatDelegateImpl3.p = ViewCompat.animate(appCompatDelegateImpl3.m).alpha(1.0f);
            this.a.p.setListener(new a());
        }
    }
}
