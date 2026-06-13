package defpackage;

import defpackage.zc;
import ir.mservices.mybook.R;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class a10 implements Callback<tl3> {
    public final /* synthetic */ int a;
    public final /* synthetic */ w00 b;

    public a10(w00 w00Var, int i) {
        this.b = w00Var;
        this.a = i;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        if (this.b.isAdded() && !ma0.m(retrofitError.getMessage())) {
            w00 w00Var = this.b;
            int i = w00.a0;
            w00Var.h.a(retrofitError.getMessage(), this.b.h.getResources().getString(R.string.ok));
        }
    }

    @Override // retrofit.Callback
    public final void success(tl3 tl3Var, Response response) {
        tl3 tl3Var2 = tl3Var;
        if (this.b.isAdded() && !ma0.m(tl3Var2.token)) {
            this.b.a.b.o0(new s10(new zc.a(String.valueOf(this.b.H.getLatitude()), String.valueOf(this.b.H.getLongitude())), this.a, tl3Var2.token, ma0.g(this.b.H.getLatitude() + ";" + this.b.H.getLongitude() + ";" + tl3Var2.token)), new z00(this));
        }
    }
}
