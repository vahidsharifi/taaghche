package androidx.activity;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.bq1;
import defpackage.fp1;
import defpackage.kb;
import defpackage.w31;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityViewModelLazyKt {

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$1, reason: invalid class name */
    public static final class AnonymousClass1 extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_viewModels.getViewModelStore();
            kb.e(viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$2, reason: invalid class name */
    public static final class AnonymousClass2 extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.$this_viewModels.getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$3, reason: invalid class name */
    public static final class AnonymousClass3 extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.$this_viewModels.getViewModelStore();
            kb.e(viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ActivityViewModelLazyKt$viewModels$4, reason: invalid class name */
    public static final class AnonymousClass4 extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ w31<CreationExtras> $extrasProducer;
        public final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(w31<? extends CreationExtras> w31Var, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = w31Var;
            this.$this_viewModels = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras creationExtrasInvoke;
            w31<CreationExtras> w31Var = this.$extrasProducer;
            if (w31Var != null && (creationExtrasInvoke = w31Var.invoke()) != null) {
                return creationExtrasInvoke;
            }
            CreationExtras defaultViewModelCreationExtras = this.$this_viewModels.getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> viewModels(ComponentActivity componentActivity, w31<? extends ViewModelProvider.Factory> w31Var) {
        kb.f(componentActivity, "<this>");
        if (w31Var == null) {
            new ActivityViewModelLazyKt$viewModels$factoryPromise$1(componentActivity);
        }
        kb.j();
        throw null;
    }

    public static /* synthetic */ bq1 viewModels$default(ComponentActivity componentActivity, w31 w31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            w31Var = null;
        }
        kb.f(componentActivity, "<this>");
        if (w31Var == null) {
            new ActivityViewModelLazyKt$viewModels$factoryPromise$1(componentActivity);
        }
        kb.j();
        throw null;
    }

    @MainThread
    public static final /* synthetic */ <VM extends ViewModel> bq1<VM> viewModels(ComponentActivity componentActivity, w31<? extends CreationExtras> w31Var, w31<? extends ViewModelProvider.Factory> w31Var2) {
        kb.f(componentActivity, "<this>");
        if (w31Var2 == null) {
            new ActivityViewModelLazyKt$viewModels$factoryPromise$2(componentActivity);
        }
        kb.j();
        throw null;
    }

    public static /* synthetic */ bq1 viewModels$default(ComponentActivity componentActivity, w31 w31Var, w31 w31Var2, int i, Object obj) {
        if ((i & 2) != 0) {
            w31Var2 = null;
        }
        kb.f(componentActivity, "<this>");
        if (w31Var2 == null) {
            new ActivityViewModelLazyKt$viewModels$factoryPromise$2(componentActivity);
        }
        kb.j();
        throw null;
    }
}
