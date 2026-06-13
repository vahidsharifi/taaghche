package ir.mservices.mybook.splash;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import defpackage.at2;
import defpackage.fp1;
import defpackage.kb;
import defpackage.mc;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.rd3;
import defpackage.sd3;
import defpackage.td3;
import defpackage.w31;
import defpackage.wv2;
import defpackage.zx2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.slider.IntroSliderActivity;
import ir.mservices.mybook.splash.SplashActivity;
import ir.mservices.mybook.splash.SplashViewModel;
import ir.mservices.presentation.components.spinKit.SpinKitView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class SplashActivity extends Hilt_SplashActivity {
    public static final /* synthetic */ int f = 0;
    public Map<Integer, View> e = new LinkedHashMap();
    public final ViewModelLazy d = new ViewModelLazy(at2.a(SplashViewModel.class), new b(this), new a(this), new c(this));

    public static final class a extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ComponentActivity componentActivity) {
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

    public static final class b extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ComponentActivity componentActivity) {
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

    public static final class c extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ComponentActivity componentActivity) {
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

    @Override // ir.mservices.presentation.theme.ThemeActivity
    public final void G(mc mcVar) {
        ConstraintLayout constraintLayout = (ConstraintLayout) H(R.id.root);
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setBackground(mcVar.L(this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.LinkedHashMap, java.util.Map, java.util.Map<java.lang.Integer, android.view.View>] */
    public final View H(int i) {
        ?? r0 = this.e;
        View view = (View) r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        r0.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final SplashViewModel I() {
        return (SplashViewModel) this.d.getValue();
    }

    public final void init() {
        SplashViewModel splashViewModelI = I();
        splashViewModelI.getClass();
        splashViewModelI.a().setValue(new zx2.a(true));
        splashViewModelI.a.b.h0(new rd3(wv2.e(this)), new td3(splashViewModelI));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        qk3.f(this);
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        G(mcVarB);
        I().a().observe(this, new Observer() { // from class: nd3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                boolean z;
                SplashActivity splashActivity = this.a;
                zx2 zx2Var = (zx2) obj;
                int i = SplashActivity.f;
                kb.f(splashActivity, "this$0");
                if (!(zx2Var instanceof zx2.c)) {
                    if (!(zx2Var instanceof zx2.b)) {
                        boolean z2 = zx2Var instanceof zx2.a;
                        return;
                    }
                    String str = ((zx2.b) zx2Var).a;
                    od3 od3Var = new od3(splashActivity, null);
                    fi0 fi0Var = ql0.a;
                    m80.f(ic.b(lz1.a), null, 0, new gj0(300L, od3Var, null), 3);
                    return;
                }
                sd3 sd3Var = (sd3) ((zx2.c) zx2Var).a;
                SplashViewModel splashViewModelI = splashActivity.I();
                boolean z3 = true;
                if (splashViewModelI.b.a.getBoolean("GUIDE_FLAG", false)) {
                    z = true;
                } else {
                    z6.b(splashViewModelI.b.a, "GUIDE_FLAG", true);
                    z = false;
                }
                if (!z) {
                    ((SpinKitView) splashActivity.H(R.id.spin_kit)).setVisibility(0);
                }
                splashActivity.I().getClass();
                kb.f(sd3Var, "response");
                List<sd3.a> list = sd3Var.slides;
                if (list != null && list.size() != 0) {
                    z3 = false;
                }
                if (z3 || z) {
                    pd3 pd3Var = new pd3(splashActivity, null);
                    fi0 fi0Var2 = ql0.a;
                    m80.f(ic.b(lz1.a), null, 0, new gj0(300L, pd3Var, null), 3);
                } else {
                    Intent intent = new Intent(splashActivity, (Class<?>) IntroSliderActivity.class);
                    intent.putExtra("SPLASH_PREF", new y71().i(sd3Var, sd3.class));
                    splashActivity.startActivity(intent);
                    splashActivity.finish();
                }
            }
        });
        init();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (qk2.q(this)) {
            getWindow().getDecorView().setSystemUiVisibility(0);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1024);
            getWindow().clearFlags(1024);
        }
    }
}
