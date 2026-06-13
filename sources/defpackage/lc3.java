package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.sd3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.views.IntroImageView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class lc3 extends RecyclerView.Adapter<a> {
    public FrameLayout a;
    public IntroImageView b;
    public List<? extends sd3.a> c = new ArrayList();

    public final class a extends RecyclerView.ViewHolder {
        public final View a;
        public ImageView b;

        public a(View view) {
            super(view);
            this.a = view;
            View viewFindViewById = view.findViewById(R.id.image);
            kb.e(viewFindViewById, "view.findViewById<IntroImageView>(R.id.image)");
            this.b = (ImageView) viewFindViewById;
        }
    }

    public final sd3.a b(int i) {
        return this.c.get(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a aVar = (a) viewHolder;
        kb.f(aVar, "holder");
        String str = lc3.this.c.get(i).imageUrl;
        if (str != null) {
            qk2.f(aVar.a.getContext()).n(str).B(aVar.b);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fragment_slider, viewGroup, false);
        kb.d(viewInflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        this.a = frameLayout;
        View viewFindViewById = frameLayout.findViewById(R.id.image);
        kb.e(viewFindViewById, "root.findViewById(R.id.image)");
        this.b = (IntroImageView) viewFindViewById;
        if (qk2.v(viewGroup.getContext())) {
            IntroImageView introImageView = this.b;
            if (introImageView == null) {
                kb.m("image");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = introImageView.getLayoutParams();
            kb.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            layoutParams2.topMargin = 0;
        } else {
            IntroImageView introImageView2 = this.b;
            if (introImageView2 == null) {
                kb.m("image");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = introImageView2.getLayoutParams();
            kb.d(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.gravity = 48;
            IntroImageView introImageView3 = this.b;
            if (introImageView3 == null) {
                kb.m("image");
                throw null;
            }
            layoutParams4.topMargin = introImageView3.getContext().getResources().getDimensionPixelSize(R.dimen.new_large_padding);
        }
        FrameLayout frameLayout2 = this.a;
        if (frameLayout2 != null) {
            return new a(frameLayout2);
        }
        kb.m("root");
        throw null;
    }
}
