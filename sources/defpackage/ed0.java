package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface ed0<T> {

    public interface a<T> {
        void d(@NonNull Exception exc);

        void f(@Nullable T t);
    }

    @NonNull
    Class<T> a();

    void b();

    void c(@NonNull vk2 vk2Var, @NonNull a<? super T> aVar);

    void cancel();

    @NonNull
    gd0 e();
}
