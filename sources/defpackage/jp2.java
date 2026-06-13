package defpackage;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import defpackage.dk;
import defpackage.g93;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.LayoutReadingDeskContentBinding;
import ir.mservices.mybook.databinding.LayoutReadingDeskErrorBinding;
import ir.mservices.mybook.databinding.LayoutReadingDeskNoBookBinding;
import ir.mservices.mybook.databinding.LayoutReadingTimeBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class jp2 implements dk.a, oj0 {
    public final mq2 a;
    public final ReadingDeskViewModel b;
    public final LayoutReadingDeskContentBinding c;
    public final LayoutReadingDeskNoBookBinding d;
    public final LayoutReadingDeskErrorBinding e;
    public final ep2 f;
    public BaseLinearLayoutManager g;
    public ArrayList<jp> h;
    public final n70 i;
    public nk0 j;
    public boolean k;

    public static final class a extends fp1 implements w31<jq3> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            MaterialCardView root;
            AppCompatImageView appCompatImageView;
            jp2 jp2Var = jp2.this;
            jp2Var.getClass();
            RotateAnimation rotateAnimation = new RotateAnimation(360.0f, 0.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setStartOffset(0L);
            rotateAnimation.setDuration(1600L);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setInterpolator(jp2Var.a.getContext(), R.anim.decelerate_interpolator);
            LayoutReadingTimeBinding readingTimeBinding = jp2Var.a.getReadingTimeBinding();
            if (readingTimeBinding != null && (root = readingTimeBinding.getRoot()) != null && (appCompatImageView = (AppCompatImageView) root.findViewById(ir.mservices.mybook.R.id.imgDeskSync)) != null) {
                appCompatImageView.startAnimation(rotateAnimation);
            }
            return jq3.a;
        }
    }

    public static final class b extends fp1 implements w31<jq3> {
        public b() {
            super(0);
        }

        @Override // defpackage.w31
        public final jq3 invoke() {
            MaterialCardView root;
            LayoutReadingTimeBinding readingTimeBinding = jp2.this.a.getReadingTimeBinding();
            AppCompatImageView appCompatImageView = (readingTimeBinding == null || (root = readingTimeBinding.getRoot()) == null) ? null : (AppCompatImageView) root.findViewById(ir.mservices.mybook.R.id.imgDeskSync);
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
            return jq3.a;
        }
    }

    public jp2(mq2 mq2Var, ReadingDeskViewModel readingDeskViewModel) {
        kb.f(mq2Var, "parentLayout");
        this.a = mq2Var;
        this.b = readingDeskViewModel;
        LayoutReadingDeskContentBinding layoutReadingDeskContentBindingInflate = LayoutReadingDeskContentBinding.inflate(LayoutInflater.from(mq2Var.getContext()));
        kb.e(layoutReadingDeskContentBindingInflate, "inflate(LayoutInflater.from(parentLayout.context))");
        this.c = layoutReadingDeskContentBindingInflate;
        LayoutReadingDeskNoBookBinding layoutReadingDeskNoBookBindingInflate = LayoutReadingDeskNoBookBinding.inflate(LayoutInflater.from(mq2Var.getContext()));
        kb.e(layoutReadingDeskNoBookBindingInflate, "inflate(LayoutInflater.from(parentLayout.context))");
        this.d = layoutReadingDeskNoBookBindingInflate;
        LayoutReadingDeskErrorBinding layoutReadingDeskErrorBindingInflate = LayoutReadingDeskErrorBinding.inflate(LayoutInflater.from(mq2Var.getContext()));
        kb.e(layoutReadingDeskErrorBindingInflate, "inflate(LayoutInflater.from(parentLayout.context))");
        this.e = layoutReadingDeskErrorBindingInflate;
        this.f = new ep2();
        this.i = new n70();
    }

    public static final void e(jp2 jp2Var, jp jpVar, boolean z) {
        jp2Var.getClass();
        if (jpVar.isOnDesk()) {
            ArrayList<jp> arrayList = jp2Var.h;
            if (arrayList == null) {
                kb.m("deskBooksList");
                throw null;
            }
            if (arrayList.contains(jpVar)) {
                return;
            }
        }
        if (z) {
            ReadingDeskViewModel readingDeskViewModel = jp2Var.b;
            readingDeskViewModel.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jpVar.setLastReadingTime(jCurrentTimeMillis);
            jpVar.setLastActivityTime(jCurrentTimeMillis);
            readingDeskViewModel.d.R(jpVar.getId(), jCurrentTimeMillis);
        } else {
            Toast.makeText(jp2Var.a.getParentActivity(), jp2Var.a.getParentActivity().getString(ir.mservices.mybook.R.string.reading_time_added_to_desk), 0).show();
        }
        jp2Var.b.j(jpVar, jp2Var, true);
        jp2Var.q(true);
    }

    @Override // defpackage.oj0
    public final void a(jp jpVar, boolean z) {
        kb.f(jpVar, "book");
        l(jpVar);
        r(jpVar, z);
    }

    @Override // defpackage.oj0
    public final void b(jp jpVar) {
        MaterialCardView root;
        FrameLayout frameLayout;
        kb.f(jpVar, "book");
        if (this.k) {
            LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
            if (readingTimeBinding != null && (root = readingTimeBinding.getRoot()) != null && (frameLayout = (FrameLayout) root.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
                frameLayout.removeAllViews();
            }
            this.h = j();
            k();
            u();
            this.k = false;
        } else {
            ArrayList<jp> arrayList = this.h;
            if (arrayList == null) {
                kb.m("deskBooksList");
                throw null;
            }
            if (arrayList.size() > 20 && this.b.c() > 21) {
                ArrayList<jp> arrayList2 = this.h;
                if (arrayList2 == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                arrayList2.remove(20);
            }
            ArrayList<jp> arrayList3 = this.h;
            if (arrayList3 == null) {
                kb.m("deskBooksList");
                throw null;
            }
            arrayList3.add(jpVar);
            m();
        }
        r(jpVar, true);
        w();
    }

    @Override // defpackage.oj0
    public final void c(jp jpVar) {
        kb.f(jpVar, "book");
        ArrayList<jp> arrayList = this.h;
        if (arrayList == null) {
            kb.m("deskBooksList");
            throw null;
        }
        int iIndexOf = arrayList.indexOf(jpVar);
        if (iIndexOf != -1) {
            ArrayList<jp> arrayList2 = this.h;
            if (arrayList2 == null) {
                kb.m("deskBooksList");
                throw null;
            }
            if (arrayList2.size() == 21 && this.b.c() > 20) {
                ArrayList arrayListB = this.b.b();
                ArrayList<jp> arrayList3 = this.h;
                if (arrayList3 == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                arrayList3.add(20, (jp) arrayListB.get(20));
                nk0 nk0Var = this.j;
                if (nk0Var != null) {
                    nk0Var.notifyItemInserted(20);
                }
            }
            ArrayList<jp> arrayList4 = this.h;
            if (arrayList4 == null) {
                kb.m("deskBooksList");
                throw null;
            }
            arrayList4.remove(iIndexOf);
            nk0 nk0Var2 = this.j;
            if (nk0Var2 != null) {
                nk0Var2.notifyItemRemoved(iIndexOf);
            }
            nk0 nk0Var3 = this.j;
            if (nk0Var3 != null) {
                ArrayList<jp> arrayList5 = this.h;
                if (arrayList5 == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                nk0Var3.notifyItemRangeChanged(iIndexOf, arrayList5.size());
            }
            Toast.makeText(this.a.getParentActivity(), this.a.getParentActivity().getString(ir.mservices.mybook.R.string.reading_time_book_remove_successful), 0).show();
        }
        w();
        ArrayList<jp> arrayList6 = this.h;
        if (arrayList6 == null) {
            kb.m("deskBooksList");
            throw null;
        }
        if (arrayList6.isEmpty()) {
            h(this.b.e());
        }
    }

    @Override // defpackage.oj0
    public final void d(jp jpVar) {
        kb.f(jpVar, "book");
        n(0, jpVar);
        o();
        nk0 nk0Var = this.j;
        if (nk0Var != null) {
            nk0Var.notifyItemChanged(0);
        }
    }

    public final void f() {
        nk0 nk0Var = this.j;
        boolean z = false;
        if (nk0Var != null && !nk0Var.h) {
            z = true;
        }
        if (z) {
            iq2.a.b(this.a.getParentActivity());
        }
    }

    public final void g(boolean z) {
        MaterialCardView root;
        MaterialCardView root2;
        AppCompatTextView appCompatTextView = null;
        if (z) {
            LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
            if (readingTimeBinding != null && (root2 = readingTimeBinding.getRoot()) != null) {
                appCompatTextView = (AppCompatTextView) root2.findViewById(ir.mservices.mybook.R.id.txtDeskBooksNumber);
            }
            if (appCompatTextView == null) {
                return;
            }
            appCompatTextView.setVisibility(0);
            return;
        }
        LayoutReadingTimeBinding readingTimeBinding2 = this.a.getReadingTimeBinding();
        if (readingTimeBinding2 != null && (root = readingTimeBinding2.getRoot()) != null) {
            appCompatTextView = (AppCompatTextView) root.findViewById(ir.mservices.mybook.R.id.txtDeskBooksNumber);
        }
        if (appCompatTextView == null) {
            return;
        }
        appCompatTextView.setVisibility(8);
    }

    public final void h(boolean z) {
        MaterialCardView root;
        FrameLayout frameLayout;
        MaterialCardView root2;
        FrameLayout frameLayout2;
        MaterialCardView root3;
        FrameLayout frameLayout3;
        MaterialCardView root4;
        FrameLayout frameLayout4;
        g(false);
        this.k = true;
        if (z) {
            LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
            if (readingTimeBinding != null && (root4 = readingTimeBinding.getRoot()) != null && (frameLayout4 = (FrameLayout) root4.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
                frameLayout4.removeAllViews();
            }
            LayoutReadingTimeBinding readingTimeBinding2 = this.a.getReadingTimeBinding();
            if (readingTimeBinding2 != null && (root3 = readingTimeBinding2.getRoot()) != null && (frameLayout3 = (FrameLayout) root3.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
                frameLayout3.addView(this.d.getRoot());
            }
        } else {
            ((AppCompatTextView) this.d.getRoot().findViewById(ir.mservices.mybook.R.id.txtNoReadingBooksSubtitle)).setText(this.a.getContext().getString(ir.mservices.mybook.R.string.no_books_in_library));
            LayoutReadingTimeBinding readingTimeBinding3 = this.a.getReadingTimeBinding();
            if (readingTimeBinding3 != null && (root2 = readingTimeBinding3.getRoot()) != null && (frameLayout2 = (FrameLayout) root2.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
                frameLayout2.removeAllViews();
            }
            LayoutReadingTimeBinding readingTimeBinding4 = this.a.getReadingTimeBinding();
            if (readingTimeBinding4 != null && (root = readingTimeBinding4.getRoot()) != null && (frameLayout = (FrameLayout) root.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
                frameLayout.addView(this.d.getRoot());
            }
        }
        this.f.f(this.d, this.a.getParentActivity());
    }

    public final void i() {
        this.k = false;
        w();
        nk0 nk0Var = this.j;
        if (nk0Var != null) {
            ArrayList<jp> arrayList = this.h;
            if (arrayList != null) {
                nk0Var.p(arrayList);
            } else {
                kb.m("deskBooksList");
                throw null;
            }
        }
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        AudioPlayerActivity parentActivity = this.a.getParentActivity();
        kb.d(parentActivity, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
        ((MainActivity) parentActivity).U0(9, this.a.getContext().getResources().getString(ir.mservices.mybook.R.string.reading_desk));
    }

    public final ArrayList<jp> j() {
        ArrayList<jp> arrayListB = this.b.b();
        return arrayListB.size() > 21 ? new ArrayList<>(arrayListB.subList(0, 21)) : arrayListB;
    }

    public final void k() {
        LayoutReadingTimeBinding readingTimeBinding;
        MaterialCardView root;
        MaterialCardView root2;
        FrameLayout frameLayout;
        MaterialCardView root3;
        FrameLayout frameLayout2;
        MaterialCardView root4;
        MaterialCardView materialCardView;
        mq2 mq2Var = this.a;
        if (!mq2Var.h()) {
            LayoutReadingTimeBinding layoutReadingTimeBinding = mq2Var.b;
            if (layoutReadingTimeBinding != null && (materialCardView = layoutReadingTimeBinding.cvReadingTimeRoot) != null) {
                g93 shapeAppearanceModel = materialCardView.getShapeAppearanceModel();
                shapeAppearanceModel.getClass();
                g93.a aVar = new g93.a(shapeAppearanceModel);
                kb.e(mq2Var.getContext(), "context");
                aVar.h(vs3.e(r3, 20));
                kb.e(mq2Var.getContext(), "context");
                aVar.j(vs3.e(r3, 20));
                kb.e(mq2Var.getContext(), "context");
                aVar.f(vs3.e(r3, 20));
                kb.e(mq2Var.getContext(), "context");
                aVar.d(vs3.e(r3, 20));
                materialCardView.setShapeAppearanceModel(new g93(aVar));
            }
            LayoutReadingTimeBinding readingTimeBinding2 = mq2Var.getReadingTimeBinding();
            if (readingTimeBinding2 != null && (root4 = readingTimeBinding2.getRoot()) != null) {
                mq2 mq2Var2 = this.a;
                AppCompatImageView appCompatImageView = (AppCompatImageView) root4.findViewById(ir.mservices.mybook.R.id.imgDeskCollapseIcon);
                kb.e(appCompatImageView, "it.imgDeskCollapseIcon");
                mq2Var2.k(appCompatImageView, true);
            }
        }
        LayoutReadingTimeBinding readingTimeBinding3 = this.a.getReadingTimeBinding();
        if (readingTimeBinding3 != null && (root3 = readingTimeBinding3.getRoot()) != null && (frameLayout2 = (FrameLayout) root3.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
            frameLayout2.removeAllViews();
        }
        LayoutReadingTimeBinding readingTimeBinding4 = this.a.getReadingTimeBinding();
        if (readingTimeBinding4 != null && (root2 = readingTimeBinding4.getRoot()) != null && (frameLayout = (FrameLayout) root2.findViewById(ir.mservices.mybook.R.id.flReadingDeskContentContainer)) != null) {
            frameLayout.addView(this.c.getRoot());
        }
        if (this.h == null) {
            kb.m("deskBooksList");
            throw null;
        }
        if (!r0.isEmpty()) {
            this.j = new nk0(this.a.getParentActivity(), this.b, this, this, this.a);
            Context context = this.a.getContext();
            kb.e(context, "parentLayout.context");
            this.g = new BaseLinearLayoutManager(context, 2, true, true);
            nk0 nk0Var = this.j;
            if (nk0Var != null && (readingTimeBinding = this.a.getReadingTimeBinding()) != null && (root = readingTimeBinding.getRoot()) != null) {
                BaseLinearLayoutManager baseLinearLayoutManager = this.g;
                if (baseLinearLayoutManager == null) {
                    kb.m("layoutManager");
                    throw null;
                }
                RecyclerView recyclerView = (RecyclerView) root.findViewById(ir.mservices.mybook.R.id.rvReadingDesk);
                kb.e(recyclerView, "it1.rvReadingDesk");
                recyclerView.setLayoutManager(baseLinearLayoutManager);
                recyclerView.setItemViewCacheSize(30);
                recyclerView.setHasFixedSize(true);
                recyclerView.setAdapter(nk0Var);
            }
            nk0 nk0Var2 = this.j;
            if (nk0Var2 != null) {
                ArrayList<jp> arrayList = this.h;
                if (arrayList == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                nk0Var2.p(arrayList);
            }
        }
        v();
    }

    public final void l(jp jpVar) {
        jp jpVarP;
        ReadingDeskViewModel readingDeskViewModel = this.b;
        readingDeskViewModel.getClass();
        if (jpVar != null) {
            jpVarP = readingDeskViewModel.d.p(jpVar.getId());
        } else {
            jpVarP = null;
        }
        if (jpVarP != null) {
            jpVarP.copyServerObject(jpVar);
        } else {
            if (jpVar != null) {
                jpVar.clearDbFiles();
            }
            jpVarP = jpVar;
        }
        if (jpVarP != null) {
            ArrayList<jp> arrayList = this.h;
            if (arrayList == null) {
                kb.m("deskBooksList");
                throw null;
            }
            int iIndexOf = arrayList.indexOf(jpVar);
            if (iIndexOf > -1) {
                ArrayList<jp> arrayList2 = this.h;
                if (arrayList2 == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                qp3.a(arrayList2).remove(jpVar);
                ArrayList<jp> arrayList3 = this.h;
                if (arrayList3 == null) {
                    kb.m("deskBooksList");
                    throw null;
                }
                arrayList3.add(iIndexOf, jpVarP);
                nk0 nk0Var = this.j;
                if (nk0Var != null) {
                    nk0Var.notifyItemChanged(iIndexOf);
                }
            }
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void m() {
        nk0 nk0Var = this.j;
        if (nk0Var != null) {
            nk0Var.notifyDataSetChanged();
        }
    }

    public final void n(int i, jp jpVar) {
        ArrayList<jp> arrayList = this.h;
        if (arrayList == null) {
            kb.m("deskBooksList");
            throw null;
        }
        int iIndexOf = arrayList.indexOf(jpVar);
        ArrayList<jp> arrayList2 = this.h;
        if (arrayList2 == null) {
            kb.m("deskBooksList");
            throw null;
        }
        if (i >= arrayList2.size()) {
            ArrayList<jp> arrayList3 = this.h;
            if (arrayList3 == null) {
                kb.m("deskBooksList");
                throw null;
            }
            i = arrayList3.size() - 1;
        }
        if (iIndexOf > -1) {
            ArrayList<jp> arrayList4 = this.h;
            if (arrayList4 == null) {
                kb.m("deskBooksList");
                throw null;
            }
            arrayList4.remove(iIndexOf);
            ArrayList<jp> arrayList5 = this.h;
            if (arrayList5 == null) {
                kb.m("deskBooksList");
                throw null;
            }
            arrayList5.add(i, jpVar);
            nk0 nk0Var = this.j;
            if (nk0Var != null) {
                nk0Var.notifyItemMoved(iIndexOf, i);
            }
        }
    }

    public final void o() {
        BaseLinearLayoutManager baseLinearLayoutManager = this.g;
        if (baseLinearLayoutManager == null) {
            kb.m("layoutManager");
            throw null;
        }
        if (baseLinearLayoutManager.findFirstVisibleItemPosition() > 0) {
            p(true);
        } else {
            p(false);
        }
    }

    public final void p(boolean z) {
        MaterialCardView root;
        RecyclerView recyclerView;
        if (z) {
            BaseLinearLayoutManager baseLinearLayoutManager = this.g;
            if (baseLinearLayoutManager != null) {
                baseLinearLayoutManager.scrollToPositionWithOffset(0, 5);
                return;
            } else {
                kb.m("layoutManager");
                throw null;
            }
        }
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        if (readingTimeBinding == null || (root = readingTimeBinding.getRoot()) == null || (recyclerView = (RecyclerView) root.findViewById(ir.mservices.mybook.R.id.rvReadingDesk)) == null) {
            return;
        }
        recyclerView.scrollToPosition(0);
    }

    public final void q(boolean z) {
        Context context = this.a.getContext();
        kb.e(context, "parentLayout.context");
        context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putBoolean("keyRequiresDeskUpdate", z).apply();
    }

    public final void r(jp jpVar, boolean z) {
        if (jpVar.isPinnedToDesk()) {
            return;
        }
        if (jpVar.getReadPortion() >= 0.95d) {
            if (this.b.d() != null) {
                n(1, jpVar);
                o();
                return;
            }
            n(0, jpVar);
            o();
            nk0 nk0Var = this.j;
            if (nk0Var != null) {
                nk0Var.notifyItemChanged(0);
                return;
            }
            return;
        }
        ArrayList<jp> arrayList = this.h;
        if (arrayList == null) {
            kb.m("deskBooksList");
            throw null;
        }
        int i = 0;
        for (jp jpVar2 : arrayList) {
            if ((jpVar2.isPinnedToDesk() || jpVar2.getReadPortion() >= 0.95d) || jpVar.getLastReadingTime() < jpVar2.getLastReadingTime()) {
                i++;
            }
        }
        n(i, jpVar);
        if (z) {
            BaseLinearLayoutManager baseLinearLayoutManager = this.g;
            if (baseLinearLayoutManager == null) {
                kb.m("layoutManager");
                throw null;
            }
            baseLinearLayoutManager.scrollToPositionWithOffset(i, 5);
        }
    }

    public final void s() {
        MaterialCardView root;
        AppCompatImageView appCompatImageView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator listener;
        MaterialCardView root2;
        MaterialCardView root3;
        a aVar = new a();
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        AppCompatImageView appCompatImageView2 = null;
        AppCompatImageView appCompatImageView3 = (readingTimeBinding == null || (root3 = readingTimeBinding.getRoot()) == null) ? null : (AppCompatImageView) root3.findViewById(ir.mservices.mybook.R.id.imgDeskSync);
        if (appCompatImageView3 != null) {
            appCompatImageView3.setVisibility(0);
        }
        LayoutReadingTimeBinding readingTimeBinding2 = this.a.getReadingTimeBinding();
        if (readingTimeBinding2 != null && (root2 = readingTimeBinding2.getRoot()) != null) {
            appCompatImageView2 = (AppCompatImageView) root2.findViewById(ir.mservices.mybook.R.id.imgDeskSync);
        }
        if (appCompatImageView2 != null) {
            appCompatImageView2.setAlpha(0.0f);
        }
        LayoutReadingTimeBinding readingTimeBinding3 = this.a.getReadingTimeBinding();
        if (readingTimeBinding3 == null || (root = readingTimeBinding3.getRoot()) == null || (appCompatImageView = (AppCompatImageView) root.findViewById(ir.mservices.mybook.R.id.imgDeskSync)) == null || (viewPropertyAnimatorAnimate = appCompatImageView.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(500L)) == null || (viewPropertyAnimatorAlpha = duration.alpha(1.0f)) == null || (listener = viewPropertyAnimatorAlpha.setListener(new hp2(aVar))) == null) {
            return;
        }
        listener.start();
    }

    public final void t() {
        MaterialCardView root;
        AppCompatImageView appCompatImageView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator listener;
        MaterialCardView root2;
        b bVar = new b();
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        AppCompatImageView appCompatImageView2 = (readingTimeBinding == null || (root2 = readingTimeBinding.getRoot()) == null) ? null : (AppCompatImageView) root2.findViewById(ir.mservices.mybook.R.id.imgDeskSync);
        if (appCompatImageView2 != null) {
            appCompatImageView2.setAlpha(1.0f);
        }
        LayoutReadingTimeBinding readingTimeBinding2 = this.a.getReadingTimeBinding();
        if (readingTimeBinding2 == null || (root = readingTimeBinding2.getRoot()) == null || (appCompatImageView = (AppCompatImageView) root.findViewById(ir.mservices.mybook.R.id.imgDeskSync)) == null || (viewPropertyAnimatorAnimate = appCompatImageView.animate()) == null || (duration = viewPropertyAnimatorAnimate.setDuration(500L)) == null || (viewPropertyAnimatorAlpha = duration.alpha(0.0f)) == null || (listener = viewPropertyAnimatorAlpha.setListener(new ip2(bVar))) == null) {
            return;
        }
        listener.start();
    }

    public final void u() {
        MaterialCardView root;
        ShimmerFrameLayout shimmerFrameLayout;
        MaterialCardView root2;
        ShimmerFrameLayout shimmerFrameLayout2;
        nk0 nk0Var = this.j;
        if (nk0Var != null) {
            nk0Var.h = false;
        }
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        if (readingTimeBinding != null && (root2 = readingTimeBinding.getRoot()) != null && (shimmerFrameLayout2 = (ShimmerFrameLayout) root2.findViewById(ir.mservices.mybook.R.id.deskShimmerContainer)) != null) {
            shimmerFrameLayout2.e();
        }
        LayoutReadingTimeBinding readingTimeBinding2 = this.a.getReadingTimeBinding();
        if (readingTimeBinding2 == null || (root = readingTimeBinding2.getRoot()) == null || (shimmerFrameLayout = (ShimmerFrameLayout) root.findViewById(ir.mservices.mybook.R.id.deskShimmerContainer)) == null) {
            return;
        }
        shimmerFrameLayout.a();
    }

    public final void v() {
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        if (readingTimeBinding != null) {
            this.f.d(readingTimeBinding, this.a.getParentActivity());
        }
        this.f.f(this.d, this.a.getParentActivity());
        this.f.e(this.e, this.a.getParentActivity());
    }

    public final void w() {
        MaterialCardView root;
        g(true);
        LayoutReadingTimeBinding readingTimeBinding = this.a.getReadingTimeBinding();
        AppCompatTextView appCompatTextView = (readingTimeBinding == null || (root = readingTimeBinding.getRoot()) == null) ? null : (AppCompatTextView) root.findViewById(ir.mservices.mybook.R.id.txtDeskBooksNumber);
        if (appCompatTextView == null) {
            return;
        }
        appCompatTextView.setText('(' + zp3.i(this.b.c()) + ')');
    }
}
