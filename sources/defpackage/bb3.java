package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.databinding.ItemShortcutTagBinding;
import ir.mservices.mybook.databinding.ItemShortcutTagFooterBinding;
import ir.mservices.mybook.databinding.ItemShortcutTagHeaderBinding;
import ir.mservices.mybook.databinding.ItemShortcutTagShimmerBinding;
import ir.mservices.mybook.databinding.ItemShortcutTagShimmerFooterBinding;
import ir.mservices.mybook.databinding.ItemShortcutTagShimmerHeaderBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class bb3 extends dk<ab3> {
    public boolean c;

    public bb3(dk.a aVar) {
        super(aVar);
    }

    @Override // defpackage.dk
    public final void d(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.c) {
            kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.ShortcutShimmerViewHolder");
            Object obj = this.b.get(i);
            kb.e(obj, "itemsList[position]");
            ((cb3) viewHolder).a((ab3) obj);
            return;
        }
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.ShortcutViewHolder");
        Object obj2 = this.b.get(i);
        kb.e(obj2, "itemsList[position]");
        ((eb3) viewHolder).a((ab3) obj2);
    }

    @Override // defpackage.dk
    public final void e(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.c) {
            kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.ShortcutShimmerViewHolder");
            Object obj = this.b.get(i);
            kb.e(obj, "itemsList[position]");
            ((cb3) viewHolder).a((ab3) obj);
            return;
        }
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.ShortcutViewHolder");
        Object obj2 = this.b.get(i);
        kb.e(obj2, "itemsList[position]");
        ((eb3) viewHolder).a((ab3) obj2);
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        if (this.c) {
            kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.ShortcutShimmerViewHolder");
            Object obj = this.b.get(i);
            kb.e(obj, "itemsList[position]");
            ((cb3) viewHolder).a((ab3) obj);
            return;
        }
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.readingtime.ui.viewholder.ShortcutViewHolder");
        Object obj2 = this.b.get(i);
        kb.e(obj2, "itemsList[position]");
        ((eb3) viewHolder).a((ab3) obj2);
    }

    @Override // defpackage.dk, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        return i == this.b.size() - 1 ? 2 : 1;
    }

    @Override // defpackage.dk
    public final qk k(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        if (this.c) {
            ItemShortcutTagShimmerFooterBinding itemShortcutTagShimmerFooterBindingInflate = ItemShortcutTagShimmerFooterBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
            kb.e(itemShortcutTagShimmerFooterBindingInflate, "inflate(\n               …      )\n                )");
            return new cb3(itemShortcutTagShimmerFooterBindingInflate);
        }
        ItemShortcutTagFooterBinding itemShortcutTagFooterBindingInflate = ItemShortcutTagFooterBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemShortcutTagFooterBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new eb3(itemShortcutTagFooterBindingInflate, this.a);
    }

    @Override // defpackage.dk
    public final qk l(ViewGroup viewGroup) {
        kb.f(viewGroup, "parent");
        if (this.c) {
            ItemShortcutTagShimmerHeaderBinding itemShortcutTagShimmerHeaderBindingInflate = ItemShortcutTagShimmerHeaderBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
            kb.e(itemShortcutTagShimmerHeaderBindingInflate, "inflate(\n               …      )\n                )");
            return new cb3(itemShortcutTagShimmerHeaderBindingInflate);
        }
        ItemShortcutTagHeaderBinding itemShortcutTagHeaderBindingInflate = ItemShortcutTagHeaderBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemShortcutTagHeaderBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new eb3(itemShortcutTagHeaderBindingInflate, this.a);
    }

    @Override // defpackage.dk
    public final qk<ab3> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        if (this.c) {
            ItemShortcutTagShimmerBinding itemShortcutTagShimmerBindingInflate = ItemShortcutTagShimmerBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
            kb.e(itemShortcutTagShimmerBindingInflate, "inflate(\n               …      )\n                )");
            return new cb3(itemShortcutTagShimmerBindingInflate);
        }
        ItemShortcutTagBinding itemShortcutTagBindingInflate = ItemShortcutTagBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemShortcutTagBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new eb3(itemShortcutTagBindingInflate, this.a);
    }
}
