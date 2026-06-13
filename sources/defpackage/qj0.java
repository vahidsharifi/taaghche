package defpackage;

import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.DialogDeskDeleteConfirmBinding;
import ir.mservices.mybook.readingtime.viewmodel.ReadingDeskViewModel;
import ir.mservices.presentation.BookCoverImageView;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qj0 extends ya1 {
    public static final /* synthetic */ int m = 0;
    public final jp g;
    public final oj0 h;
    public sj0 i;
    public final bq1 j;
    public DialogDeskDeleteConfirmBinding k;
    public Map<Integer, View> l;

    public static final class a extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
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

    public static final class b extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Fragment fragment) {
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

    public static final class c extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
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

    public qj0(jp jpVar, oj0 oj0Var) {
        kb.f(jpVar, "book");
        kb.f(oj0Var, "bookActionsCallback");
        this.l = new LinkedHashMap();
        this.g = jpVar;
        this.h = oj0Var;
        this.j = FragmentViewModelLazyKt.createViewModelLazy(this, at2.a(ReadingDeskViewModel.class), new a(this), new b(this), new c(this));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        dismissAllowingStateLoss();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gq2, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.l.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map<java.lang.Integer, android.view.View>] */
    @Override // defpackage.gq2
    public final void u2() {
        this.l.clear();
    }

    @Override // defpackage.gq2
    public final View v2() {
        DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBindingInflate = DialogDeskDeleteConfirmBinding.inflate(getLayoutInflater());
        kb.e(dialogDeskDeleteConfirmBindingInflate, "inflate(layoutInflater)");
        this.k = dialogDeskDeleteConfirmBindingInflate;
        if (this.g.isAudioBook()) {
            DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBinding = this.k;
            if (dialogDeskDeleteConfirmBinding == null) {
                kb.m("binding");
                throw null;
            }
            ((BookCoverImageView) dialogDeskDeleteConfirmBinding.getRoot().findViewById(R.id.imgDeskDialogBookCover)).setAudioBookCover(true);
        }
        DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBinding2 = this.k;
        if (dialogDeskDeleteConfirmBinding2 == null) {
            kb.m("binding");
            throw null;
        }
        ((BookCoverImageView) dialogDeskDeleteConfirmBinding2.getRoot().findViewById(R.id.imgDeskDialogBookCover)).y(((ReadingDeskViewModel) this.j.getValue()).h.b(this.g.isAudioBook(), this.g.getId(), this.g.getCoverUri()), false);
        DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBinding3 = this.k;
        if (dialogDeskDeleteConfirmBinding3 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) dialogDeskDeleteConfirmBinding3.getRoot().findViewById(R.id.txtCancelDeskDialog)).setOnClickListener(new i20(this, 7));
        DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBinding4 = this.k;
        if (dialogDeskDeleteConfirmBinding4 == null) {
            kb.m("binding");
            throw null;
        }
        ((AppCompatTextView) dialogDeskDeleteConfirmBinding4.getRoot().findViewById(R.id.txtConfirmDeskDialog)).setOnClickListener(new kz0(this, 8));
        DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBinding5 = this.k;
        if (dialogDeskDeleteConfirmBinding5 == null) {
            kb.m("binding");
            throw null;
        }
        FrameLayout root = dialogDeskDeleteConfirmBinding5.getRoot();
        kb.e(root, "binding.root");
        return root;
    }

    @Override // defpackage.gq2
    public final void w2(mc mcVar) {
        sj0 sj0Var = this.i;
        if (sj0Var == null) {
            kb.m("themeSyncer");
            throw null;
        }
        DialogDeskDeleteConfirmBinding dialogDeskDeleteConfirmBinding = this.k;
        if (dialogDeskDeleteConfirmBinding == null) {
            kb.m("binding");
            throw null;
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        kb.e(fragmentActivityRequireActivity, "requireActivity()");
        sj0Var.d(dialogDeskDeleteConfirmBinding, fragmentActivityRequireActivity);
    }
}
