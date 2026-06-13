package defpackage;

import retrofit.Callback;
import retrofit.RetrofitError;
import retrofit.client.Response;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b72<T> implements Callback<T> {
    public abstract void a(String str);

    public abstract void b(T t);

    public void c(fh3 fh3Var) {
    }

    @Override // retrofit.Callback
    public final void failure(RetrofitError retrofitError) {
        a(null);
    }

    @Override // retrofit.Callback
    public final void success(T t, Response response) {
        b(t);
    }
}
