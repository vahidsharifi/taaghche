package defpackage;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public interface ei3 {

    public interface a<T> {
        T execute();
    }

    <T> T a(a<T> aVar);
}
