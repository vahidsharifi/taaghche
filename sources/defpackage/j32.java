package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.R;
import ir.mservices.mybook.adapters.miniBannerBox.MiniBannerBoxRecyclerHolder;
import ir.mservices.mybook.core.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class j32 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public MainActivity a;
    public hi b;

    public class a implements View.OnClickListener {
        public final /* synthetic */ ei a;

        public a(ei eiVar) {
            this.a = eiVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i;
            pk0 destination = this.a.getDestination();
            j32.this.getClass();
            if (!wv2.m() && ((i = destination.type) == 3 || i == 15)) {
                d.c(j32.this.a, R.string.network_error, null, null, null);
            } else {
                j32.this.a.l0(destination, view, false);
            }
        }
    }

    public j32(MainActivity mainActivity, hi hiVar) {
        this.a = mainActivity;
        b(hiVar, false);
    }

    public final void b(hi hiVar, boolean z) {
        this.b = hiVar == null ? new hi() : hiVar;
        int length = hiVar.getBanners().length;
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
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        MiniBannerBoxRecyclerHolder miniBannerBoxRecyclerHolder = (MiniBannerBoxRecyclerHolder) viewHolder;
        ei eiVar = this.b.getBanners().length > i ? this.b.getBanners()[i] : null;
        if (eiVar == null) {
            return;
        }
        miniBannerBoxRecyclerHolder.image.setBackgroundColor(ma0.o(eiVar.backgroundColor));
        ((LinearLayout.LayoutParams) miniBannerBoxRecyclerHolder.image.getLayoutParams()).width = ap.d();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) miniBannerBoxRecyclerHolder.image.getLayoutParams();
        this.b.isBig();
        layoutParams.height = ap.g == null ? 0 : (int) ((r1.g * 9) / 16.0f);
        ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) miniBannerBoxRecyclerHolder.a.getLayoutParams())).width = (int) ((this.a.getResources().getDimension(R.dimen.new_small_padding) * 2.0f) + ap.d());
        if (this.b.showFooter) {
            miniBannerBoxRecyclerHolder.title.setText(eiVar.footer);
            miniBannerBoxRecyclerHolder.title.setVisibility(0);
            str = eiVar.footer;
        } else {
            miniBannerBoxRecyclerHolder.title.setVisibility(8);
            str = "";
        }
        if (this.b.showSubfooter) {
            miniBannerBoxRecyclerHolder.des.setText(eiVar.subfooter);
            miniBannerBoxRecyclerHolder.des.setVisibility(0);
            str2 = str + eiVar.subfooter;
        } else {
            miniBannerBoxRecyclerHolder.des.setVisibility(8);
            str2 = str + "";
        }
        hi hiVar = this.b;
        if (hiVar.showFooter || hiVar.showSubfooter) {
            miniBannerBoxRecyclerHolder.image.setContentDescription(str2);
        } else {
            miniBannerBoxRecyclerHolder.image.setContentDescription("بنر");
        }
        qk2.f(this.a).n(ma0.f(eiVar.imageUrl, 0, ap.g == null ? 0 : (int) ((r4.g * 9) / 16.0f))).B(miniBannerBoxRecyclerHolder.image);
        if (eiVar.getDestination().type == 0) {
            miniBannerBoxRecyclerHolder.image.setClickable(false);
        } else {
            miniBannerBoxRecyclerHolder.image.setClickable(true);
            miniBannerBoxRecyclerHolder.image.setOnClickListener(new a(eiVar));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new MiniBannerBoxRecyclerHolder(LayoutInflater.from(this.a).inflate(R.layout.item_mini_banner_box_image, viewGroup, false));
    }
}
