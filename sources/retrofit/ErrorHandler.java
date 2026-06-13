package retrofit;

/* JADX INFO: loaded from: classes3.dex */
public interface ErrorHandler {
    public static final ErrorHandler DEFAULT = new a();

    public static class a implements ErrorHandler {
        @Override // retrofit.ErrorHandler
        public final Throwable handleError(RetrofitError retrofitError) {
            return retrofitError;
        }
    }

    Throwable handleError(RetrofitError retrofitError);
}
