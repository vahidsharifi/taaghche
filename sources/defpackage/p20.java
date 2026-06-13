package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.databinding.ItemProfileAvatarBinding;
import ir.mservices.mybook.databinding.ItemProfileAvatarSelectedBinding;
import ir.mservices.mybook.databinding.ItemProfileAvatarShimmerBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class p20 extends dk<gh> {
    public int c;

    public p20(dk.a aVar) {
        super(aVar);
        this.c = -1;
    }

    @Override // defpackage.dk
    public final void c(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.viewholder.profileavatar.ChooseProfileAvatarShimmerRecyclerViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        kb.e(qk3.b(), "getCurrentTheme()");
    }

    @Override // defpackage.dk
    public final void f(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.viewholder.profileavatar.ChooseProfileAvatarRecyclerViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((q20) viewHolder).a((gh) obj);
    }

    @Override // defpackage.dk
    public final void g(RecyclerView.ViewHolder viewHolder, int i) {
        kb.d(viewHolder, "null cannot be cast to non-null type ir.mservices.mybook.viewholder.profileavatar.ChooseProfileAvatarRecyclerViewHolder");
        Object obj = this.b.get(i);
        kb.e(obj, "itemsList[position]");
        ((q20) viewHolder).a((gh) obj);
    }

    @Override // defpackage.dk
    public final qk<gh> j(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        ItemProfileAvatarShimmerBinding itemProfileAvatarShimmerBindingInflate = ItemProfileAvatarShimmerBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemProfileAvatarShimmerBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new r20(itemProfileAvatarShimmerBindingInflate, aVar);
    }

    @Override // defpackage.dk
    public final qk<gh> m(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        ItemProfileAvatarBinding itemProfileAvatarBindingInflate = ItemProfileAvatarBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemProfileAvatarBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new q20(itemProfileAvatarBindingInflate, aVar);
    }

    @Override // defpackage.dk
    public final int n(int i) {
        if (kb.a(((gh) this.b.get(i)).getName(), "ShimmerName")) {
            return 4;
        }
        return i == this.c ? 3 : 1;
    }

    @Override // defpackage.dk
    public final qk<gh> o(ViewGroup viewGroup, dk.a aVar) {
        kb.f(viewGroup, "parent");
        ItemProfileAvatarSelectedBinding itemProfileAvatarSelectedBindingInflate = ItemProfileAvatarSelectedBinding.inflate(LayoutInflater.from(viewGroup.getContext()));
        kb.e(itemProfileAvatarSelectedBindingInflate, "inflate(LayoutInflater.from(parent.context))");
        return new q20(itemProfileAvatarSelectedBindingInflate, aVar);
    }
}
