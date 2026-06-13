package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.kb;
import defpackage.t81;
import defpackage.un1;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentViewModelLazyKt {

    public static final class a extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
            super(0);
            this.a = fragment;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.a.getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            kb.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$2, reason: invalid class name */
    public static final class AnonymousClass2 extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$3, reason: invalid class name */
    public static final class AnonymousClass3 extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$4, reason: invalid class name */
    public static final class AnonymousClass4 extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_activityViewModels.requireActivity().getViewModelStore();
            kb.e(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$5, reason: invalid class name */
    public static final class AnonymousClass5 extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ w31<CreationExtras> $extrasProducer;
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass5(w31<? extends CreationExtras> w31Var, Fragment fragment) {
            super(0);
            this.$extrasProducer = w31Var;
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            w31<CreationExtras> w31Var = this.$extrasProducer;
            if (w31Var != null && (creationExtrasInvoke = w31Var.invoke()) != null) {
                return creationExtrasInvoke;
            }
            CreationExtras defaultViewModelCreationExtras = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$activityViewModels$6, reason: invalid class name */
    public static final class AnonymousClass6 extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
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
            CreationExtras defaultViewModelCreationExtras = this.a.getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "defaultViewModelCreationExtras");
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
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$1, reason: invalid class name and case insensitive filesystem */
    public static final class C02211 extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02211(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$2, reason: invalid class name and case insensitive filesystem */
    public static final class C02222 extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02222(bq1<? extends ViewModelStoreOwner> bq1Var) {
            super(0);
            this.$owner$delegate = bq1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m13viewModels$lambda0(this.$owner$delegate).getViewModelStore();
            kb.e(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$3, reason: invalid class name and case insensitive filesystem */
    public static final class C02233 extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ bq1<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02233(bq1<? extends ViewModelStoreOwner> bq1Var) {
            super(0);
            this.$owner$delegate = bq1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final CreationExtras invoke() {
            ViewModelStoreOwner viewModelStoreOwnerM13viewModels$lambda0 = FragmentViewModelLazyKt.m13viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM13viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM13viewModels$lambda0 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$4, reason: invalid class name and case insensitive filesystem */
    public static final class C02244 extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ bq1<ViewModelStoreOwner> $owner$delegate;
        public final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02244(Fragment fragment, bq1<? extends ViewModelStoreOwner> bq1Var) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = bq1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM13viewModels$lambda0 = FragmentViewModelLazyKt.m13viewModels$lambda0(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM13viewModels$lambda0 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM13viewModels$lambda0 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.$this_viewModels.getDefaultViewModelProviderFactory();
            }
            kb.e(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$5, reason: invalid class name and case insensitive filesystem */
    public static final class C02255 extends fp1 implements w31<Fragment> {
        public final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02255(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$6, reason: invalid class name and case insensitive filesystem */
    public static final class C02266 extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ bq1<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C02266(bq1<? extends ViewModelStoreOwner> bq1Var) {
            super(0);
            this.$owner$delegate = bq1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = FragmentViewModelLazyKt.m14viewModels$lambda1(this.$owner$delegate).getViewModelStore();
            kb.e(viewModelStore, "owner.viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$7, reason: invalid class name */
    public static final class AnonymousClass7 extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ w31<CreationExtras> $extrasProducer;
        public final /* synthetic */ bq1<ViewModelStoreOwner> $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass7(w31<? extends CreationExtras> w31Var, bq1<? extends ViewModelStoreOwner> bq1Var) {
            super(0);
            this.$extrasProducer = w31Var;
            this.$owner$delegate = bq1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            w31<CreationExtras> w31Var = this.$extrasProducer;
            if (w31Var != null && (creationExtrasInvoke = w31Var.invoke()) != null) {
                return creationExtrasInvoke;
            }
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            CreationExtras defaultViewModelCreationExtras = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : null;
            return defaultViewModelCreationExtras == null ? CreationExtras.Empty.INSTANCE : defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$8, reason: invalid class name */
    public static final class AnonymousClass8 extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ bq1<ViewModelStoreOwner> $owner$delegate;
        public final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass8(Fragment fragment, bq1<? extends ViewModelStoreOwner> bq1Var) {
            super(0);
            this.$this_viewModels = fragment;
            this.$owner$delegate = bq1Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory;
            ViewModelStoreOwner viewModelStoreOwnerM14viewModels$lambda1 = FragmentViewModelLazyKt.m14viewModels$lambda1(this.$owner$delegate);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM14viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM14viewModels$lambda1 : null;
            if (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                defaultViewModelProviderFactory = this.$this_viewModels.getDefaultViewModelProviderFactory();
            }
            kb.e(defaultViewModelProviderFactory, "(owner as? HasDefaultVie…tViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> activityViewModels(Fragment fragment, w31<? extends ViewModelProvider.Factory> w31Var) {
        kb.f(fragment, "<this>");
        kb.j();
        throw null;
    }

    public static /* synthetic */ bq1 activityViewModels$default(Fragment fragment, w31 w31Var, int i, Object obj) {
        kb.f(fragment, "<this>");
        kb.j();
        throw null;
    }

    @MainThread
    public static final /* synthetic */ bq1 createViewModelLazy(Fragment fragment, un1 un1Var, w31 w31Var, w31 w31Var2) {
        kb.f(fragment, "<this>");
        kb.f(un1Var, "viewModelClass");
        kb.f(w31Var, "storeProducer");
        return createViewModelLazy(fragment, un1Var, w31Var, new a(fragment), w31Var2);
    }

    public static /* synthetic */ bq1 createViewModelLazy$default(Fragment fragment, un1 un1Var, w31 w31Var, w31 w31Var2, int i, Object obj) {
        if ((i & 4) != 0) {
            w31Var2 = null;
        }
        return createViewModelLazy(fragment, un1Var, w31Var, w31Var2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> viewModels(Fragment fragment, w31<? extends ViewModelStoreOwner> w31Var, w31<? extends ViewModelProvider.Factory> w31Var2) {
        kb.f(fragment, "<this>");
        kb.f(w31Var, "ownerProducer");
        t81.p(new FragmentViewModelLazyKt$viewModels$owner$2(w31Var));
        kb.j();
        throw null;
    }

    public static /* synthetic */ bq1 viewModels$default(Fragment fragment, w31 w31Var, w31 w31Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            w31Var = new C02211(fragment);
        }
        kb.f(fragment, "<this>");
        kb.f(w31Var, "ownerProducer");
        t81.p(new FragmentViewModelLazyKt$viewModels$owner$2(w31Var));
        kb.j();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-0, reason: not valid java name */
    public static final ViewModelStoreOwner m13viewModels$lambda0(bq1<? extends ViewModelStoreOwner> bq1Var) {
        return bq1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: viewModels$lambda-1, reason: not valid java name */
    public static final ViewModelStoreOwner m14viewModels$lambda1(bq1<? extends ViewModelStoreOwner> bq1Var) {
        return bq1Var.getValue();
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> activityViewModels(Fragment fragment, w31<? extends CreationExtras> w31Var, w31<? extends ViewModelProvider.Factory> w31Var2) {
        kb.f(fragment, "<this>");
        kb.j();
        throw null;
    }

    @MainThread
    public static final <VM extends ViewModel> bq1<VM> createViewModelLazy(Fragment fragment, un1<VM> un1Var, w31<? extends ViewModelStore> w31Var, w31<? extends CreationExtras> w31Var2, w31<? extends ViewModelProvider.Factory> w31Var3) {
        kb.f(fragment, "<this>");
        kb.f(un1Var, "viewModelClass");
        kb.f(w31Var, "storeProducer");
        kb.f(w31Var2, "extrasProducer");
        if (w31Var3 == null) {
            w31Var3 = new c(fragment);
        }
        return new ViewModelLazy(un1Var, w31Var, w31Var3, w31Var2);
    }

    public static /* synthetic */ bq1 createViewModelLazy$default(Fragment fragment, un1 un1Var, w31 w31Var, w31 w31Var2, w31 w31Var3, int i, Object obj) {
        if ((i & 4) != 0) {
            w31Var2 = new b(fragment);
        }
        if ((i & 8) != 0) {
            w31Var3 = null;
        }
        return createViewModelLazy(fragment, un1Var, w31Var, w31Var2, w31Var3);
    }

    public static /* synthetic */ bq1 activityViewModels$default(Fragment fragment, w31 w31Var, w31 w31Var2, int i, Object obj) {
        kb.f(fragment, "<this>");
        kb.j();
        throw null;
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> viewModels(Fragment fragment, w31<? extends ViewModelStoreOwner> w31Var, w31<? extends CreationExtras> w31Var2, w31<? extends ViewModelProvider.Factory> w31Var3) {
        kb.f(fragment, "<this>");
        kb.f(w31Var, "ownerProducer");
        t81.p(new FragmentViewModelLazyKt$viewModels$owner$4(w31Var));
        kb.j();
        throw null;
    }

    public static /* synthetic */ bq1 viewModels$default(Fragment fragment, w31 w31Var, w31 w31Var2, w31 w31Var3, int i, Object obj) {
        if ((i & 1) != 0) {
            w31Var = new C02255(fragment);
        }
        kb.f(fragment, "<this>");
        kb.f(w31Var, "ownerProducer");
        t81.p(new FragmentViewModelLazyKt$viewModels$owner$4(w31Var));
        kb.j();
        throw null;
    }
}
