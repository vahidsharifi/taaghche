package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.dolatkia.horizontallycardslibrary.databinding.ActionbarBinding;
import com.google.android.gms.analytics.ecommerce.Promotion;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class kx extends wi {
    public final Context a;
    public Integer d;
    public boolean f;
    public boolean g;
    public ArrayList<ix> b = new ArrayList<>();
    public SparseArray<vs2> c = new SparseArray<>();
    public SparseArray<RecyclerView.Adapter<RecyclerView.ViewHolder>> e = new SparseArray<>();

    public kx(Context context) {
        this.a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return (i() ? 1 : 0) + f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return (i() && i == getItemCount() - 1) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        kb.f(viewHolder, "holder");
        if (getItemViewType(i) != 0) {
            if (this.g) {
                return;
            }
            this.g = true;
            j();
            return;
        }
        if (f() >= i) {
            gx gxVar = (gx) viewHolder;
            gxVar.m = i;
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapterD = this.e.get(i);
            if (adapterD == null) {
                adapterD = d(i);
                this.e.put(i, adapterD);
            }
            gxVar.i.swapAdapter(adapterD, false);
            j1 j1Var = gxVar.k;
            View view = j1Var != null ? (View) j1Var.a : null;
            if (view != null) {
                m(i, view);
            }
            vs2 vs2Var = this.c.get(i);
            if (vs2Var != null) {
                RecyclerView.LayoutManager layoutManager = gxVar.i.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.onRestoreInstanceState(vs2Var.a);
                }
                gxVar.l = vs2Var.b;
                if (vs2Var.c) {
                    gxVar.c(Integer.MAX_VALUE);
                } else {
                    gxVar.c(0);
                }
                if (vs2Var.d) {
                    gxVar.e(Integer.MAX_VALUE);
                } else {
                    gxVar.e(0);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ActionbarBinding actionbarBinding;
        ImageView imageView;
        ActionbarBinding actionbarBinding2;
        ImageView imageView2;
        ActionbarBinding actionbarBinding3;
        ImageView imageView3;
        kb.f(viewGroup, "parent");
        if (i != 0) {
            View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.item_card_loading, viewGroup, false);
            kb.e(viewInflate, "from(context)\n          …d_loading, parent, false)");
            return new du1(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(this.a).inflate(R.layout.item_card, viewGroup, false);
        kb.e(viewInflate2, "from(context).inflate(R.…item_card, parent, false)");
        if (this.f) {
            viewInflate2.setScaleX(-1.0f);
        }
        ArrayList<ix> arrayList = this.b;
        viewGroup.getHeight();
        gx gxVar = new gx((ViewGroup) viewInflate2, this, arrayList);
        View viewP = p();
        kb.f(viewP, Promotion.ACTION_VIEW);
        Context context = gxVar.itemView.getContext();
        kb.e(context, "itemView.context");
        j1 j1Var = new j1(context, viewP);
        gxVar.k = j1Var;
        ActionbarBinding actionbarBinding4 = (ActionbarBinding) j1Var.d;
        ImageView imageView4 = actionbarBinding4 != null ? actionbarBinding4.closeImage : null;
        if (imageView4 != null) {
            imageView4.setContentDescription("بازگشت");
        }
        j1 j1Var2 = gxVar.k;
        if (j1Var2 != null && (actionbarBinding3 = (ActionbarBinding) j1Var2.d) != null && (imageView3 = actionbarBinding3.closeImage) != null) {
            kx kxVar = gxVar.b;
            kb.e(gxVar.h.getContext(), "child.context");
            kxVar.getClass();
            imageView3.setImageResource(R.drawable.ic_close);
        }
        j1 j1Var3 = gxVar.k;
        if (j1Var3 != null && (actionbarBinding2 = (ActionbarBinding) j1Var3.d) != null && (imageView2 = actionbarBinding2.closeImage) != null) {
            kx kxVar2 = gxVar.b;
            Context context2 = gxVar.h.getContext();
            kb.e(context2, "child.context");
            imageView2.setColorFilter(kxVar2.g(context2));
        }
        j1 j1Var4 = gxVar.k;
        if (j1Var4 != null && (actionbarBinding = (ActionbarBinding) j1Var4.d) != null && (imageView = actionbarBinding.closeImage) != null) {
            kx kxVar3 = gxVar.b;
            Context context3 = gxVar.h.getContext();
            kb.e(context3, "child.context");
            imageView.setOnClickListener(kxVar3.h(context3));
        }
        j1 j1Var5 = gxVar.k;
        kb.c(j1Var5);
        FrameLayout frameLayout = ((ActionbarBinding) j1Var5.d).rootView;
        kb.e(frameLayout, "actionbarBinding.rootView");
        ViewCompat.setTranslationZ(frameLayout, 60.0f);
        ViewGroup viewGroup2 = gxVar.a;
        j1 j1Var6 = gxVar.k;
        kb.c(j1Var6);
        FrameLayout frameLayout2 = ((ActionbarBinding) j1Var6.d).rootView;
        kb.e(frameLayout2, "actionbarBinding.rootView");
        viewGroup2.addView(frameLayout2, new ViewGroup.LayoutParams(-1, -2));
        return gxVar;
    }

    public final void r(ix ixVar) {
        if (this.b.contains(ixVar)) {
            return;
        }
        this.b.add(ixVar);
    }
}
