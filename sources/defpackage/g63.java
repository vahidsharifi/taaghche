package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.g63;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.DialogFragmentSelectInterestBinding;
import ir.mservices.mybook.selectgenre.SelectGenreDialogFragment$configureData$3$1;
import ir.mservices.mybook.selectgenre.SelectGenreViewModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g63 extends gd1 {
    public static final /* synthetic */ int y = 0;
    public rt0 h;
    public final bq1 i;
    public y51 j;
    public DialogFragmentSelectInterestBinding k;
    public d63 l;
    public SelectGenreDialogFragment$configureData$3$1 m;
    public m70 n;
    public boolean o;
    public boolean p;
    public a q;
    public final n70 r;
    public Map<Integer, View> s = new LinkedHashMap();
    public String g = "STATE_INTRO";

    public interface a {
        void a();
    }

    public static final class b extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.a;
        }
    }

    public static final class c extends fp1 implements w31<ViewModelStoreOwner> {
        public final /* synthetic */ w31 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(w31 w31Var) {
            super(0);
            this.a = w31Var;
        }

        @Override // defpackage.w31
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.a.invoke();
        }
    }

    public static final class d extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(bq1 bq1Var) {
            super(0);
            this.a = bq1Var;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m14viewModels$lambda1(this.a).getViewModelStore();
            kb.e(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    public static final class e extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(bq1 bq1Var) {
            super(0);
            this.a = bq1Var;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.a);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    public static final class f extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;
        public final /* synthetic */ bq1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment, bq1 bq1Var) {
            super(0);
            this.a = fragment;
            this.b = bq1Var;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.b);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
            }
            kb.e(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public g63() {
        bq1 bq1VarP = t81.p(new c(new b(this)));
        this.i = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(SelectGenreViewModel.class), new d(bq1VarP), new e(bq1VarP), new f(this, bq1VarP));
        this.n = new m70();
        this.o = true;
        this.r = new n70();
    }

    public final void A2() {
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = this.k;
        if (dialogFragmentSelectInterestBinding == null) {
            kb.m("binding");
            throw null;
        }
        while (dialogFragmentSelectInterestBinding.recyclerView.getItemDecorationCount() > 0) {
            dialogFragmentSelectInterestBinding.recyclerView.removeItemDecorationAt(0);
        }
    }

    public final void B2(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("STATE_BUNDLE", str);
        setArguments(bundle);
    }

    public final void C2() {
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = this.k;
        if (dialogFragmentSelectInterestBinding == null) {
            kb.m("binding");
            throw null;
        }
        dialogFragmentSelectInterestBinding.recyclerView.setVisibility(8);
        dialogFragmentSelectInterestBinding.registerInterestRoot.setVisibility(8);
        dialogFragmentSelectInterestBinding.progressbar.setVisibility(8);
        dialogFragmentSelectInterestBinding.empty.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = this.k;
        if (dialogFragmentSelectInterestBinding == null) {
            kb.m("binding");
            throw null;
        }
        SelectGenreDialogFragment$configureData$3$1 selectGenreDialogFragment$configureData$3$1 = this.m;
        if (selectGenreDialogFragment$configureData$3$1 == null) {
            kb.m("manager");
            throw null;
        }
        FragmentActivity fragmentActivity = this.a;
        kb.e(fragmentActivity, "activity");
        int dimensionPixelSize = fragmentActivity.getResources().getDimensionPixelSize(R.dimen.select_small_padding);
        int dimensionPixelSize2 = fragmentActivity.getResources().getDimensionPixelSize(R.dimen.select_large_padding);
        int iC = qk2.c(120.0f, fragmentActivity);
        qk2.c(40.0f, fragmentActivity);
        int iJ = qk2.j(fragmentActivity);
        if (iJ > qk2.i(fragmentActivity)) {
            iC = qk2.c(140.0f, fragmentActivity);
        }
        selectGenreDialogFragment$configureData$3$1.setSpanCount(iJ / ((iC + dimensionPixelSize2) + dimensionPixelSize));
        A2();
        RecyclerView recyclerView = dialogFragmentSelectInterestBinding.recyclerView;
        FragmentActivity fragmentActivity2 = this.a;
        kb.e(fragmentActivity2, "activity");
        SelectGenreDialogFragment$configureData$3$1 selectGenreDialogFragment$configureData$3$12 = this.m;
        if (selectGenreDialogFragment$configureData$3$12 == null) {
            kb.m("manager");
            throw null;
        }
        recyclerView.addItemDecoration(new e63(fragmentActivity2, selectGenreDialogFragment$configureData$3$12.getSpanCount()));
        d63 d63Var = this.l;
        if (d63Var == null) {
            kb.m("selectGenreAdapter");
            throw null;
        }
        d63Var.notifyDataSetChanged();
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding2 = this.k;
        if (dialogFragmentSelectInterestBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        if (!qk2.v(this.a)) {
            dialogFragmentSelectInterestBinding2.registerInterest.getLayoutParams().width = -1;
        } else {
            dialogFragmentSelectInterestBinding2.registerInterest.getLayoutParams().width = qk2.c(400.0f, this.a);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("STATE_BUNDLE", "STATE_INTRO");
            kb.e(string, "getString(STATE, STATE_INTRO)");
            this.g = string;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kb.e(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        if (this.o) {
            Window window = dialogOnCreateDialog.getWindow();
            WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
            if (attributes != null) {
                attributes.windowAnimations = R.style.DialogAnimationFade;
            }
            this.o = false;
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        kb.f(layoutInflater, "inflater");
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBindingInflate = DialogFragmentSelectInterestBinding.inflate(getLayoutInflater());
        kb.e(dialogFragmentSelectInterestBindingInflate, "inflate(layoutInflater)");
        this.k = dialogFragmentSelectInterestBindingInflate;
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = this.k;
        if (dialogFragmentSelectInterestBinding == null) {
            kb.m("binding");
            throw null;
        }
        dialogFragmentSelectInterestBinding.getRoot().setBackground(mcVarB.L(this.a));
        dialogFragmentSelectInterestBinding.frame.setBackground(mcVarB.L(this.a));
        dialogFragmentSelectInterestBinding.actionBar1.actionBarRightArrow.setColorFilter(mcVarB.J1(this.a));
        dialogFragmentSelectInterestBinding.actionBar1.actionBarTitle.setTextColor(mcVarB.A(this.a));
        dialogFragmentSelectInterestBinding.actionBar2.actionBarLeftClose.setColorFilter(mcVarB.J1(getContext()));
        dialogFragmentSelectInterestBinding.actionBar2.txtTitle.setTextColor(mcVarB.Q1(this.a));
        dialogFragmentSelectInterestBinding.actionBar2.txtSubTitle.setTextColor(mcVarB.S(this.a));
        dialogFragmentSelectInterestBinding.registerInterestRoot.setBackgroundColor(mcVarB.S1(this.a));
        dialogFragmentSelectInterestBinding.registerInterest.setBackground(mcVarB.X1(this.a));
        String str = this.g;
        int iHashCode = str.hashCode();
        if (iHashCode != 299222270) {
            if (iHashCode != 308631411) {
                if (iHashCode == 1816889275 && str.equals("STATE_PROFILE")) {
                    setCancelable(true);
                }
            } else if (str.equals("STATE_STORE")) {
                setCancelable(true);
            }
        } else if (str.equals("STATE_INTRO")) {
            setCancelable(false);
        }
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding2 = this.k;
        if (dialogFragmentSelectInterestBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ViewCompat.setElevation(dialogFragmentSelectInterestBinding2.actionBar1.actionBarRightArrow, 4.0f);
        dialogFragmentSelectInterestBinding2.registerInterest.setEnabled(false);
        dialogFragmentSelectInterestBinding2.actionBar1.getRoot().setVisibility(8);
        dialogFragmentSelectInterestBinding2.actionBar2.getRoot().setVisibility(0);
        dialogFragmentSelectInterestBinding2.actionBar2.txtTitle.setText(this.a.getString(R.string.my_favourite_subject_logout));
        String str2 = this.g;
        int iHashCode2 = str2.hashCode();
        if (iHashCode2 != 299222270) {
            if (iHashCode2 != 308631411) {
                if (iHashCode2 == 1816889275 && str2.equals("STATE_PROFILE")) {
                    dialogFragmentSelectInterestBinding2.registerInterest.setText(this.a.getString(R.string.register));
                    dialogFragmentSelectInterestBinding2.actionBar2.txtSubTitle.setVisibility(8);
                }
            } else if (str2.equals("STATE_STORE")) {
                dialogFragmentSelectInterestBinding2.registerInterest.setText(this.a.getString(R.string.register));
                dialogFragmentSelectInterestBinding2.actionBar2.txtSubTitle.setText(this.a.getString(R.string.my_favourite_description_logout));
                dialogFragmentSelectInterestBinding2.actionBar2.txtSubTitle.setVisibility(0);
            }
        } else if (str2.equals("STATE_INTRO")) {
            dialogFragmentSelectInterestBinding2.registerInterest.setText(this.a.getString(R.string.registerAndEnter));
            dialogFragmentSelectInterestBinding2.actionBar2.txtSubTitle.setText(this.a.getString(R.string.my_favourite_description_logout));
            dialogFragmentSelectInterestBinding2.actionBar2.txtSubTitle.setVisibility(0);
        }
        dialogFragmentSelectInterestBinding2.actionBar1.actionBarRightArrow.setOnClickListener(new sy(this, 9));
        dialogFragmentSelectInterestBinding2.actionBar2.actionBarLeftClose.setOnClickListener(new yy(this, 11));
        int i = 4;
        dialogFragmentSelectInterestBinding2.firstPageErrorRetryBtn.setOnClickListener(new xy(this, i));
        dialogFragmentSelectInterestBinding2.registerInterest.setOnClickListener(new uq1(this, i));
        if (this.h != null) {
            this.r.b(x2().b(qv1.class).a(new h63(this)));
        }
        if (this.h != null) {
            this.r.b(x2().b(z61.class).a(new i63(this)));
        }
        y2().c.observe(this, new bu0(new j63(this)));
        y2().e.observe(this, new bu0(new k63(this)));
        z2();
        DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding3 = this.k;
        if (dialogFragmentSelectInterestBinding3 != null) {
            return dialogFragmentSelectInterestBinding3.getRoot();
        }
        kb.m("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.n.dispose();
        this.r.a();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.s.clear();
    }

    @Override // defpackage.s42, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: f63
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    g63 g63Var = this.a;
                    int i2 = g63.y;
                    kb.f(g63Var, "this$0");
                    if (i != 4 || g63Var.q == null || !kb.a(g63Var.g, "STATE_INTRO")) {
                        return false;
                    }
                    g63.a aVar = g63Var.q;
                    if (aVar != null) {
                        aVar.a();
                        return true;
                    }
                    kb.m("onBackDelegate");
                    throw null;
                }
            });
        }
    }

    @Override // defpackage.s42
    public final CharSequence v2() {
        return "";
    }

    public final rt0 x2() {
        rt0 rt0Var = this.h;
        if (rt0Var != null) {
            return rt0Var;
        }
        kb.m("eventFlowBus");
        throw null;
    }

    public final SelectGenreViewModel y2() {
        return (SelectGenreViewModel) this.i.getValue();
    }

    public final void z2() {
        m70 m70Var = this.n;
        y2().getClass();
        ac3 ac3VarC = new sb3().c(c23.c);
        v13 v13VarA = v5.a();
        t80 t80Var = new t80(new sp2(this, 1), a51.d);
        try {
            ac3VarC.a(new vb3(t80Var, v13VarA));
            m70Var.a(t80Var);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            ic.m(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
