package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.b;
import androidx.fragment.app.p;
import defpackage.l2;

/* JADX INFO: loaded from: classes.dex */
public final class f implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ b.C0023b c;
    public final /* synthetic */ p.d d;

    public f(View view, ViewGroup viewGroup, b.C0023b c0023b, p.d dVar) {
        this.a = view;
        this.b = viewGroup;
        this.c = c0023b;
        this.d = dVar;
    }

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.a.clearAnimation();
        this.b.endViewTransition(this.a);
        this.c.a();
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.d);
        }
    }
}
