package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.motion.widget.Key;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dolatkia.horizontallycardslibrary.databinding.ActionbarBinding;
import com.google.android.material.card.MaterialCardView;
import defpackage.g93;
import defpackage.rk2;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gx extends RecyclerView.ViewHolder {
    public ViewGroup a;
    public final kx b;
    public final ArrayList<ix> c;
    public LinearLayoutManager d;
    public float e;
    public float f;
    public int g;
    public MaterialCardView h;
    public RecyclerView i;
    public long j;
    public j1 k;
    public int l;
    public int m;
    public boolean n;
    public fx o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx(ViewGroup viewGroup, kx kxVar, ArrayList arrayList) {
        super(viewGroup);
        kb.f(kxVar, "cartViewPagerAdapter");
        kb.f(arrayList, "expandedRunnable");
        this.a = viewGroup;
        this.b = kxVar;
        this.c = arrayList;
        View viewFindViewById = this.itemView.findViewById(R.id.child);
        kb.d(viewFindViewById, "null cannot be cast to non-null type com.google.android.material.card.MaterialCardView");
        this.h = (MaterialCardView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.recyclerView);
        kb.e(viewFindViewById2, "itemView.findViewById(R.id.recyclerView)");
        this.i = (RecyclerView) viewFindViewById2;
        this.l = -1;
        rk2.a aVar = rk2.a;
        Context context = this.itemView.getContext();
        kb.e(context, "itemView.context");
        DisplayMetrics displayMetricsB = aVar.b(context);
        kb.c(displayMetricsB);
        int i = displayMetricsB.widthPixels;
        Context context2 = this.itemView.getContext();
        kb.e(context2, "itemView.context");
        float fA = i - aVar.a(30, context2);
        Context context3 = this.itemView.getContext();
        kb.e(context3, "itemView.context");
        kb.c(aVar.b(context3));
        this.e = fA / r1.widthPixels;
        Context context4 = this.itemView.getContext();
        kb.e(context4, "itemView.context");
        this.g = aVar.a(50, context4);
        Context context5 = this.itemView.getContext();
        kb.e(context5, "itemView.context");
        kb.c(aVar.b(context5));
        this.f = r8.heightPixels / this.e;
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        kb.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).height = (int) this.f;
        MaterialCardView materialCardView = this.h;
        kb.e(this.itemView.getContext(), "itemView.context");
        materialCardView.setPivotY(aVar.a(15, r2) / (1 - this.e));
        MaterialCardView materialCardView2 = this.h;
        Context context6 = this.itemView.getContext();
        kb.e(context6, "itemView.context");
        kb.c(aVar.b(context6));
        materialCardView2.setPivotX(r6.widthPixels / 2.0f);
        this.h.setScaleX(this.e);
        this.h.setScaleY(this.e);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.itemView.getContext(), 1, false);
        this.d = linearLayoutManager;
        this.i.setLayoutManager(linearLayoutManager);
        MaterialCardView materialCardView3 = this.h;
        Context context7 = materialCardView3.getContext();
        kb.e(context7, "child.context");
        materialCardView3.setCardBackgroundColor(kxVar.e(context7));
        this.i.addOnScrollListener(new ex(this));
        kb.e(this.itemView.getContext(), "itemView.context");
        d(kxVar.c(r6));
        this.o = new fx(this.itemView.getContext());
    }

    public final int a() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.i.getLayoutManager();
        if (linearLayoutManager == null) {
            return 0;
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
        if (viewFindViewByPosition == null) {
            return Integer.MAX_VALUE;
        }
        return Math.abs(viewFindViewByPosition.getTop());
    }

    public final void b(boolean z) {
        for (ix ixVar : this.c) {
            ixVar.b(z);
            if (z) {
                this.b.n(this.m, this.c.indexOf(ixVar));
            }
        }
    }

    public final void c(int i) {
        float f = this.e;
        ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
        kb.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i2 = this.g;
        if (i2 == 0 || i > i2) {
            if (!this.n) {
                b(true);
                this.n = true;
            }
            layoutParams2.height = -1;
            this.h.setScaleX(1.0f);
            this.h.setScaleY(1.0f);
            MaterialCardView materialCardView = this.h;
            g93 shapeAppearanceModel = materialCardView.getShapeAppearanceModel();
            shapeAppearanceModel.getClass();
            g93.a aVar = new g93.a(shapeAppearanceModel);
            aVar.h(0.0f);
            aVar.j(0.0f);
            aVar.f(0.0f);
            aVar.d(0.0f);
            materialCardView.setShapeAppearanceModel(new g93(aVar));
        } else {
            if (this.n) {
                b(false);
                this.n = false;
            }
            layoutParams2.height = (int) this.f;
            float f2 = i;
            float fB = ad0.b(1.0f, f, f2 / this.g, f);
            this.h.setScaleX(fB);
            this.h.setScaleY(fB);
            Iterator<T> it = this.c.iterator();
            while (it.hasNext()) {
                ((ix) it.next()).a(i);
            }
            float f3 = 1 - (f2 / this.g);
            kx kxVar = this.b;
            kb.e(this.itemView.getContext(), "itemView.context");
            d(f3 * kxVar.c(r2));
        }
        this.h.setLayoutParams(layoutParams2);
    }

    public final void d(float f) {
        MaterialCardView materialCardView = this.h;
        g93 shapeAppearanceModel = materialCardView.getShapeAppearanceModel();
        shapeAppearanceModel.getClass();
        g93.a aVar = new g93.a(shapeAppearanceModel);
        aVar.h(f);
        aVar.j(f);
        aVar.f(0.0f);
        aVar.d(0.0f);
        materialCardView.setShapeAppearanceModel(new g93(aVar));
    }

    public final boolean e(int i) {
        boolean z;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        if (this.l == -1) {
            this.l = this.b.b(this.i);
        }
        j1 j1Var = this.k;
        if (j1Var != null) {
            if (i <= this.l) {
                if (!(((ActionbarBinding) j1Var.d).actionBarBg.getTranslationY() == (-((float) ((ActionbarBinding) j1Var.d).getRoot().getHeight()))) && ((objectAnimator2 = (ObjectAnimator) j1Var.c) == null || !objectAnimator2.isRunning())) {
                    ObjectAnimator objectAnimator3 = (ObjectAnimator) j1Var.b;
                    if (objectAnimator3 != null) {
                        objectAnimator3.cancel();
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((ActionbarBinding) j1Var.d).actionBarBg, Key.TRANSLATION_Y, -r11.getRoot().getHeight());
                    j1Var.c = objectAnimatorOfFloat;
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setStartDelay(0L);
                    }
                    ObjectAnimator objectAnimator4 = (ObjectAnimator) j1Var.c;
                    if (objectAnimator4 != null) {
                        objectAnimator4.setDuration(300L);
                    }
                    ObjectAnimator objectAnimator5 = (ObjectAnimator) j1Var.c;
                    if (objectAnimator5 != null) {
                        objectAnimator5.start();
                    }
                }
                z = false;
            } else {
                ((ActionbarBinding) j1Var.d).actionBarBg.setVisibility(0);
                if (!(((ActionbarBinding) j1Var.d).actionBarBg.getTranslationY() == 0.0f) && ((objectAnimator = (ObjectAnimator) j1Var.b) == null || !objectAnimator.isRunning())) {
                    ObjectAnimator objectAnimator6 = (ObjectAnimator) j1Var.c;
                    if (objectAnimator6 != null) {
                        objectAnimator6.cancel();
                    }
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((ActionbarBinding) j1Var.d).actionBarBg, Key.TRANSLATION_Y, 0.0f);
                    j1Var.b = objectAnimatorOfFloat2;
                    if (objectAnimatorOfFloat2 != null) {
                        objectAnimatorOfFloat2.setStartDelay(0L);
                    }
                    ObjectAnimator objectAnimator7 = (ObjectAnimator) j1Var.b;
                    if (objectAnimator7 != null) {
                        objectAnimator7.setDuration(300L);
                    }
                    ObjectAnimator objectAnimator8 = (ObjectAnimator) j1Var.b;
                    if (objectAnimator8 != null) {
                        objectAnimator8.start();
                    }
                }
                z = true;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }
}
