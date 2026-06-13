package defpackage;

import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y8 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Callback b;

    public /* synthetic */ y8(Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Callback callback = this.b;
                ox2 ox2Var = (ox2) obj;
                if (ox2Var.b != 0 && ox2Var.b()) {
                    callback.success((e60) ox2Var.b, null);
                } else {
                    callback.failure(null);
                }
                break;
            default:
                this.b.failure(null);
                break;
        }
    }
}
