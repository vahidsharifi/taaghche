package com.dolatkia.horizontallycardslibrary;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.dolatkia.horizontallycardslibrary.CardViewPager;
import com.google.android.gms.analytics.ecommerce.Promotion;
import defpackage.av3;
import defpackage.gx;
import defpackage.kb;
import defpackage.kx;
import defpackage.nu;
import defpackage.rk2;

/* JADX INFO: loaded from: classes.dex */
public final class CardViewPager extends FrameLayout implements View.OnAttachStateChangeListener {
    public static final /* synthetic */ int f = 0;
    public ViewPager2 a;
    public RecyclerView b;
    public boolean c;
    public av3 d;
    public kx e;

    public static final class a extends ViewPager2.OnPageChangeCallback {
        public int a = -1;
        public final /* synthetic */ kx b;
        public final /* synthetic */ CardViewPager c;

        public a(kx kxVar, CardViewPager cardViewPager) {
            this.b = kxVar;
            this.c = cardViewPager;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public final void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            this.b.d = Integer.valueOf(i);
            if (f == 0.0f) {
                RecyclerView recyclerView = this.c.b;
                if (recyclerView == null) {
                    kb.m("recyclerView");
                    throw null;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition instanceof gx) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        ((gx) viewHolderFindViewHolderForAdapterPosition).itemView.setOutlineProvider(null);
                    }
                    gx gxVar = (gx) viewHolderFindViewHolderForAdapterPosition;
                    ViewCompat.setTranslationZ(gxVar.itemView, 2.0f);
                    RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = gxVar.i.getAdapter();
                    if (adapter != null) {
                        kx kxVar = this.b;
                        if (this.a != i) {
                            kxVar.l(adapter);
                            this.a = i;
                        }
                        kxVar.o(adapter);
                    }
                }
                RecyclerView recyclerView2 = this.c.b;
                if (recyclerView2 == null) {
                    kb.m("recyclerView");
                    throw null;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(i - 1);
                if (viewHolderFindViewHolderForAdapterPosition2 instanceof gx) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        ((gx) viewHolderFindViewHolderForAdapterPosition2).itemView.setOutlineProvider(null);
                    }
                    gx gxVar2 = (gx) viewHolderFindViewHolderForAdapterPosition2;
                    ViewCompat.setTranslationZ(gxVar2.itemView, 1.0f);
                    if (gxVar2.i.getAdapter() != null) {
                        this.b.getClass();
                    }
                }
                RecyclerView recyclerView3 = this.c.b;
                if (recyclerView3 == null) {
                    kb.m("recyclerView");
                    throw null;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition3 = recyclerView3.findViewHolderForAdapterPosition(i + 1);
                if (viewHolderFindViewHolderForAdapterPosition3 instanceof gx) {
                    if (Build.VERSION.SDK_INT >= 21) {
                        ((gx) viewHolderFindViewHolderForAdapterPosition3).itemView.setOutlineProvider(null);
                    }
                    gx gxVar3 = (gx) viewHolderFindViewHolderForAdapterPosition3;
                    ViewCompat.setTranslationZ(gxVar3.itemView, 1.0f);
                    if (gxVar3.i.getAdapter() != null) {
                        this.b.getClass();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kb.f(context, "context");
        a();
    }

    public final void a() {
        DisplayMetrics displayMetrics;
        setViewPager2(new ViewPager2(getContext()));
        getViewPager2().setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        getViewPager2().setOrientation(0);
        getViewPager2().setOffscreenPageLimit(1);
        getViewPager2().setClipToPadding(false);
        getViewPager2().setClipChildren(false);
        View childAt = getViewPager2().getChildAt(0);
        kb.d(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) childAt;
        this.b = recyclerView;
        recyclerView.setItemViewCacheSize(0);
        this.d = new av3(getViewPager2());
        addView(getViewPager2());
        Context context = getContext();
        kb.e(context, "context");
        float f2 = 25;
        if (Build.VERSION.SDK_INT > 23) {
            displayMetrics = context.getResources().getDisplayMetrics();
        } else {
            if (rk2.b == null) {
                rk2.b = context.getResources().getDisplayMetrics();
            }
            displayMetrics = rk2.b;
        }
        kb.c(displayMetrics);
        final int iG = nu.g((displayMetrics.densityDpi / 160.0f) * f2);
        getViewPager2().setPageTransformer(new ViewPager2.PageTransformer() { // from class: hx
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f3) {
                int i = iG;
                int i2 = CardViewPager.f;
                kb.f(view, Promotion.ACTION_VIEW);
                if (f3 < -1.0f || f3 > 1.0f) {
                    return;
                }
                view.setTranslationX(f3 * (-i));
            }
        });
        addOnAttachStateChangeListener(this);
    }

    public final void b(kx kxVar, int i) {
        kxVar.f = this.c;
        getViewPager2().setAdapter(kxVar);
        av3 av3Var = this.d;
        if (av3Var == null) {
            kb.m("viewPagerCardsChangeListener");
            throw null;
        }
        kxVar.r(av3Var);
        this.e = kxVar;
        Integer num = kxVar.d;
        if (num != null) {
            getViewPager2().setCurrentItem(num.intValue(), false);
        } else {
            getViewPager2().setCurrentItem(i, false);
        }
        getViewPager2().registerOnPageChangeCallback(new a(kxVar, this));
    }

    public final ViewPager2 getViewPager2() {
        ViewPager2 viewPager2 = this.a;
        if (viewPager2 != null) {
            return viewPager2;
        }
        kb.m("viewPager2");
        throw null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        kx kxVar = this.e;
        if (kxVar != null) {
            av3 av3Var = this.d;
            if (av3Var != null) {
                kxVar.r(av3Var);
            } else {
                kb.m("viewPagerCardsChangeListener");
                throw null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        kx kxVar = this.e;
        if (kxVar != null) {
            av3 av3Var = this.d;
            if (av3Var == null) {
                kb.m("viewPagerCardsChangeListener");
                throw null;
            }
            if (kxVar.b.contains(av3Var)) {
                kxVar.b.remove(av3Var);
            }
        }
    }

    public final void setViewPager2(ViewPager2 viewPager2) {
        kb.f(viewPager2, "<set-?>");
        this.a = viewPager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kb.f(context, "context");
        a();
    }
}
