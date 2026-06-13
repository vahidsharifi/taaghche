package defpackage;

import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x8 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x8(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((Callback) this.b).failure(null);
                break;
            case 1:
                Callback callback = (Callback) this.b;
                ox2 ox2Var = (ox2) obj;
                if (ox2Var.b != 0 && ox2Var.b()) {
                    callback.success((yj1) ox2Var.b, null);
                } else {
                    callback.failure(null);
                }
                break;
            default:
                y31 y31Var = (y31) this.b;
                kb.f(y31Var, "$tmp0");
                y31Var.invoke((Throwable) obj);
                break;
        }
    }
}
