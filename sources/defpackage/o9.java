package defpackage;

import retrofit.Callback;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o9 implements r80 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Callback b;

    public /* synthetic */ o9(Callback callback, int i) {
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
                this.b.failure(null);
                break;
        }
    }
}
