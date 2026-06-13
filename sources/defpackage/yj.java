package defpackage;

import androidx.paging.PagingDataAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class yj<Item> extends PagingDataAdapter<Item, RecyclerView.ViewHolder> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj(DiffUtil.ItemCallback<Item> itemCallback) {
        super(itemCallback, null, null, 6, null);
        kb.f(itemCallback, "diffCallback");
    }
}
