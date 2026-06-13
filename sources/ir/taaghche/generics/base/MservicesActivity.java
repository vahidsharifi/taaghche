package ir.taaghche.generics.base;

import android.R;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import defpackage.cz2;
import defpackage.g60;
import defpackage.ha0;
import defpackage.hm3;
import defpackage.kx3;
import defpackage.l42;
import defpackage.mc;
import defpackage.oi3;
import defpackage.om;
import defpackage.pk0;
import defpackage.pk2;
import defpackage.pn;
import defpackage.q1;
import defpackage.qk2;
import defpackage.qk3;
import defpackage.rm0;
import defpackage.rt0;
import defpackage.sq;
import defpackage.t42;
import defpackage.vq1;
import defpackage.w8;
import defpackage.xx2;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout;
import ir.mservices.presentation.theme.ThemeActivity;
import ir.mservices.presentation.views.ButtonWithLoading;
import ir.taaghche.core.session.ConnectivityMonitor;
import ir.taaghche.generics.base.MservicesActivity;
import ir.taaghche.generics.base.b;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MservicesActivity extends ThemeActivity {
    public static final /* synthetic */ int I = 0;
    public BottomNavigationView A;
    public View B;
    public SlidingUpPanelLayout G;
    public TextView H;
    public oi3 a;
    public om b;
    public rm0 c;
    public kx3 d;
    public g60 e;
    public pk2 f;
    public xx2 g;
    public w8 h;
    public rt0 i;
    public ConnectivityMonitor j;
    public LinearLayout l;
    public FrameLayout m;
    public LayoutInflater n;
    public ImageView o;
    public l42 p;
    public c q;
    public Dialog r;
    public Dialog s;
    public Dialog y;
    public b z;
    public int k = 4;
    public boolean C = true;
    public boolean D = false;
    public boolean E = false;
    public t42 F = null;

    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            MservicesActivity.this.o.setImageDrawable(null);
            MservicesActivity.this.o.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    @Override // ir.mservices.presentation.theme.ThemeActivity
    public final void F(ha0 ha0Var) {
        if (this.o.getVisibility() == 0 || Build.VERSION.SDK_INT < 21) {
            return;
        }
        float measuredWidth = this.m.getMeasuredWidth();
        float measuredHeight = this.m.getMeasuredHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) measuredWidth, (int) measuredHeight, Bitmap.Config.ARGB_8888);
        this.m.draw(new Canvas(bitmapCreateBitmap));
        this.o.setImageBitmap(bitmapCreateBitmap);
        this.o.setVisibility(0);
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(this.m, (ha0Var.c / 2) + ha0Var.a, (ha0Var.d / 2) + ha0Var.b, 0.0f, (float) Math.hypot(measuredWidth, measuredHeight));
        animatorCreateCircularReveal.setDuration(400L);
        animatorCreateCircularReveal.addListener(new a());
        animatorCreateCircularReveal.start();
    }

    @Override // ir.mservices.presentation.theme.ThemeActivity
    public final void G(mc mcVar) {
        this.m.setBackgroundColor(mcVar.S1(this));
        this.A.setBackgroundColor(mcVar.S1(this));
        this.A.setItemTextColor(mcVar.u1(this));
        this.A.setItemIconTintList(mcVar.u1(this));
        l42 l42Var = this.p;
        l42Var.setBackgroundColor(mcVar.S1(l42Var.U));
        l42Var.V.setColorFilter(mcVar.J1(l42Var.U));
        l42Var.W.setTextColor(mcVar.A(l42Var.U));
        l42Var.d0.setBackgroundColor(mcVar.u0(l42Var.U));
    }

    public abstract void H(pk0 pk0Var);

    public void I() {
        Dialog dialog = this.y;
        if (dialog != null && dialog.isShowing()) {
            this.y.dismiss();
        }
        Dialog dialog2 = this.s;
        if (dialog2 == null || !dialog2.isShowing()) {
            return;
        }
        this.s.dismiss();
    }

    @SuppressLint({"NewApi"})
    public final boolean J() {
        return Build.VERSION.SDK_INT >= 17 ? isDestroyed() : isFinishing();
    }

    public final boolean K() {
        b bVar = this.z;
        return bVar == null || bVar.f();
    }

    public final void L(int i) {
        int i2 = 0;
        try {
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.D || this.z.f() || !this.C) {
            return;
        }
        if (this.G.getPanelHeight() == 0 || this.G.getPanelState() == SlidingUpPanelLayout.d.COLLAPSED) {
            b bVar = this.z;
            int i3 = bVar.b;
            if (i == i3) {
                if (bVar.i[i3].e() == 1) {
                    bVar.i[bVar.b].b().J2(true);
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction = bVar.f.beginTransaction();
                while (bVar.i[bVar.b].e() > 1) {
                    fragmentTransactionBeginTransaction.remove(bVar.i[bVar.b].c());
                }
                fragmentTransactionBeginTransaction.attach(bVar.i[bVar.b].b());
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                bVar.b(false);
                bVar.i[bVar.b].b().J2(false);
                return;
            }
            if (i == i3) {
                return;
            }
            FragmentTransaction fragmentTransactionBeginTransaction2 = bVar.f.beginTransaction();
            bVar.d(fragmentTransactionBeginTransaction2);
            bVar.b = i;
            while (true) {
                if (i2 >= bVar.j.e()) {
                    i2 = -1;
                    break;
                } else if (bVar.j.a.get(i2).intValue() == i) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                bVar.j.d(Integer.valueOf(bVar.b));
            } else {
                bVar.j.a(i2 + 1);
            }
            if (bVar.i[bVar.b].e() == 0) {
                cz2 cz2Var = bVar.h;
                if (cz2Var != null) {
                    t42[] t42VarArr = bVar.a;
                    int i4 = bVar.b;
                    t42VarArr[i4] = (t42) ((MainActivity.i) cz2Var).a(i4);
                }
                b.C0153b<t42>[] c0153bArr = bVar.i;
                int i5 = bVar.b;
                c0153bArr[i5].d(bVar.a[i5]);
                int i6 = bVar.g;
                t42 t42VarB = bVar.i[bVar.b].b();
                int i7 = bVar.e;
                bVar.e = i7 + 1;
                fragmentTransactionBeginTransaction2.add(i6, t42VarB, String.valueOf(i7));
            } else {
                fragmentTransactionBeginTransaction2.attach(bVar.i[bVar.b].b());
            }
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            bVar.c(i3);
        }
    }

    public final void M() {
        if (J() || this.E || K()) {
            return;
        }
        N(this.z.e());
    }

    public final void N(t42 t42Var) {
        l42 l42Var = this.p;
        l42Var.b0.removeAllViews();
        l42Var.b0.setVisibility(8);
        l42Var.a0.removeAllViews();
        l42Var.a0.setVisibility(8);
        l42Var.c0.removeAllViews();
        l42Var.c0.setVisibility(8);
        l42Var.W.setVisibility(0);
        if (!t42Var.D2()) {
            this.p.setVisibility(8);
            return;
        }
        this.p.setVisibility(0);
        this.p.setLineVisibility(t42Var.C2());
        View viewX2 = t42Var.x2();
        if (viewX2 != null) {
            this.p.setCustomView(viewX2);
            return;
        }
        this.p.s(t42Var.z2(), t42Var.A2());
        if (t42Var.K2()) {
            this.p.V.setVisibility(0);
        } else {
            this.p.V.setVisibility(8);
        }
        ArrayList<q1> arrayListW2 = t42Var.w2();
        if (arrayListW2 != null) {
            for (q1 q1Var : arrayListW2) {
                final l42 l42Var2 = this.p;
                final int i = q1Var.a;
                int i2 = q1Var.b;
                View view = q1Var.c;
                l42Var2.getClass();
                if (!(view instanceof AdapterView)) {
                    view.setOnClickListener(new View.OnClickListener() { // from class: yo1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            zo1 zo1Var = l42Var2;
                            int i3 = i;
                            int i4 = zo1.e0;
                            zo1Var.r(view2, i3);
                        }
                    });
                }
                if (i2 == 0) {
                    l42Var2.b0.removeAllViews();
                    l42Var2.b0.addView(view);
                    l42Var2.b0.setVisibility(0);
                    l42Var2.b0.getLayoutParams().width = -2;
                } else if (i2 == 1) {
                    l42Var2.a0.removeAllViews();
                    l42Var2.a0.addView(view);
                    l42Var2.a0.setVisibility(0);
                } else if (i2 == 2) {
                    l42Var2.c0.removeAllViews();
                    l42Var2.c0.addView(view);
                    l42Var2.c0.setVisibility(0);
                }
            }
        }
    }

    public abstract void O(t42 t42Var);

    public final void P(List<d.a> list) {
        ir.taaghche.generics.base.a aVar = new ir.taaghche.generics.base.a();
        Bundle bundle = new Bundle();
        bundle.putSerializable("BUNDLE_ITEM_LIST", new ArrayList(list));
        aVar.setArguments(bundle);
        aVar.show(getSupportFragmentManager(), "bottomDialogFragment");
    }

    public void Q(String str, String str2, String str3, View.OnClickListener onClickListener) {
        S(str, str2, str3, true, onClickListener, null);
    }

    public void R(String str, String str2, String str3, View.OnClickListener onClickListener, Runnable runnable) {
        S(str, str2, str3, true, onClickListener, runnable);
    }

    public final void S(String str, String str2, String str3, boolean z, final View.OnClickListener onClickListener, Runnable runnable) {
        if (isFinishing()) {
            return;
        }
        int i = 1;
        if (this.y == null) {
            this.y = new Dialog(this, R.style.Theme.Translucent.NoTitleBar);
            View viewInflate = this.n.inflate(ir.mservices.mybook.R.layout.dialog_confirm, (ViewGroup) null);
            this.y.requestWindowFeature(1);
            this.y.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            this.y.setCancelable(z);
        }
        android.widget.TextView textView = (android.widget.TextView) this.y.findViewById(ir.mservices.mybook.R.id.confirmDialogTitle);
        android.widget.TextView textView2 = (android.widget.TextView) this.y.findViewById(ir.mservices.mybook.R.id.confirmDialogDes);
        final ButtonWithLoading buttonWithLoading = (ButtonWithLoading) this.y.findViewById(ir.mservices.mybook.R.id.confirmDialogOkBtn);
        ButtonWithLoading buttonWithLoading2 = (ButtonWithLoading) this.y.findViewById(ir.mservices.mybook.R.id.confirmDialogCancelBtn);
        View viewFindViewById = this.y.findViewById(ir.mservices.mybook.R.id.main_layout);
        View viewFindViewById2 = this.y.findViewById(ir.mservices.mybook.R.id.dialogFrame);
        CheckBox checkBox = (CheckBox) this.y.findViewById(ir.mservices.mybook.R.id.chboxUserChoice);
        mc mcVarB = qk3.b();
        viewFindViewById2.setBackground(mcVarB.F(this));
        textView.setTextColor(mcVarB.Q1(this));
        textView2.setTextColor(mcVarB.S(this));
        checkBox.setTextColor(mcVarB.Q1(this));
        buttonWithLoading.setBackground(mcVarB.X1(this));
        buttonWithLoading2.setBackground(mcVarB.s2(this));
        checkBox.setVisibility(8);
        textView.setVisibility(8);
        if (str != null) {
            textView2.setText(str);
        }
        if (str2 != null) {
            buttonWithLoading.setText(str2);
        } else if (getResources() != null) {
            buttonWithLoading.setText(getResources().getString(ir.mservices.mybook.R.string.ok));
        }
        if (str3 != null) {
            buttonWithLoading2.setText(str3);
        } else if (getResources() != null) {
            buttonWithLoading2.setText(getResources().getString(ir.mservices.mybook.R.string.cancel));
        }
        buttonWithLoading.setOnClickListener(new View.OnClickListener() { // from class: k42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MservicesActivity mservicesActivity = this.a;
                View.OnClickListener onClickListener2 = onClickListener;
                ButtonWithLoading buttonWithLoading3 = buttonWithLoading;
                mservicesActivity.y.dismiss();
                if (onClickListener2 != null) {
                    onClickListener2.onClick(buttonWithLoading3);
                }
            }
        });
        buttonWithLoading2.setOnClickListener(new pn(this, runnable, i));
        if (z) {
            viewFindViewById.setOnClickListener(new hm3(this, 5));
        }
        if (isFinishing()) {
            return;
        }
        this.y.show();
    }

    public final void T(String str, String str2, String str3, int i, boolean z, View.OnClickListener onClickListener) {
        if (J()) {
            return;
        }
        int i2 = 1;
        if (this.s == null) {
            this.s = new Dialog(this, R.style.Theme.Translucent.NoTitleBar);
            View viewInflate = this.n.inflate(ir.mservices.mybook.R.layout.dialog_msg, (ViewGroup) null);
            this.s.requestWindowFeature(1);
            this.s.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            this.s.setCancelable(z);
        }
        android.widget.TextView textView = (android.widget.TextView) this.s.findViewById(ir.mservices.mybook.R.id.msgDialogTitle);
        TextView textView2 = (TextView) this.s.findViewById(ir.mservices.mybook.R.id.msgDialogDes);
        ButtonWithLoading buttonWithLoading = (ButtonWithLoading) this.s.findViewById(ir.mservices.mybook.R.id.msgDialogBtn);
        View viewFindViewById = this.s.findViewById(ir.mservices.mybook.R.id.main_layout);
        View viewFindViewById2 = this.s.findViewById(ir.mservices.mybook.R.id.dialogFrame);
        mc mcVarB = qk3.b();
        textView.setTextColor(mcVarB.Q1(this));
        textView2.setTextColor(mcVarB.S(this));
        viewFindViewById2.setBackground(mcVarB.F(this));
        buttonWithLoading.setBackground(mcVarB.X1(this));
        if (str != null) {
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
        if (str2 != null) {
            textView2.setHtmlText(Html.fromHtml(str2));
            textView2.setGravity(i);
        }
        if (str3 != null) {
            buttonWithLoading.setText(str3);
        } else if (getResources() != null) {
            buttonWithLoading.setText(getResources().getString(ir.mservices.mybook.R.string.close));
        }
        sq sqVar = new sq(this, onClickListener, buttonWithLoading, i2);
        if (z) {
            viewFindViewById.setOnClickListener(new vq1(this, 6));
        }
        this.s.findViewById(ir.mservices.mybook.R.id.msgDialogBtn).setOnClickListener(sqVar);
        if (isFinishing()) {
            return;
        }
        this.s.show();
    }

    public final void U(String str, String str2, String str3, View.OnClickListener onClickListener) {
        T(str, str2, str3, 17, true, onClickListener);
    }

    @SuppressLint({"NewApi"})
    public final void V(t42 t42Var) {
        if (J() || this.E) {
            return;
        }
        if (this.D) {
            this.F = t42Var;
            return;
        }
        this.F = null;
        try {
            View currentFocus = getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.z.h(t42Var);
    }

    public void W() {
        X(false, null, null);
    }

    public void X(boolean z, String str, final Runnable runnable) {
        if (J()) {
            return;
        }
        if (this.r == null) {
            this.r = new Dialog(this);
            View viewInflate = this.n.inflate(ir.mservices.mybook.R.layout.row_loading_big_light, (ViewGroup) null, false);
            this.r.requestWindowFeature(1);
            Window window = this.r.getWindow();
            window.getClass();
            window.setBackgroundDrawable(new ColorDrawable(getResources().getColor(ir.mservices.mybook.R.color.transparent_gray)));
            this.H = (TextView) viewInflate.findViewById(ir.mservices.mybook.R.id.txtProgressText);
            this.r.setContentView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.r.isShowing()) {
            return;
        }
        if (str == null) {
            this.H.setVisibility(8);
        } else {
            this.H.setVisibility(0);
            this.H.setText(str);
        }
        this.r.setCancelable(z);
        if (z && runnable != null) {
            this.r.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: j42
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    Runnable runnable2 = runnable;
                    int i = MservicesActivity.I;
                    runnable2.run();
                }
            });
        }
        if (isFinishing()) {
            return;
        }
        this.r.show();
    }

    public void Y() {
        Dialog dialog;
        if (J() || (dialog = this.r) == null) {
            return;
        }
        dialog.dismiss();
    }

    public final void Z() {
        this.p.setElevation(0.0f);
    }

    public void a(String str, String str2) {
        U(null, str, str2, null);
    }

    public final void a0() {
        this.p.setElevation(qk2.c(4.0f, this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (K() || this.z.a() || this.E) {
            this.E = false;
        } else {
            this.E = true;
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(ir.mservices.mybook.R.id.flSlideUpContentFragment);
        if (fragmentFindFragmentById != null) {
            fragmentFindFragmentById.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ir.mservices.mybook.R.layout.activity_main);
        getWindow().setBackgroundDrawable(null);
        this.n = LayoutInflater.from(this);
        this.l = (LinearLayout) findViewById(ir.mservices.mybook.R.id.linearMainContainer);
        this.m = (FrameLayout) findViewById(ir.mservices.mybook.R.id.mainContainer);
        this.A = (BottomNavigationView) findViewById(ir.mservices.mybook.R.id.bottom_navigation);
        this.B = findViewById(ir.mservices.mybook.R.id.flSlideUpContentFragment);
        this.G = (SlidingUpPanelLayout) findViewById(ir.mservices.mybook.R.id.player_controller_sliding_layout);
        this.o = (ImageView) findViewById(ir.mservices.mybook.R.id.fakeThemeImageView);
        this.A.setSelectedItemId(ir.mservices.mybook.R.id.bottom_navigation_store);
        l42 l42Var = new l42(this, this);
        this.p = l42Var;
        l42Var.setVisibility(8);
        this.l.addView(this.p, 0);
        qk3.f(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        b bVar = this.z;
        if (bVar != null) {
            bVar.k.remove(this.q);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 82) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.D = false;
        t42 t42Var = this.F;
        if (t42Var != null) {
            V(t42Var);
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onSaveInstanceState(Bundle bundle) {
        this.D = true;
    }
}
