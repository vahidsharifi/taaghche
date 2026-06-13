package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public interface cu0 extends Closeable {
    @Nullable
    fg2 L(mo3 mo3Var, vt0 vt0Var);

    boolean M(mo3 mo3Var);

    void O(mo3 mo3Var, long j);

    void P(Iterable<fg2> iterable);

    int j();

    void k(Iterable<fg2> iterable);

    Iterable<fg2> l(mo3 mo3Var);

    Iterable<mo3> t();

    long u(mo3 mo3Var);
}
