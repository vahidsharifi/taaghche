package defpackage;

import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h9 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Callback b;

    public /* synthetic */ h9(Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    @Override // defpackage.r80
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                this.b.failure(null);
                break;
            default:
                Callback callback = this.b;
                ox2 ox2Var = (ox2) obj;
                if (ox2Var.b != 0 && ox2Var.b()) {
                    y71 y71Var = new y71();
                    callback.success((be1) y71Var.c(y71Var.h(ox2Var.b), be1.class), null);
                } else {
                    callback.failure(null);
                }
                break;
        }
    }
}
