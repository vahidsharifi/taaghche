package androidx.work;

import defpackage.fp1;
import defpackage.jq3;
import defpackage.xt1;
import defpackage.y31;

/* JADX INFO: loaded from: classes.dex */
public final class ListenableFutureKt$await$2$2 extends fp1 implements y31<Throwable, jq3> {
    public final /* synthetic */ xt1<R> $this_await;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenableFutureKt$await$2$2(xt1<R> xt1Var) {
        super(1);
        this.$this_await = xt1Var;
    }

    @Override // defpackage.y31
    public /* bridge */ /* synthetic */ jq3 invoke(Throwable th) {
        invoke2(th);
        return jq3.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        this.$this_await.cancel(false);
    }
}
