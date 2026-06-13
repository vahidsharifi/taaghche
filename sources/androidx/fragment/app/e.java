package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.b;
import androidx.fragment.app.p;
import defpackage.l2;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Animation.AnimationListener {
    public final /* synthetic */ p.d a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ View c;
    public final /* synthetic */ b.C0023b d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e eVar = e.this;
            eVar.b.endViewTransition(eVar.c);
            e.this.d.a();
        }
    }

    public e(p.d dVar, ViewGroup viewGroup, View view, b.C0023b c0023b) {
        this.a = dVar;
        this.b = viewGroup;
        this.c = view;
        this.d = c0023b;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.b.post(new a());
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.a);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.a);
        }
    }
}
