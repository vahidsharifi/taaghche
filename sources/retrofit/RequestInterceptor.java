package retrofit;

/* JADX INFO: loaded from: classes3.dex */
public interface RequestInterceptor {
    public static final RequestInterceptor NONE = new a();

    public interface RequestFacade {
        void addEncodedPathParam(String str, String str2);

        void addEncodedQueryParam(String str, String str2);

        void addHeader(String str, String str2);

        void addPathParam(String str, String str2);

        void addQueryParam(String str, String str2);
    }

    public static class a implements RequestInterceptor {
        @Override // retrofit.RequestInterceptor
        public final void intercept(RequestFacade requestFacade) {
        }
    }

    void intercept(RequestFacade requestFacade);
}
