package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class wi extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public abstract int b(RecyclerView recyclerView);

    public abstract int c(Context context);

    public abstract RecyclerView.Adapter<RecyclerView.ViewHolder> d(int i);

    public abstract int e(Context context);

    public abstract int f();

    public abstract int g(Context context);

    public abstract View.OnClickListener h(Context context);

    public boolean i() {
        return false;
    }

    public void j() {
    }

    public void k(int i) {
    }

    public abstract void l(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter);

    public abstract void m(int i, View view);

    public abstract void n(int i, int i2);

    public abstract void o(RecyclerView.Adapter adapter);

    public abstract View p();

    public abstract void q(RecyclerView recyclerView);
}
