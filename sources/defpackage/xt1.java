package defpackage;

import com.google.errorprone.annotations.DoNotMock;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
@DoNotMock("Use the methods in Futures (like immediateFuture) or SettableFuture")
public interface xt1<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
