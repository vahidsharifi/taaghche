package defpackage;

import androidx.lifecycle.MutableLiveData;
import defpackage.zx2;
import ir.mservices.mybook.selectgenre.SelectGenreViewModel;
import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes2.dex */
public final class r63 implements Callback<y51> {
    public final /* synthetic */ SelectGenreViewModel a;

    public r63(SelectGenreViewModel selectGenreViewModel) {
        this.a = selectGenreViewModel;
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        if (retrofitError != null) {
            MutableLiveData<ht0<zx2<y51>>> mutableLiveData = this.a.b;
            String message = retrofitError.getMessage();
            mutableLiveData.setValue(message != null ? new ht0<>(new zx2.b(message)) : null);
        }
    }

    @Override // retrofit.Callback
    public final void success(y51 y51Var, Response response) {
        y51 y51Var2 = y51Var;
        this.a.b.setValue(new ht0<>(new zx2.a(false)));
        if (y51Var2 != null) {
            this.a.b.setValue(new ht0<>(new zx2.c(y51Var2)));
        }
    }
}
