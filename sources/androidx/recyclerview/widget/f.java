package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.ThreadUtil;
import androidx.recyclerview.widget.TileList;
import defpackage.w22;
import defpackage.x22;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ThreadUtil.MainThreadCallback<Object> {
    public final w22 a = new w22();
    public final Handler b = new Handler(Looper.getMainLooper());
    public a c = new a();
    public final /* synthetic */ ThreadUtil.MainThreadCallback d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            x22 x22VarA = f.this.a.a();
            while (x22VarA != null) {
                int i = x22VarA.b;
                if (i == 1) {
                    f.this.d.updateItemCount(x22VarA.c, x22VarA.d);
                } else if (i == 2) {
                    f.this.d.addTile(x22VarA.c, (TileList.Tile) x22VarA.h);
                } else if (i == 3) {
                    f.this.d.removeTile(x22VarA.c, x22VarA.d);
                }
                x22VarA = f.this.a.a();
            }
        }
    }

    public f(ThreadUtil.MainThreadCallback mainThreadCallback) {
        this.d = mainThreadCallback;
    }

    public final void a(x22 x22Var) {
        this.a.c(x22Var);
        this.b.post(this.c);
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
    public final void addTile(int i, TileList.Tile<Object> tile) {
        a(x22.c(2, i, tile));
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
    public final void removeTile(int i, int i2) {
        a(x22.a(3, i, i2));
    }

    @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
    public final void updateItemCount(int i, int i2) {
        a(x22.a(1, i, i2));
    }
}
