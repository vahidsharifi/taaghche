package defpackage;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import carbon.widget.AutoCompleteEditText;
import carbon.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class qt1<VH extends RecyclerView.ViewHolder, I> extends t2<VH, I> implements AutoCompleteEditText.a<I> {
    public RecyclerView.b<I> a;
    public zk0<I> d;
    public Map<Class<? extends I>, RecyclerView.b<? extends I>> b = new HashMap();
    public boolean c = true;
    public List<I> e = new ArrayList();

    @Override // carbon.widget.AutoCompleteEditText.a
    public final String[] a(int i) {
        return new String[]{getItem(i).toString()};
    }

    public final void b(View view, int i) {
        I i2 = this.e.get(i);
        RecyclerView.b bVar = (RecyclerView.b) this.b.get(i2.getClass());
        if (bVar != null) {
            bVar.a(i2, i);
        }
        RecyclerView.b<I> bVar2 = this.a;
        if (bVar2 != null) {
            bVar2.a(i2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(@NonNull List<I> list) {
        if (!this.c) {
            this.e = list;
            return;
        }
        if (this.d == null) {
            this.d = new zk0<>();
        }
        zk0<I> zk0Var = this.d;
        zk0Var.a = this.e;
        zk0Var.b = list;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(zk0Var);
        this.e = list;
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // carbon.widget.AutoCompleteEditText.a
    public final I getItem(int i) {
        return this.e.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }
}
