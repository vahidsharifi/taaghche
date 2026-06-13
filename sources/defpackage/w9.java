package defpackage;

import android.content.Context;
import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final class w9 extends q51<ql3> {
    public final /* synthetic */ Callback k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w9(rx2 rx2Var, Context context, Callback callback) {
        super(rx2Var, context, false);
        this.k = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.q51, defpackage.lb2
    public final void b(Object obj) {
        ox2 ox2Var = (ox2) obj;
        super.b(ox2Var);
        if (this.b) {
            this.k.success((ql3) ox2Var.b, null);
        }
    }

    @Override // defpackage.q51
    /* JADX INFO: renamed from: c */
    public final void b(ox2<ql3> ox2Var) {
        super.b(ox2Var);
        if (this.b) {
            this.k.success(ox2Var.b, null);
        }
    }

    @Override // defpackage.q51, defpackage.lb2
    public final void onError(Throwable th) {
        super.onError(th);
        Callback callback = this.k;
        if (callback != null) {
            callback.failure(null);
        }
    }
}
