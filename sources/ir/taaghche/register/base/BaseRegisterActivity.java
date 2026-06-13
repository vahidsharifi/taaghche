package ir.taaghche.register.base;

import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.ActivityNavigator;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.at2;
import defpackage.fi3;
import defpackage.fk;
import defpackage.fp1;
import defpackage.kb;
import defpackage.mc;
import defpackage.ot2;
import defpackage.pi;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.t81;
import defpackage.w31;
import defpackage.wv2;
import defpackage.x10;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.BaseActivity;
import ir.taaghche.register.RegisterActivityViewModel;
import ir.taaghche.register.databinding.ActivityRegisterBinding;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRegisterActivity extends BaseActivity {
    public static final /* synthetic */ int q = 0;
    public ot2 j;
    public final fi3 k;
    public final fi3 l;
    public final ViewModelLazy m;
    public ActivityRegisterBinding n;
    public fk o;
    public boolean p;

    public static final class a extends fp1 implements w31<NavController> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final NavController invoke() {
            return ((NavHostFragment) BaseRegisterActivity.this.k.getValue()).getNavController();
        }
    }

    public static final class b extends fp1 implements w31<NavHostFragment> {
        public b() {
            super(0);
        }

        @Override // defpackage.w31
        public final NavHostFragment invoke() {
            Fragment fragmentFindFragmentById = BaseRegisterActivity.this.getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);
            kb.d(fragmentFindFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
            return (NavHostFragment) fragmentFindFragmentById;
        }
    }

    public static final class c extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // defpackage.w31
        public final ViewModelProvider.Factory invoke() {
            ViewModelProvider.Factory defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
            kb.e(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public static final class d extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // defpackage.w31
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.a.getViewModelStore();
            kb.e(viewModelStore, "viewModelStore");
            return viewModelStore;
        }
    }

    public static final class e extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
            super(0);
            this.a = componentActivity;
        }

        @Override // defpackage.w31
        public final CreationExtras invoke() {
            CreationExtras defaultViewModelCreationExtras = this.a.getDefaultViewModelCreationExtras();
            kb.e(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    public BaseRegisterActivity() {
        new LinkedHashMap();
        this.k = (fi3) t81.o(new b());
        this.l = (fi3) t81.o(new a());
        this.m = new ViewModelLazy(at2.a(RegisterActivityViewModel.class), new d(this), new c(this), new e(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ir.taaghche.generics.base.BaseActivity
    public final pi H() {
        return (RegisterActivityViewModel) this.m.getValue();
    }

    public abstract void M();

    public final ActivityRegisterBinding N() {
        ActivityRegisterBinding activityRegisterBinding = this.n;
        if (activityRegisterBinding != null) {
            return activityRegisterBinding;
        }
        kb.m("binding");
        throw null;
    }

    public final ot2 O() {
        ot2 ot2Var = this.j;
        if (ot2Var != null) {
            return ot2Var;
        }
        kb.m("registerProvider");
        throw null;
    }

    public final void P() {
        fk fkVar = this.o;
        if (fkVar != null) {
            fkVar.X0(this);
        }
    }

    public final void Q() {
        N().actionBar.setElevation(qk2.c(0.0f, this));
        N().actionBar.setBackgroundColor(0);
        View view = N().bottomLine;
        kb.e(view, "binding.bottomLine");
        view.setVisibility(8);
    }

    public final void R() {
        mc mcVarB = qk3.b();
        N().actionBar.setElevation(qk2.c(4.0f, this));
        N().actionBar.setBackgroundColor(mcVarB.S1(this));
        N().bottomLine.setBackgroundColor(mcVarB.u0(this));
        View view = N().bottomLine;
        kb.e(view, "binding.bottomLine");
        view.setVisibility(0);
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        if (wv2.l()) {
            O().b();
        } else {
            O().d();
        }
        O().c();
        ActivityNavigator.applyPopAnimationsToPendingTransition(this);
    }

    @Override // ir.taaghche.generics.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_register);
        kb.e(contentView, "setContentView(this, R.layout.activity_register)");
        this.n = (ActivityRegisterBinding) contentView;
        M();
        NavGraph navGraphInflate = ((NavController) this.l.getValue()).getNavInflater().inflate(R.navigation.nav_graph);
        navGraphInflate.setStartDestination(this.p ? R.id.changePasswordFragment : R.id.loginFragment);
        ((NavController) this.l.getValue()).setGraph(navGraphInflate, getIntent().getExtras());
        N().back.setContentDescription(getResources().getString(R.string.return_back));
        N().back.setOnClickListener(new x10(this, 9));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        L(mcVarB);
    }
}
