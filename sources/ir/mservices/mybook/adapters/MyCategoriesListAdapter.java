package ir.mservices.mybook.adapters;

import android.app.Activity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.hy;
import defpackage.mc;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MyCategoriesListAdapter extends ir.mservices.mybook.adapters.a {
    public final Activity k;
    public ListView l;
    public TranslateAnimation m;
    public TranslateAnimation n;
    public TranslateAnimation o;
    public final Runnable p;
    public final Runnable q;

    public class CategoryViewHolder {

        @Optional
        @InjectView(R.id.categories_item_arrow)
        public ImageView categoryArrow;

        @Optional
        @InjectView(R.id.categories_item_root)
        public View categoryRoot;

        @Optional
        @InjectView(R.id.categories_item_title)
        public TextView categoryTitle;

        @Optional
        @InjectView(R.id.catDivider)
        public View divider;

        @Optional
        @InjectView(R.id.category_item_icon)
        public ImageView icon;

        public CategoryViewHolder(MyCategoriesListAdapter myCategoriesListAdapter, View view) {
            ButterKnife.inject(this, view);
            mc mcVarB = qk3.b();
            this.categoryTitle.setTextColor(mcVarB.Q1(myCategoriesListAdapter.k));
            this.icon.setColorFilter(mcVarB.Q1(myCategoriesListAdapter.k));
            this.categoryArrow.setColorFilter(mcVarB.Q1(myCategoriesListAdapter.k));
            this.divider.setBackgroundColor(mcVarB.u0(myCategoriesListAdapter.k));
            this.categoryRoot.setBackgroundColor(mcVarB.S1(myCategoriesListAdapter.k));
        }
    }

    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            MyCategoriesListAdapter.this.m = null;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class b implements Animation.AnimationListener {
        public final /* synthetic */ Runnable a;

        public b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            this.a.run();
            MyCategoriesListAdapter.this.n = null;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    public class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            MyCategoriesListAdapter myCategoriesListAdapter = MyCategoriesListAdapter.this;
            myCategoriesListAdapter.o = null;
            myCategoriesListAdapter.i = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MyCategoriesListAdapter(Activity activity, ListView listView, Runnable runnable, Runnable runnable2) {
        MainActivity mainActivity = (MainActivity) activity;
        super(activity, mainActivity.a, mainActivity.b0);
        this.k = activity;
        this.l = listView;
        this.p = runnable;
        this.q = runnable2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // ir.mservices.mybook.adapters.a
    public final void e(hy hyVar) {
        List<hy> list;
        this.h = hyVar;
        List<hy> list2 = this.c;
        if (list2 == 0) {
            this.c = new ArrayList();
        } else {
            list2.clear();
        }
        this.c.addAll(hyVar.children);
        if (hyVar.id != 0 && (list = hyVar.children) != null && list.size() != 0) {
            this.c.add(0, new hy(hyVar.id, hyVar.getDestination(), hyVar.parent, this.b.getResources().getString(R.string.all) + " " + hyVar.title, "#00a2a4", hyVar.iconUrl, hyVar.viewType));
        }
        if (hyVar.id != 0) {
            this.g = false;
        } else {
            this.g = true;
        }
        if (this.c != null) {
            notifyDataSetChanged();
        }
        Runnable runnable = this.p;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ir.mservices.mybook.adapters.a
    public final void f(int i) {
        this.l.setSelection(i);
    }

    @Override // ir.mservices.mybook.adapters.a
    public final void h(boolean z) {
        if (this.l == null || getCount() == 0) {
            return;
        }
        int childCount = this.l.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.l.getChildAt(i);
            if (this.o == null) {
                if (z) {
                    TranslateAnimation translateAnimation = new TranslateAnimation(childAt.getWidth(), 0.0f, 0.0f, 0.0f);
                    this.o = translateAnimation;
                    translateAnimation.setDuration(230L);
                } else {
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(-childAt.getWidth(), 0.0f, 0.0f, 0.0f);
                    this.o = translateAnimation2;
                    translateAnimation2.setDuration(133L);
                }
                this.o.setFillAfter(true);
                this.o.setAnimationListener(new c());
            }
            childAt.setVisibility(0);
            childAt.startAnimation(this.o);
        }
    }

    @Override // ir.mservices.mybook.adapters.a
    public final void i(int i, Runnable runnable, boolean z) {
        if (this.l == null || getCount() == 0) {
            return;
        }
        int firstVisiblePosition = i - this.l.getFirstVisiblePosition();
        int childCount = this.l.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.l.getChildAt(i2);
            if (i2 == firstVisiblePosition) {
                if (this.m == null) {
                    if (z) {
                        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -childAt.getWidth(), 0.0f, 0.0f);
                        this.m = translateAnimation;
                        translateAnimation.setDuration(190L);
                        this.m.setStartOffset(210L);
                    } else {
                        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, childAt.getWidth(), 0.0f, 0.0f);
                        this.m = translateAnimation2;
                        translateAnimation2.setDuration(133L);
                        this.m.setStartOffset(0L);
                    }
                    this.m.setAnimationListener(new a());
                }
                childAt.startAnimation(this.m);
            } else {
                if (this.n == null) {
                    if (z) {
                        TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, -childAt.getWidth(), 0.0f, 0.0f);
                        this.n = translateAnimation3;
                        translateAnimation3.setDuration(400L);
                    } else {
                        TranslateAnimation translateAnimation4 = new TranslateAnimation(0.0f, childAt.getWidth(), 0.0f, 0.0f);
                        this.n = translateAnimation4;
                        translateAnimation4.setDuration(133L);
                    }
                    this.n.setAnimationListener(new b(runnable));
                }
                childAt.startAnimation(this.n);
            }
        }
    }
}
