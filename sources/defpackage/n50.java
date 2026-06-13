package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.databinding.ItemAdapterColorBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class n50 extends ListAdapter<p50, a> {
    public static final DiffUtil.ItemCallback<p50> b = new b();
    public final y31<p50, jq3> a;

    public static final class a extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int c = 0;
        public final ItemAdapterColorBinding a;
        public final y31<Integer, jq3> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ItemAdapterColorBinding itemAdapterColorBinding, y31<? super Integer, jq3> y31Var) {
            super(itemAdapterColorBinding.getRoot());
            this.a = itemAdapterColorBinding;
            this.b = y31Var;
            itemAdapterColorBinding.clRoot.setOnClickListener(new br1(this, 3));
        }
    }

    public static final class b extends DiffUtil.ItemCallback<p50> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areContentsTheSame(p50 p50Var, p50 p50Var2) {
            p50 p50Var3 = p50Var;
            p50 p50Var4 = p50Var2;
            kb.f(p50Var3, "oldItem");
            kb.f(p50Var4, "newItem");
            return kb.a(p50Var3, p50Var4);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean areItemsTheSame(p50 p50Var, p50 p50Var2) {
            p50 p50Var3 = p50Var;
            p50 p50Var4 = p50Var2;
            kb.f(p50Var3, "oldItem");
            kb.f(p50Var4, "newItem");
            return p50Var3.a == p50Var4.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n50(y31<? super p50, jq3> y31Var) {
        super(b);
        this.a = y31Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        kb.f(aVar, "holder");
        p50 p50Var = getCurrentList().get(i);
        kb.e(p50Var, "currentList[position]");
        p50 p50Var2 = p50Var;
        ImageView imageView = aVar.a.ivBack;
        kb.e(imageView, "item.ivBack");
        imageView.getBackground().setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(ContextCompat.getColor(imageView.getContext(), p50Var2.b), BlendModeCompat.SRC_ATOP));
        ImageView imageView2 = aVar.a.ivCheck;
        kb.e(imageView2, "item.ivCheck");
        je0.h(imageView2, p50Var2.c);
        if (p50Var2.d) {
            aVar.a.ivCheck.setVisibility(0);
        } else {
            aVar.a.ivCheck.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        ItemAdapterColorBinding itemAdapterColorBindingInflate = ItemAdapterColorBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        kb.e(itemAdapterColorBindingInflate, "inflate(LayoutInflater.f….context), parent, false)");
        return new a(itemAdapterColorBindingInflate, new o50(this));
    }
}
