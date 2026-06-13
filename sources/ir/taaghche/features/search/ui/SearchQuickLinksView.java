package ir.taaghche.features.search.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.TranslateAnimation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dn2;
import defpackage.hy;
import defpackage.jq3;
import defpackage.kb;
import defpackage.m41;
import defpackage.p43;
import defpackage.r43;
import defpackage.t43;
import defpackage.u43;
import defpackage.w31;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchQuickLinksView extends RecyclerView {
    public static final /* synthetic */ int i = 0;
    public p43 a;
    public SparseArray<hy> b;
    public hy c;
    public TranslateAnimation d;
    public TranslateAnimation e;
    public b f;
    public a g;
    public m41<? super View, ? super String, jq3> h;

    public interface a {
        void a(hy hyVar);
    }

    public interface b {
        void a(boolean z, hy hyVar);

        void b();
    }

    public SearchQuickLinksView(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
        this.b = new SparseArray<>();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final hy getParentCategory() {
        SparseArray<hy> sparseArray = this.b;
        hy hyVar = this.c;
        Integer numValueOf = hyVar != null ? Integer.valueOf(hyVar.id) : null;
        kb.c(numValueOf);
        hy hyVar2 = sparseArray.get(sparseArray.get(numValueOf.intValue()).parent);
        kb.e(hyVar2, "categoriesTree.get(categ…otCategory?.id!!).parent)");
        return hyVar2;
    }

    public final void c() {
        setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        Context context = getContext();
        kb.e(context, "context");
        dn2 dn2Var = new dn2(context, new r43(this));
        Context context2 = getContext();
        kb.e(context2, "context");
        this.a = new p43(context2, dn2Var);
        setItemAnimator(null);
        setAdapter(this.a);
    }

    public final void d(SparseArray<hy> sparseArray) {
        kb.f(sparseArray, "categoriesTree");
        this.b = sparseArray;
        hy hyVar = sparseArray.get(0);
        this.c = hyVar;
        p43 p43Var = this.a;
        if (p43Var != null) {
            kb.c(hyVar);
            p43Var.c(hyVar);
        }
    }

    public final void e(int i2, w31<jq3> w31Var, boolean z) {
        TranslateAnimation translateAnimation;
        TranslateAnimation translateAnimation2;
        b bVar;
        if (z && (bVar = this.f) != null) {
            bVar.b();
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        kb.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iFindFirstVisibleItemPosition = i2 - ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        int childCount = getChildCount();
        if (childCount < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            View childAt = getChildAt(i3);
            if (childAt != null) {
                if (i3 == iFindFirstVisibleItemPosition) {
                    if (this.d == null) {
                        if (z) {
                            translateAnimation2 = new TranslateAnimation(0.0f, -getWidth(), 0.0f, 0.0f);
                            translateAnimation2.setDuration(190L);
                            translateAnimation2.setStartOffset(210L);
                            translateAnimation2.setFillAfter(true);
                        } else {
                            TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, getWidth(), 0.0f, 0.0f);
                            translateAnimation3.setDuration(133L);
                            translateAnimation3.setStartOffset(0L);
                            translateAnimation3.setFillAfter(true);
                            translateAnimation2 = translateAnimation3;
                        }
                        this.d = translateAnimation2;
                        translateAnimation2.setAnimationListener(new u43(this, w31Var));
                    }
                    childAt.startAnimation(this.d);
                } else {
                    if (this.e == null) {
                        if (z) {
                            translateAnimation = new TranslateAnimation(0.0f, -getWidth(), 0.0f, 0.0f);
                            translateAnimation.setFillAfter(true);
                            translateAnimation.setDuration(400L);
                        } else {
                            TranslateAnimation translateAnimation4 = new TranslateAnimation(0.0f, getWidth(), 0.0f, 0.0f);
                            translateAnimation4.setFillAfter(true);
                            translateAnimation4.setDuration(133L);
                            translateAnimation = translateAnimation4;
                        }
                        this.e = translateAnimation;
                        translateAnimation.setAnimationListener(new t43(this));
                    }
                    childAt.setVisibility(0);
                    childAt.startAnimation(this.e);
                }
            }
            if (i3 == childCount) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final m41<View, String, jq3> getOnItemClickListener() {
        return this.h;
    }

    public final void setOnItemClickListener(m41<? super View, ? super String, jq3> m41Var) {
        this.h = m41Var;
    }

    public final void setOpenBookDelegate(a aVar) {
        this.g = aVar;
    }

    public final void setStartAnimationDelegate(b bVar) {
        this.f = bVar;
    }

    public SearchQuickLinksView(Context context, AttributeSet attributeSet, int i2) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet, i2);
        this.b = new SparseArray<>();
        c();
    }
}
