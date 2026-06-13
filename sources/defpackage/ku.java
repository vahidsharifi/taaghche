package defpackage;

import java.util.concurrent.Executor;
import retrofit.Callback;
import retrofit.ErrorHandler;
import retrofit.RestAdapter;
import retrofit.RetrofitError;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ku<T> implements Runnable {
    public final Callback<T> a;
    public final Executor b;
    public final ErrorHandler c;

    public class a implements Runnable {
        public final /* synthetic */ tx2 a;

        public a(tx2 tx2Var) {
            this.a = tx2Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Callback<T> callback = ku.this.a;
            tx2 tx2Var = this.a;
            callback.success((T) tx2Var.b, tx2Var.a);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ RetrofitError a;

        public b(RetrofitError retrofitError) {
            this.a = retrofitError;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ku.this.a.failure(this.a);
        }
    }

    public ku(Callback<T> callback, Executor executor, ErrorHandler errorHandler) {
        this.a = callback;
        this.b = executor;
        this.c = errorHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            RestAdapter.b.C0178b c0178b = (RestAdapter.b.C0178b) this;
            this.b.execute(new a((tx2) RestAdapter.b.this.a(c0178b.d, c0178b.e, c0178b.f)));
        } catch (RetrofitError e) {
            e = e;
            Throwable thHandleError = this.c.handleError(e);
            if (thHandleError != e) {
                e = RetrofitError.unexpectedError(e.getUrl(), thHandleError);
            }
            this.b.execute(new b(e));
        }
    }
}
