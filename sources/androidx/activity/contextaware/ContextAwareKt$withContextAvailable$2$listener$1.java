package androidx.activity.contextaware;

import android.content.Context;
import defpackage.jk2;
import defpackage.kb;
import defpackage.tu;
import defpackage.x90;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ContextAwareKt$withContextAvailable$2$listener$1 implements OnContextAvailableListener {
    public final /* synthetic */ tu<R> $co;
    public final /* synthetic */ y31<Context, R> $onContextAvailable;

    /* JADX WARN: Multi-variable type inference failed */
    public ContextAwareKt$withContextAvailable$2$listener$1(tu<? super R> tuVar, y31<? super Context, ? extends R> y31Var) {
        this.$co = tuVar;
        this.$onContextAvailable = y31Var;
    }

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public void onContextAvailable(Context context) {
        Object objK;
        kb.f(context, "context");
        x90 x90Var = this.$co;
        try {
            objK = this.$onContextAvailable.invoke(context);
        } catch (Throwable th) {
            objK = jk2.k(th);
        }
        x90Var.resumeWith(objK);
    }
}
