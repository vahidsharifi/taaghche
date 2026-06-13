package defpackage;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.res.Configuration;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dk;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.BottomSheetChooseAvatarContentViewBinding;
import ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel;
import ir.mservices.presentation.recyclerview.layoutmanager.BaseGrideLayoutManager;
import ir.mservices.presentation.shimmer.ShimmerFrameLayout;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n20 extends ra1 implements dk.a, View.OnClickListener, ChooseProfileAvatarViewModel.a {
    public static final /* synthetic */ int p = 0;
    public pk2 i;
    public g60 j;
    public BottomSheetChooseAvatarContentViewBinding k;
    public p20 n;
    public Map<Integer, View> o = new LinkedHashMap();
    public final ArrayList<gh> l = new ArrayList<>();
    public final bq1 m = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(ChooseProfileAvatarViewModel.class), new b(this), new c(this), new d(this));

    @ie0(c = "ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarBottomSheet$onCreateContentView$1", f = "ChooseProfileAvatarBottomSheet.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements y31<x90<? super jq3>, Object> {
        public a(x90<? super a> x90Var) {
            super(1, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(x90<?> x90Var) {
            return n20.this.new a(x90Var);
        }

        @Override // defpackage.y31
        public final Object invoke(x90<? super jq3> x90Var) throws Throwable {
            a aVar = (a) create(x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            n20 n20Var = n20.this;
            int i = n20.p;
            n20Var.B2().a(n20.this);
            return jq3.a;
        }
    }

    public static final class b extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.a.requireActivity().getViewModelStore();
            kb.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    public static final class c extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.a.requireActivity().getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public static final class d extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.a.requireActivity().getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public final ChooseProfileAvatarViewModel B2() {
        return (ChooseProfileAvatarViewModel) this.m.getValue();
    }

    public final void C2() {
        int i;
        if (!this.l.isEmpty()) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kb.e(fragmentActivityRequireActivity, "requireActivity()");
            int i2 = fragmentActivityRequireActivity.getSharedPreferences("ir.mservices.mybook.dialogfragments.profileavatar.STORAGE", 0).getInt("ErrorDialogDisplay", -1);
            this.n = new p20(this);
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            kb.e(fragmentActivityRequireActivity2, "requireActivity()");
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            kb.e(fragmentActivityRequireActivity3, "requireActivity()");
            if (fragmentActivityRequireActivity3.getResources().getConfiguration().orientation != 2) {
                FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
                kb.e(fragmentActivityRequireActivity4, "requireActivity()");
                i = !fragmentActivityRequireActivity4.getResources().getBoolean(R.bool.isTablet) ? 3 : 4;
            } else {
                FragmentActivity fragmentActivityRequireActivity5 = requireActivity();
                kb.e(fragmentActivityRequireActivity5, "requireActivity()");
                i = !fragmentActivityRequireActivity5.getResources().getBoolean(R.bool.isTablet) ? 5 : 7;
            }
            BaseGrideLayoutManager baseGrideLayoutManager = new BaseGrideLayoutManager(fragmentActivityRequireActivity2, i);
            p20 p20Var = this.n;
            if (p20Var != null) {
                BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding = this.k;
                if (bottomSheetChooseAvatarContentViewBinding == null) {
                    kb.m("contentViewBinding");
                    throw null;
                }
                RecyclerView recyclerView = (RecyclerView) bottomSheetChooseAvatarContentViewBinding.getRoot().findViewById(R.id.rvProfileAvatars);
                kb.e(recyclerView, "contentViewBinding.root.rvProfileAvatars");
                recyclerView.setLayoutManager(baseGrideLayoutManager);
                recyclerView.setItemViewCacheSize(30);
                recyclerView.setHasFixedSize(true);
                recyclerView.setAdapter(p20Var);
            }
            p20 p20Var2 = this.n;
            if (p20Var2 != null) {
                p20Var2.c = i2;
            }
            if (p20Var2 != null) {
                p20Var2.p(this.l);
            }
            BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding2 = this.k;
            if (bottomSheetChooseAvatarContentViewBinding2 != null) {
                bottomSheetChooseAvatarContentViewBinding2.btnChooseAvatar.setEnabled(false);
            } else {
                kb.m("contentViewBinding");
                throw null;
            }
        }
    }

    @Override // ir.mservices.mybook.dialogfragments.profileavatar.ChooseProfileAvatarViewModel.a
    public final void d2(ArrayList<gh> arrayList) {
        this.l.clear();
        this.l.addAll(arrayList);
        BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding = this.k;
        if (bottomSheetChooseAvatarContentViewBinding == null) {
            kb.m("contentViewBinding");
            throw null;
        }
        bottomSheetChooseAvatarContentViewBinding.btnChooseAvatar.setOnClickListener(this);
        BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding2 = this.k;
        if (bottomSheetChooseAvatarContentViewBinding2 == null) {
            kb.m("contentViewBinding");
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) bottomSheetChooseAvatarContentViewBinding2.getRoot().findViewById(R.id.avatarShimmerContainer);
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.e();
        }
        BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding3 = this.k;
        if (bottomSheetChooseAvatarContentViewBinding3 == null) {
            kb.m("contentViewBinding");
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout2 = (ShimmerFrameLayout) bottomSheetChooseAvatarContentViewBinding3.getRoot().findViewById(R.id.avatarShimmerContainer);
        if (shimmerFrameLayout2 != null) {
            shimmerFrameLayout2.a();
        }
        C2();
        pk2 pk2Var = this.i;
        if (pk2Var == null) {
            kb.m("prefs");
            throw null;
        }
        pk2Var.a.edit().putInt("PrefsAvatarsListSizeKey", arrayList.size()).apply();
    }

    @Override // dk.a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void i1(int i, View view) {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.e(fragmentActivityRequireActivity, "requireActivity()");
        int i2 = fragmentActivityRequireActivity.getSharedPreferences("ir.mservices.mybook.dialogfragments.profileavatar.STORAGE", 0).getInt("ErrorDialogDisplay", -1);
        p20 p20Var = this.n;
        if (p20Var != null) {
            p20Var.c = i;
        }
        if (p20Var != null) {
            p20Var.notifyDataSetChanged();
        }
        if (i2 == i) {
            BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding = this.k;
            if (bottomSheetChooseAvatarContentViewBinding == null) {
                kb.m("contentViewBinding");
                throw null;
            }
            if (bottomSheetChooseAvatarContentViewBinding.btnChooseAvatar.isEnabled()) {
                BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding2 = this.k;
                if (bottomSheetChooseAvatarContentViewBinding2 != null) {
                    bottomSheetChooseAvatarContentViewBinding2.btnChooseAvatar.b(false);
                    return;
                } else {
                    kb.m("contentViewBinding");
                    throw null;
                }
            }
        }
        if (i2 != i) {
            BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding3 = this.k;
            if (bottomSheetChooseAvatarContentViewBinding3 == null) {
                kb.m("contentViewBinding");
                throw null;
            }
            if (bottomSheetChooseAvatarContentViewBinding3.btnChooseAvatar.isEnabled()) {
                return;
            }
            BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding4 = this.k;
            if (bottomSheetChooseAvatarContentViewBinding4 != null) {
                bottomSheetChooseAvatarContentViewBinding4.btnChooseAvatar.b(true);
            } else {
                kb.m("contentViewBinding");
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onClick(android.view.View r8) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n20.onClick(android.view.View):void");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        C2();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        ChooseProfileAvatarViewModel chooseProfileAvatarViewModelB2 = B2();
        gp1 gp1Var = chooseProfileAvatarViewModelB2.h;
        if (gp1Var != null) {
            vl0.a(gp1Var);
        }
        gp1 gp1Var2 = chooseProfileAvatarViewModelB2.i;
        if (gp1Var2 != null) {
            vl0.a(gp1Var2);
        }
        super.onDestroy();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.o.clear();
    }

    @Override // defpackage.r42
    public final String v2() {
        String string = getString(R.string.choose_your_avatar);
        kb.e(string, "getString(R.string.choose_your_avatar)");
        return string;
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        kb.f(layoutInflater, "inflater");
        BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBindingInflate = BottomSheetChooseAvatarContentViewBinding.inflate(layoutInflater);
        kb.e(bottomSheetChooseAvatarContentViewBindingInflate, "inflate(inflater)");
        this.k = bottomSheetChooseAvatarContentViewBindingInflate;
        this.l.clear();
        ArrayList<gh> arrayList = this.l;
        pk2 pk2Var = this.i;
        if (pk2Var == null) {
            kb.m("prefs");
            throw null;
        }
        int i = pk2Var.a.getInt("PrefsAvatarsListSizeKey", 6);
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            arrayList2.add(new gh(-1, "ShimmerName", ""));
        }
        arrayList.addAll(arrayList2);
        C2();
        BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding = this.k;
        if (bottomSheetChooseAvatarContentViewBinding == null) {
            kb.m("contentViewBinding");
            throw null;
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) bottomSheetChooseAvatarContentViewBinding.getRoot().findViewById(R.id.avatarShimmerContainer);
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.d();
        }
        a aVar = new a(null);
        fi0 fi0Var = ql0.a;
        m80.f(ic.b(lz1.a), null, 0, new gj0(1000L, aVar, null), 3);
        BottomSheetChooseAvatarContentViewBinding bottomSheetChooseAvatarContentViewBinding2 = this.k;
        if (bottomSheetChooseAvatarContentViewBinding2 == null) {
            kb.m("contentViewBinding");
            throw null;
        }
        ConstraintLayout root = bottomSheetChooseAvatarContentViewBinding2.getRoot();
        kb.e(root, "contentViewBinding.root");
        return root;
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        kb.f(mcVar, "appTheme");
        if (Build.VERSION.SDK_INT >= 21) {
            Dialog dialog = getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            if (window == null) {
                return;
            }
            window.setNavigationBarColor(mcVar.Q0(getActivity()));
        }
    }
}
