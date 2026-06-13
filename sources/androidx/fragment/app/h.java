package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {
    public final /* synthetic */ FragmentTransitionImpl a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Rect c;

    public h(FragmentTransitionImpl fragmentTransitionImpl, View view, Rect rect) {
        this.a = fragmentTransitionImpl;
        this.b = view;
        this.c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getBoundsOnScreen(this.b, this.c);
    }
}
