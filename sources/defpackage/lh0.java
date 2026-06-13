package defpackage;

import android.os.AsyncTask;
import defpackage.cf1;
import defpackage.mh0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class lh0 implements cf1, mh0.a {
    public final Set<mh0> a = new HashSet();
    public final boolean b = true;

    public class a implements Runnable {
        public final /* synthetic */ p83 a;
        public final /* synthetic */ RejectedExecutionException b;

        public a(p83 p83Var, RejectedExecutionException rejectedExecutionException) {
            this.a = p83Var;
            this.b = rejectedExecutionException;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b(this.b);
        }
    }

    public class b implements o83 {
    }

    @Override // defpackage.cf1
    public final o83 B(String str, String str2, Map<String, String> map, cf1.a aVar, p83 p83Var) {
        try {
            new mh0(str, str2, map, aVar, p83Var, this, this.b).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        } catch (RejectedExecutionException e) {
            n81.a(new a(p83Var, e));
        }
        return new b();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashSet, java.util.Set<mh0>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.HashSet, java.util.Set<mh0>] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashSet, java.util.Set<mh0>] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.HashSet, java.util.Set<mh0>] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.a.size() > 0) {
            this.a.size();
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((mh0) it.next()).cancel(true);
            }
            this.a.clear();
        }
    }

    @Override // defpackage.cf1
    public final void i() {
    }
}
