package defpackage;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.LayoutHeaderShortcutTagBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingTimeViewModel;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseLinearLayoutManager;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import ir.taaghche.player.ui.activity.AudioPlayerActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class db3 implements dk.a {
    public final mq2 a;
    public final bb3 b;
    public um1 c;
    public final ArrayList<ab3> d;

    public static final class a extends fp1 implements y31<y81, jq3> {
        public a() {
            super(1);
        }

        @Override // defpackage.y31
        public final jq3 invoke(y81 y81Var) {
            ArrayList<ab3> arrayList;
            y81 y81Var2 = y81Var;
            kb.f(y81Var2, "it");
            if (y81Var2.b && (arrayList = y81Var2.a) != null) {
                db3 db3Var = db3.this;
                db3Var.d.clear();
                db3Var.d.addAll(arrayList);
                Context context = db3Var.a.getContext();
                kb.e(context, "parentLayout.context");
                ArrayList<ab3> arrayList2 = db3Var.d;
                kb.f(arrayList2, "shortcuts");
                String string = "";
                context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putString("keyShortcutTags", "").apply();
                for (ab3 ab3Var : arrayList2) {
                    if (ab3Var.getTitle().length() > 0) {
                        StringBuilder sbA = p12.a(string);
                        sbA.append(ab3Var.getTitle());
                        sbA.append(';');
                        string = sbA.toString();
                    }
                }
                context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).edit().putString("keyShortcutTags", string).apply();
                db3Var.c();
                db3Var.a(db3Var.d);
            }
            return jq3.a;
        }
    }

    public db3(mq2 mq2Var) {
        kb.f(mq2Var, "parentLayout");
        this.a = mq2Var;
        this.b = new bb3(this);
        this.d = new ArrayList<>();
    }

    public final void a(ArrayList<ab3> arrayList) {
        ConstraintLayout root;
        RecyclerView recyclerView;
        Context context = this.a.getContext();
        kb.e(context, "parentLayout.context");
        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(context, 2, true, true);
        LayoutHeaderShortcutTagBinding shortcutBinding = this.a.getShortcutBinding();
        if (shortcutBinding != null && (root = shortcutBinding.getRoot()) != null && (recyclerView = (RecyclerView) root.findViewById(R.id.rvShortcutTags)) != null) {
            bb3 bb3Var = this.b;
            kb.f(bb3Var, "adapter");
            recyclerView.setLayoutManager(baseLinearLayoutManager);
            recyclerView.setItemViewCacheSize(30);
            recyclerView.setHasFixedSize(true);
            recyclerView.setAdapter(bb3Var);
        }
        this.b.p(arrayList);
    }

    public final void b() {
        ConstraintLayout root;
        ShimmerFrameLayout shimmerFrameLayout;
        d();
        qk3.a().observe(this.a.getParentActivity(), new yk1(this, 1));
        this.d.clear();
        ArrayList<ab3> arrayList = this.d;
        Context context = this.a.getContext();
        kb.e(context, "parentLayout.context");
        String string = context.getSharedPreferences(" ir.taaghche.readingtime.persistence.STORAGE", 0).getString("keyShortcutTags", "");
        List<String> listI = string != null ? eg3.I(string, new String[]{";"}) : null;
        ArrayList arrayList2 = new ArrayList();
        if (listI != null) {
            for (String str : listI) {
                if (str.length() > 0) {
                    arrayList2.add(new ab3(str, null));
                }
            }
        }
        arrayList.addAll(arrayList2);
        if (this.d.size() > 0) {
            c();
            a(this.d);
            return;
        }
        if (ma0.l(this.a.getContext())) {
            this.b.c = true;
            LayoutHeaderShortcutTagBinding shortcutBinding = this.a.getShortcutBinding();
            if (shortcutBinding != null && (root = shortcutBinding.getRoot()) != null && (shimmerFrameLayout = (ShimmerFrameLayout) root.findViewById(R.id.shortcutShimmerContainer)) != null) {
                shimmerFrameLayout.d();
            }
            d();
            ArrayList<ab3> arrayList3 = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                arrayList3.add(new ab3("shimmer", new pk0()));
            }
            a(arrayList3);
        }
    }

    public final void c() {
        ConstraintLayout root;
        ShimmerFrameLayout shimmerFrameLayout;
        ConstraintLayout root2;
        ShimmerFrameLayout shimmerFrameLayout2;
        this.b.c = false;
        LayoutHeaderShortcutTagBinding shortcutBinding = this.a.getShortcutBinding();
        if (shortcutBinding != null && (root2 = shortcutBinding.getRoot()) != null && (shimmerFrameLayout2 = (ShimmerFrameLayout) root2.findViewById(R.id.shortcutShimmerContainer)) != null) {
            shimmerFrameLayout2.e();
        }
        LayoutHeaderShortcutTagBinding shortcutBinding2 = this.a.getShortcutBinding();
        if (shortcutBinding2 == null || (root = shortcutBinding2.getRoot()) == null || (shimmerFrameLayout = (ShimmerFrameLayout) root.findViewById(R.id.shortcutShimmerContainer)) == null) {
            return;
        }
        shimmerFrameLayout.a();
    }

    public final void d() {
        rt0 rt0Var;
        ReadingTimeViewModel readingTimeViewModel = this.a.getReadingTimeViewModel();
        this.c = (readingTimeViewModel == null || (rt0Var = readingTimeViewModel.h) == null) ? null : rt0Var.b(y81.class).a(new a());
    }

    @Override // dk.a
    public final void i1(int i, View view) {
        if (!wv2.m()) {
            AudioPlayerActivity parentActivity = this.a.getParentActivity();
            kb.d(parentActivity, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
            ((MainActivity) parentActivity).U(null, this.a.getContext().getResources().getString(R.string.network_error), null, null);
        } else {
            if (this.b.c) {
                return;
            }
            ab3 ab3Var = this.d.get(i);
            kb.e(ab3Var, "shortcutItems[index]");
            pk0 destination = ab3Var.getDestination();
            if (destination != null) {
                AudioPlayerActivity parentActivity2 = this.a.getParentActivity();
                kb.d(parentActivity2, "null cannot be cast to non-null type ir.mservices.mybook.core.MainActivity");
                ((MainActivity) parentActivity2).l0(destination, view, false);
            }
        }
    }
}
