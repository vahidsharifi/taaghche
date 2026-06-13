package defpackage;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.bannerBox.BannerBoxRecyclerHolder;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class gi extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public MainActivity a;
    public hi b;
    public boolean c = false;

    public class a implements View.OnClickListener {
        public final /* synthetic */ ei a;

        public a(ei eiVar, int i) {
            this.a = eiVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i;
            pk0 destination = this.a.getDestination();
            gi.this.getClass();
            if (!wv2.m() && ((i = destination.type) == 3 || i == 15)) {
                d.c(gi.this.a, R.string.network_error, null, null, null);
            } else {
                gi.this.getClass();
                gi.this.a.l0(destination, view, false);
            }
        }
    }

    public gi(MainActivity mainActivity, hi hiVar) {
        this.a = mainActivity;
        b(hiVar, false);
    }

    public final void b(hi hiVar, boolean z) {
        this.b = hiVar == null ? new hi() : hiVar;
        this.c = hiVar.getBanners().length == 1;
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        hi hiVar = this.b;
        if (hiVar == null) {
            return 0;
        }
        return hiVar.getBanners().length;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({RecyclerView.TAG})
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        BannerBoxRecyclerHolder bannerBoxRecyclerHolder = (BannerBoxRecyclerHolder) viewHolder;
        ei eiVar = this.b.getBanners().length > i ? this.b.getBanners()[i] : null;
        if (eiVar == null) {
            return;
        }
        bannerBoxRecyclerHolder.image.setBackgroundColor(ma0.o(eiVar.backgroundColor));
        ((LinearLayout.LayoutParams) bannerBoxRecyclerHolder.image.getLayoutParams()).height = ap.a(this.c, this.b.isBig());
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) bannerBoxRecyclerHolder.a.getLayoutParams();
        boolean z = this.c;
        cp cpVar = ap.g;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = cpVar == null ? 0 : cpVar.f(z) + ((int) (cpVar.a.getResources().getDimension(R.dimen.new_small_padding) * 2));
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) bannerBoxRecyclerHolder.image.getLayoutParams();
        boolean z2 = this.c;
        cp cpVar2 = ap.g;
        layoutParams2.width = cpVar2 == null ? 0 : cpVar2.f(z2);
        if (this.b.showFooter) {
            bannerBoxRecyclerHolder.title.setText(eiVar.footer);
            bannerBoxRecyclerHolder.title.setVisibility(0);
            str = eiVar.footer;
        } else {
            bannerBoxRecyclerHolder.title.setVisibility(8);
            str = "";
        }
        if (this.b.showSubfooter) {
            bannerBoxRecyclerHolder.des.setText(eiVar.subfooter);
            bannerBoxRecyclerHolder.des.setVisibility(0);
            str2 = str + eiVar.subfooter;
        } else {
            bannerBoxRecyclerHolder.des.setVisibility(8);
            str2 = str + "";
        }
        hi hiVar = this.b;
        if (hiVar.showFooter || hiVar.showSubfooter) {
            bannerBoxRecyclerHolder.image.setContentDescription(str2);
        } else {
            bannerBoxRecyclerHolder.image.setContentDescription(this.a.getString(R.string.banner_simple));
        }
        qk2.f(this.a).n(ma0.f(eiVar.imageUrl, 0, ap.a(this.c, false))).B(bannerBoxRecyclerHolder.image);
        if (eiVar.getDestination().type == 0) {
            bannerBoxRecyclerHolder.image.setClickable(false);
        } else {
            bannerBoxRecyclerHolder.image.setClickable(true);
            bannerBoxRecyclerHolder.image.setOnClickListener(new a(eiVar, i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new BannerBoxRecyclerHolder(LayoutInflater.from(this.a).inflate(R.layout.item_banner_box_image, viewGroup, false));
    }
}
