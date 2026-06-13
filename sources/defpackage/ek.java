package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ek extends ListAdapter<x42, rk> {
    public final Context a;
    public final y42 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(Context context, y42 y42Var, DiffUtil.ItemCallback<x42> itemCallback) {
        super(itemCallback);
        kb.f(itemCallback, "config");
        this.a = context;
        this.b = y42Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(rk rkVar, int i) {
        kb.f(rkVar, "holder");
        x42 item = getItem(i);
        kb.e(item, "getItem(position)");
        rkVar.a(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return getItem(i).b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        return this.b.a(viewGroup, i);
    }
}
