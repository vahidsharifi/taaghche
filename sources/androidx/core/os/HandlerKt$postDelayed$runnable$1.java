package androidx.core.os;

import defpackage.jq3;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerKt$postDelayed$runnable$1 implements Runnable {
    public final /* synthetic */ w31<jq3> $action;

    public HandlerKt$postDelayed$runnable$1(w31<jq3> w31Var) {
        this.$action = w31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$action.invoke();
    }
}
