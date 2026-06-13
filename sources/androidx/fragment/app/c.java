package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b;
import androidx.fragment.app.p;
import defpackage.l2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ p.d d;
    public final /* synthetic */ b.C0023b e;

    public c(ViewGroup viewGroup, View view, boolean z, p.d dVar, b.C0023b c0023b) {
        this.a = viewGroup;
        this.b = view;
        this.c = z;
        this.d = dVar;
        this.e = c0023b;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.endViewTransition(this.b);
        if (this.c) {
            this.d.a.a(this.b);
        }
        this.e.a();
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.d);
        }
    }
}
