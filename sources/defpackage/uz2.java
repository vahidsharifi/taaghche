package defpackage;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class uz2<Type extends Serializable> extends qt1<xz2<Type>, Type> {
    public SparseArray<rz2<? extends Type, ? extends Type>> f = new SparseArray<>();
    public Map<Class<? extends Type>, Integer> g = new HashMap();

    public <ItemType extends Type> uz2(Class<ItemType> cls, sz2<ItemType> sz2Var) {
        d(cls, sz2Var);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <ItemType extends Type> void d(Class<ItemType> cls, sz2<ItemType> sz2Var) {
        c7 c7Var = dm1.v;
        int size = this.g.size();
        this.f.put(size, new rz2<>(c7Var, sz2Var));
        this.g.put((Class<? extends Type>) cls, Integer.valueOf(size));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return ((Integer) this.g.get(getItem(i).getClass())).intValue();
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final xz2 xz2Var = (xz2) viewHolder;
        Type item = getItem(i);
        final a70<Type> a70Var = xz2Var.a;
        ((c7) this.f.get(getItemViewType(i)).a).getClass();
        int i2 = cm1.a;
        a70Var.a(item);
        a70Var.getView().setOnClickListener(new View.OnClickListener() { // from class: tz2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                uz2 uz2Var = this.a;
                a70 a70Var2 = a70Var;
                xz2 xz2Var2 = xz2Var;
                uz2Var.getClass();
                uz2Var.b(a70Var2.getView(), xz2Var2.getAdapterPosition());
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new xz2(this.f.get(i).b.d(viewGroup));
    }
}
