package defpackage;

import defpackage.qb0;
import ir.mservices.mybook.R;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class rb0 implements Callback<ob0> {
    public final /* synthetic */ String a;
    public final /* synthetic */ qb0.b b;

    public rb0(qb0.b bVar, String str) {
        this.b = bVar;
        this.a = str;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        qb0 qb0Var = qb0.this;
        qb0.B2(qb0Var, qb0Var.getActivity().getResources().getString(R.string.server_error));
        qb0.this.i.buttonWithLoading.a();
    }

    @Override // retrofit.Callback
    public final void success(ob0 ob0Var, Response response) {
        qb0.C2(qb0.this, ob0Var.getShelfId(), this.a);
        qb0.this.i.buttonWithLoading.a();
    }
}
