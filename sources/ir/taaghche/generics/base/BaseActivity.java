package ir.taaghche.generics.base;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Scope;
import defpackage.f51;
import defpackage.fi3;
import defpackage.fp1;
import defpackage.hm3;
import defpackage.jq3;
import defpackage.kb;
import defpackage.mc;
import defpackage.oi;
import defpackage.pi;
import defpackage.qk3;
import defpackage.rt0;
import defpackage.st0;
import defpackage.t81;
import defpackage.uk0;
import defpackage.um1;
import defpackage.w31;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.databinding.DialogMsgBinding;
import ir.mservices.presentation.databinding.RowLoadingBigLightBinding;
import ir.taaghche.generics.base.BaseActivity;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseActivity extends AppCompatActivity implements uk0 {
    public static final /* synthetic */ int i = 0;
    public rt0 a;
    public um1 b;
    public Dialog c;
    public Dialog d;
    public RowLoadingBigLightBinding e;
    public GoogleSignInClient f;
    public int g;
    public final fi3 h;

    public static final class a extends fp1 implements w31<pi> {
        public a() {
            super(0);
        }

        @Override // defpackage.w31
        public final pi invoke() {
            return BaseActivity.this.H();
        }
    }

    public BaseActivity() {
        new LinkedHashMap();
        this.h = (fi3) t81.o(new a());
    }

    public final void F() {
        Dialog dialog;
        if (I() || (dialog = this.d) == null) {
            return;
        }
        dialog.dismiss();
    }

    public final pi G() {
        return (pi) this.h.getValue();
    }

    public abstract pi H();

    public final boolean I() {
        return Build.VERSION.SDK_INT >= 17 ? isDestroyed() : isFinishing();
    }

    public final void J(String str, String str2, String str3, int i2, boolean z, final View.OnClickListener onClickListener) {
        final DialogMsgBinding dialogMsgBindingInflate = DialogMsgBinding.inflate(LayoutInflater.from(this));
        kb.e(dialogMsgBindingInflate, "inflate(LayoutInflater.from(this))");
        Dialog dialog = new Dialog(this, R.style.Theme.Translucent.NoTitleBar);
        dialog.requestWindowFeature(1);
        dialog.setCancelable(z);
        dialog.setContentView(dialogMsgBindingInflate.getRoot(), new FrameLayout.LayoutParams(-1, -1));
        this.c = dialog;
        mc mcVarB = qk3.b();
        dialogMsgBindingInflate.msgDialogTitle.setTextColor(mcVarB.Q1(this));
        dialogMsgBindingInflate.msgDialogDes.setTextColor(mcVarB.S(this));
        dialogMsgBindingInflate.msgDialogBtn.setBackground(mcVarB.X1(this));
        dialogMsgBindingInflate.dialogFrame.setBackground(mcVarB.F(this));
        TextView textView = dialogMsgBindingInflate.msgDialogTitle;
        kb.e(textView, "binding.msgDialogTitle");
        textView.setVisibility(8);
        if (str2 != null) {
            dialogMsgBindingInflate.msgDialogDes.setHtmlText(Html.fromHtml(str2));
            dialogMsgBindingInflate.msgDialogDes.setGravity(i2);
        }
        if (getResources() != null) {
            dialogMsgBindingInflate.msgDialogBtn.setText(getResources().getString(ir.mservices.mybook.R.string.close));
        }
        dialogMsgBindingInflate.msgDialogBtn.setOnClickListener(new View.OnClickListener() { // from class: mi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseActivity baseActivity = this.a;
                View.OnClickListener onClickListener2 = onClickListener;
                DialogMsgBinding dialogMsgBinding = dialogMsgBindingInflate;
                int i3 = BaseActivity.i;
                kb.f(baseActivity, "this$0");
                kb.f(dialogMsgBinding, "$binding");
                Dialog dialog2 = baseActivity.c;
                if (dialog2 == null) {
                    kb.m("messageDialog");
                    throw null;
                }
                dialog2.dismiss();
                if (onClickListener2 != null) {
                    onClickListener2.onClick(dialogMsgBinding.msgDialogBtn);
                }
            }
        });
        if (z) {
            dialogMsgBindingInflate.mainLayout.setOnClickListener(new hm3(this, 4));
        }
        if (isFinishing()) {
            return;
        }
        Dialog dialog2 = this.c;
        if (dialog2 != null) {
            dialog2.show();
        } else {
            kb.m("messageDialog");
            throw null;
        }
    }

    public final void K(final boolean z, String str, final w31<jq3> w31Var) {
        Dialog dialog;
        kb.f(w31Var, "onCancel");
        if (I()) {
            return;
        }
        boolean z2 = true;
        if (this.e == null) {
            RowLoadingBigLightBinding rowLoadingBigLightBindingInflate = RowLoadingBigLightBinding.inflate(getLayoutInflater());
            kb.e(rowLoadingBigLightBindingInflate, "inflate(layoutInflater)");
            this.e = rowLoadingBigLightBindingInflate;
            Dialog dialog2 = new Dialog(this, ir.mservices.mybook.R.style.NoFloating);
            dialog2.requestWindowFeature(1);
            Window window = dialog2.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(ContextCompat.getDrawable(this, ir.mservices.mybook.R.color.transparent_gray));
            }
            RowLoadingBigLightBinding rowLoadingBigLightBinding = this.e;
            if (rowLoadingBigLightBinding == null) {
                kb.m("rowLoadingBinding");
                throw null;
            }
            dialog2.setContentView(rowLoadingBigLightBinding.getRoot(), new ViewGroup.LayoutParams(-1, -1));
            this.d = dialog2;
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        }
        if (z2) {
            RowLoadingBigLightBinding rowLoadingBigLightBinding2 = this.e;
            if (rowLoadingBigLightBinding2 == null) {
                kb.m("rowLoadingBinding");
                throw null;
            }
            TextView textView = rowLoadingBigLightBinding2.txtProgressText;
            kb.e(textView, "rowLoadingBinding.txtProgressText");
            textView.setVisibility(8);
        } else {
            RowLoadingBigLightBinding rowLoadingBigLightBinding3 = this.e;
            if (rowLoadingBigLightBinding3 == null) {
                kb.m("rowLoadingBinding");
                throw null;
            }
            TextView textView2 = rowLoadingBigLightBinding3.txtProgressText;
            kb.e(textView2, "rowLoadingBinding.txtProgressText");
            textView2.setVisibility(0);
            RowLoadingBigLightBinding rowLoadingBigLightBinding4 = this.e;
            if (rowLoadingBigLightBinding4 == null) {
                kb.m("rowLoadingBinding");
                throw null;
            }
            rowLoadingBigLightBinding4.txtProgressText.setText(str);
        }
        Dialog dialog3 = this.d;
        if (dialog3 != null) {
            dialog3.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: ji
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    boolean z3 = z;
                    w31 w31Var2 = w31Var;
                    int i2 = BaseActivity.i;
                    kb.f(w31Var2, "$onCancel");
                    if (z3) {
                        w31Var2.invoke();
                    }
                }
            });
        }
        if (isFinishing() || (dialog = this.d) == null) {
            return;
        }
        dialog.show();
    }

    public abstract void L(mc mcVar);

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int iIsGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this);
        this.g = iIsGooglePlayServicesAvailable;
        if (iIsGooglePlayServicesAvailable == 0) {
            GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(getResources().getString(ir.mservices.mybook.R.string.server_client_id)).requestScopes(new Scope("email"), new Scope(Scopes.PROFILE)).build();
            kb.e(googleSignInOptionsBuild, "Builder(GoogleSignInOpti…                 .build()");
            GoogleSignInClient client = GoogleSignIn.getClient((Activity) this, googleSignInOptionsBuild);
            kb.e(client, "getClient(this, gso)");
            this.f = client;
        }
        rt0 rt0Var = this.a;
        if (rt0Var != null) {
            this.b = rt0Var.b(f51.class).a(oi.a);
        } else {
            kb.m("eventFlowBus");
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        um1 um1Var = this.b;
        if (um1Var != null) {
            st0.a(um1Var);
        }
    }
}
