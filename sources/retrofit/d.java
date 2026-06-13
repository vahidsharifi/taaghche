package retrofit;

import java.util.concurrent.Executor;
import rx.Observable;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public final Executor a;
    public final ErrorHandler b;
    public final RequestInterceptor c;

    public class a implements Observable.OnSubscribe<Object> {
    }

    public interface b {
    }

    public d(Executor executor, ErrorHandler errorHandler, RequestInterceptor requestInterceptor) {
        this.a = executor;
        this.b = errorHandler;
        this.c = requestInterceptor;
    }

    public final Observable a(b bVar) {
        return Observable.create(new a());
    }
}
