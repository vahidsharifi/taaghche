package ir.mservices.mybook.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.motion.widget.Key;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import defpackage.at2;
import defpackage.fp1;
import defpackage.g63;
import defpackage.kb;
import defpackage.lr0;
import defpackage.m92;
import defpackage.mc;
import defpackage.nt2;
import defpackage.oy1;
import defpackage.pa;
import defpackage.qc3;
import defpackage.qk3;
import defpackage.rt0;
import defpackage.sd3;
import defpackage.w31;
import defpackage.wv1;
import defpackage.wv2;
import defpackage.xk1;
import defpackage.y71;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.databinding.NoConnectionLayoutBinding;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.register.RegisterActivity;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class IntroSliderActivity extends Hilt_IntroSliderActivity implements ConnectivityMonitor.a, m92.a {
    public static final /* synthetic */ int l = 0;
    public rt0 d;
    public qc3 e;
    public m92 f;
    public sd3 h;
    public ConnectivityMonitor i;
    public Map<Integer, View> k = new LinkedHashMap();
    public final ViewModelLazy g = new ViewModelLazy(at2.a(IntroSliderViewModel.class), new e(this), new d(this), new f(this));
    public boolean j = true;

    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ((FrameLayout) IntroSliderActivity.this.H(R.id.frameLayout)).getChildAt(0).setVisibility(0);
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ((FrameLayout) IntroSliderActivity.this.H(R.id.frameLayout)).getChildAt(1).setVisibility(8);
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ((FrameLayout) IntroSliderActivity.this.H(R.id.frameLayout)).getChildAt(0).setVisibility(8);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ((FrameLayout) IntroSliderActivity.this.H(R.id.frameLayout)).getChildAt(1).setVisibility(0);
        }
    }

    public static final class d extends fp1 implements w31<ViewModelProvider.Factory> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ComponentActivity componentActivity) {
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

    public static final class e extends fp1 implements w31<ViewModelStore> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ComponentActivity componentActivity) {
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

    public static final class f extends fp1 implements w31<CreationExtras> {
        public final /* synthetic */ ComponentActivity a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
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

    public static final class g implements g63.a {
        public g() {
        }

        @Override // g63.a
        public final void a() {
            IntroSliderActivity.this.finish();
        }
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void E0() {
        this.j = true;
        if (this.i != null) {
            unregisterReceiver(M());
        }
        qc3 qc3Var = this.e;
        if (qc3Var == null) {
            kb.m("slideView");
            throw null;
        }
        if (qc3Var.getCurrentState() == 222) {
            new Handler().postDelayed(new oy1(this, 2), 300L);
        } else {
            L();
        }
    }

    @Override // ir.mservices.presentation.theme.ThemeActivity
    public final void G(mc mcVar) {
        FrameLayout frameLayout = (FrameLayout) H(R.id.frameLayout);
        if (frameLayout != null) {
            frameLayout.setBackground(mcVar.L(this));
        }
        qc3 qc3Var = this.e;
        if (qc3Var != null) {
            ViewGroup viewGroup = qc3Var.d;
            if (viewGroup != null) {
                viewGroup.setBackground(mcVar.L(qc3Var.a));
            }
            TextView textView = qc3Var.h;
            if (textView != null) {
                textView.setTextColor(mcVar.Q1(qc3Var.a));
            }
            TextView textView2 = qc3Var.g;
            if (textView2 != null) {
                textView2.setTextColor(mcVar.Q1(qc3Var.a));
            }
            TextView textView3 = qc3Var.i;
            if (textView3 != null) {
                textView3.setTextColor(mcVar.S(qc3Var.a));
            }
            ButtonWithLoading buttonWithLoading = qc3Var.k;
            if (buttonWithLoading != null) {
                buttonWithLoading.setBackground(mcVar.X1(qc3Var.a));
            }
            ButtonWithLoading buttonWithLoading2 = qc3Var.l;
            if (buttonWithLoading2 != null) {
                buttonWithLoading2.setBackground(mcVar.l1(qc3Var.a));
            }
            ButtonWithLoading buttonWithLoading3 = qc3Var.k;
            if (buttonWithLoading3 != null) {
                buttonWithLoading3.setTextColorStateList(R.color.button_text_white);
            }
            ButtonWithLoading buttonWithLoading4 = qc3Var.l;
            if (buttonWithLoading4 != null) {
                buttonWithLoading4.setTextColorStateList(R.color.button_text_green);
            }
        }
        m92 m92Var = this.f;
        if (m92Var != null) {
            NoConnectionLayoutBinding noConnectionLayoutBinding = m92Var.a;
            if (noConnectionLayoutBinding == null) {
                kb.m("binding");
                throw null;
            }
            ConstraintLayout constraintLayout = noConnectionLayoutBinding.roots;
            FragmentActivity fragmentActivity = m92Var.b;
            if (fragmentActivity == null) {
                kb.m("activity");
                throw null;
            }
            constraintLayout.setBackgroundColor(mcVar.S1(fragmentActivity));
            TextView textView4 = noConnectionLayoutBinding.title;
            FragmentActivity fragmentActivity2 = m92Var.b;
            if (fragmentActivity2 == null) {
                kb.m("activity");
                throw null;
            }
            textView4.setTextColor(mcVar.Q1(fragmentActivity2));
            ImageView imageView = noConnectionLayoutBinding.icon;
            FragmentActivity fragmentActivity3 = m92Var.b;
            if (fragmentActivity3 != null) {
                imageView.setImageDrawable(mcVar.G1(fragmentActivity3));
            } else {
                kb.m("activity");
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.LinkedHashMap, java.util.Map, java.util.Map<java.lang.Integer, android.view.View>] */
    public final View H(int i) {
        ?? r4 = this.k;
        Integer numValueOf = Integer.valueOf(R.id.frameLayout);
        View view = (View) r4.get(numValueOf);
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(R.id.frameLayout);
        if (viewFindViewById == null) {
            return null;
        }
        r4.put(numValueOf, viewFindViewById);
        return viewFindViewById;
    }

    public final void I() {
        m92 m92Var = new m92(this);
        this.f = m92Var;
        m92Var.setVisibility(8);
        m92Var.setOnRetryClickedListener(this);
        ((FrameLayout) H(R.id.frameLayout)).addView(m92Var.getRoot(), 0);
        ((FrameLayout) H(R.id.frameLayout)).getChildAt(0).setVisibility(8);
    }

    public final void J() {
        sd3 sd3Var = this.h;
        if (sd3Var == null) {
            kb.m("splashResponse");
            throw null;
        }
        qc3 qc3Var = new qc3(this, sd3Var);
        this.e = qc3Var;
        qc3Var.setVisibility(8);
        ((FrameLayout) H(R.id.frameLayout)).addView(qc3Var.getRoot(), 1);
        ((FrameLayout) H(R.id.frameLayout)).getChildAt(1).setVisibility(8);
    }

    public final void K() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((FrameLayout) H(R.id.frameLayout)).getChildAt(0), Key.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new a());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((FrameLayout) H(R.id.frameLayout)).getChildAt(1), Key.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat2.addListener(new b());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    public final void L() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((FrameLayout) H(R.id.frameLayout)).getChildAt(0), Key.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(((FrameLayout) H(R.id.frameLayout)).getChildAt(1), Key.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new c());
        animatorSet.start();
    }

    public final ConnectivityMonitor M() {
        ConnectivityMonitor connectivityMonitor = this.i;
        if (connectivityMonitor != null) {
            return connectivityMonitor;
        }
        kb.m("connectivityMonitor");
        throw null;
    }

    public final rt0 N() {
        rt0 rt0Var = this.d;
        if (rt0Var != null) {
            return rt0Var;
        }
        kb.m("eventFlowBus");
        throw null;
    }

    public final void O() {
        M().a(this);
        registerReceiver(M(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public final void P(boolean z, boolean z2) {
        RegisterActivity.z.a(this, z2, z, false, new nt2());
    }

    public final void Q() {
        if (wv2.m()) {
            g63 g63Var = new g63();
            g63Var.B2("STATE_INTRO");
            g63Var.q = new g();
            g63Var.show(getSupportFragmentManager(), "");
        }
    }

    public final void R() {
        if (wv2.m()) {
            startActivity(new Intent(this, (Class<?>) MainActivity.class));
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            if (i == 1123) {
                N().d(new wv1(getString(R.string.google_sign_in_error)));
                return;
            }
            return;
        }
        if (i == 1123) {
            Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            kb.e(signedInAccountFromIntent, "getSignedInAccountFromIntent(data)");
            try {
                GoogleSignInAccount result = signedInAccountFromIntent.getResult(ApiException.class);
                if (result == null) {
                    N().d(new wv1(getString(R.string.google_sign_in_error)));
                    return;
                }
                result.getIdToken();
                kb.m("genresId");
                throw null;
            } catch (ApiException e2) {
                pa.d(e2);
                pa.i(e2);
                if (Build.VERSION.SDK_INT >= 17) {
                    isDestroyed();
                } else {
                    isFinishing();
                }
                e2.getStatusCode();
                N().d(new wv1(getString(R.string.google_sign_in_error)));
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        kb.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        qc3 qc3Var = this.e;
        if (qc3Var != null) {
            qc3Var.a();
            qc3Var.d = null;
            qc3Var.e = null;
            qc3Var.f = null;
            qc3Var.g = null;
            qc3Var.i = null;
            qc3Var.j = null;
            qc3Var.k = null;
            qc3Var.l = null;
            qc3Var.m = null;
            qc3Var.s = null;
        }
        m92 m92Var = this.f;
        ((FrameLayout) H(R.id.frameLayout)).removeAllViews();
        I();
        J();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        G(mcVarB);
        if (wv2.m() || this.j) {
            L();
        } else {
            K();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        Object objC = new y71().c(extras != null ? extras.getString("SPLASH_PREF") : null, sd3.class);
        kb.e(objC, "Gson().fromJson(\n       …:class.java\n            )");
        this.h = (sd3) objC;
        super.onCreate(bundle);
        qk3.f(this);
        setContentView(R.layout.intro_slider);
        I();
        J();
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        G(mcVarB);
        if (wv2.m() || this.j) {
            L();
        } else {
            K();
        }
        ((IntroSliderViewModel) this.g.getValue()).a().observe(this, new xk1(this, 1));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        qc3 qc3Var = this.e;
        if (qc3Var == null) {
            kb.m("slideView");
            throw null;
        }
        qc3Var.a();
        System.gc();
    }

    @Override // ir.taaghche.core.session.ConnectivityMonitor.a
    public final void s1() {
        this.j = false;
        K();
    }

    @Override // m92.a
    public final void y() {
        if (wv2.m()) {
            E0();
        }
        new Handler(Looper.getMainLooper()).postDelayed(new lr0(this, 1), 800L);
    }
}
