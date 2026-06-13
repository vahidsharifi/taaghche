package androidx.recyclerview.widget;

import android.os.AsyncTask;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import defpackage.w22;
import defpackage.x22;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ThreadUtil.BackgroundCallback<Object> {
    public final w22 a = new w22();
    public final Executor b = AsyncTask.THREAD_POOL_EXECUTOR;
    public AtomicBoolean c = new AtomicBoolean(false);
    public a d = new a();
    public final /* synthetic */ ThreadUtil.BackgroundCallback e;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            while (true) {
                x22 x22VarA = g.this.a.a();
                if (x22VarA == null) {
                    g.this.c.set(false);
                    return;
                }
                int i = x22VarA.b;
                if (i == 1) {
                    g.this.a.b(1);
                    g.this.e.refresh(x22VarA.c);
                } else if (i == 2) {
                    g.this.a.b(2);
                    g.this.a.b(3);
                    g.this.e.updateRange(x22VarA.c, x22VarA.d, x22VarA.e, x22VarA.f, x22VarA.g);
                } else if (i == 3) {
                    g.this.e.loadTile(x22VarA.c, x22VarA.d);
                } else if (i == 4) {
                    g.this.e.recycleTile((TileList.Tile) x22VarA.h);
                }
            }
        }
    }

    public g(ThreadUtil.BackgroundCallback backgroundCallback) {
        this.e = backgroundCallback;
    }

    public final void a(x22 x22Var) {
        this.a.c(x22Var);
        if (this.c.compareAndSet(false, true)) {
            this.b.execute(this.d);
        }
    }

    public final void b(x22 x22Var) {
        w22 w22Var = this.a;
        synchronized (w22Var) {
            x22Var.a = w22Var.a;
            w22Var.a = x22Var;
        }
        if (this.c.compareAndSet(false, true)) {
            this.b.execute(this.d);
        }
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
    public final void loadTile(int i, int i2) {
        a(x22.a(3, i, i2));
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
    public final void recycleTile(TileList.Tile<Object> tile) {
        a(x22.c(4, 0, tile));
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
    public final void refresh(int i) {
        b(x22.c(1, i, null));
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
    public final void updateRange(int i, int i2, int i3, int i4, int i5) {
        b(x22.b(2, i, i2, i3, i4, i5, null));
    }
}
