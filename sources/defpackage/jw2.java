package defpackage;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.util.Consumer;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class jw2<T> implements Runnable {

    @NonNull
    public Callable<T> a;

    @NonNull
    public Consumer<T> b;

    @NonNull
    public Handler c;

    public class a implements Runnable {
        public final /* synthetic */ Consumer a;
        public final /* synthetic */ Object b;

        public a(Consumer consumer, Object obj) {
            this.a = consumer;
            this.b = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.a.accept(this.b);
        }
    }

    public jw2(@NonNull Handler handler, @NonNull Callable<T> callable, @NonNull Consumer<T> consumer) {
        this.a = callable;
        this.b = consumer;
        this.c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tCall;
        try {
            tCall = this.a.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.c.post(new a(this.b, tCall));
    }
}
