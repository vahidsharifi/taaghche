package androidx.fragment.app;

import android.animation.Animator;
import androidx.core.os.CancellationSignal;
import androidx.fragment.app.p;
import defpackage.l2;

/* JADX INFO: loaded from: classes.dex */
public final class d implements CancellationSignal.OnCancelListener {
    public final /* synthetic */ Animator a;
    public final /* synthetic */ p.d b;

    public d(Animator animator, p.d dVar) {
        this.a = animator;
        this.b = dVar;
    }

    @Override // androidx.core.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        this.a.end();
        if (FragmentManager.isLoggingEnabled(2)) {
            l2.c(this.b);
        }
    }
}
