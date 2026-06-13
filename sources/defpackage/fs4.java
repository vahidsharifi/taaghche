package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class fs4<TResult> {
    public final Object a = new Object();
    public Queue<tr4<TResult>> b;
    public boolean c;

    public final void a(@NonNull tr4<TResult> tr4Var) {
        synchronized (this.a) {
            if (this.b == null) {
                this.b = new ArrayDeque();
            }
            this.b.add(tr4Var);
        }
    }

    public final void b(@NonNull Task<TResult> task) {
        tr4 tr4Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        tr4Var = (tr4) this.b.poll();
                        if (tr4Var == null) {
                            this.c = false;
                            return;
                        }
                    }
                    tr4Var.a(task);
                }
            }
        }
    }
}
