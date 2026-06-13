package defpackage;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.fragment.app.Fragment;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import defpackage.dg1;
import defpackage.xq1;
import ir.mservices.mybook.dialogfragments.GenreSuccessDialogFragment;
import ir.taaghche.register.login.LoginFragment;
import ir.taaghche.register.login.LoginViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ar1 implements dg1.d, GenreSuccessDialogFragment.a, ActivityResultCallback {
    public final /* synthetic */ Fragment a;

    public /* synthetic */ ar1(Fragment fragment) {
        this.a = fragment;
    }

    @Override // dg1.d
    public final void c(int i) {
        xq1.h hVar = (xq1.h) this.a;
        hVar.q.c(hVar.s.getId());
    }

    @Override // androidx.activity.result.ActivityResultCallback
    public final void onActivityResult(Object obj) {
        LoginFragment loginFragment = (LoginFragment) this.a;
        ActivityResult activityResult = (ActivityResult) obj;
        int i = LoginFragment.r;
        kb.f(loginFragment, "this$0");
        LoginViewModel loginViewModelI2 = loginFragment.I2();
        boolean z = loginFragment.n;
        kb.e(activityResult, "result");
        loginViewModelI2.getClass();
        Intent data = activityResult.getData();
        if (activityResult.getResultCode() != -1) {
            loginViewModelI2.n.d(new wv1(""));
            loginViewModelI2.h();
            return;
        }
        try {
            GoogleSignInAccount result = GoogleSignIn.getSignedInAccountFromIntent(data).getResult(ApiException.class);
            if (result == null) {
                loginViewModelI2.n.d(new wv1(""));
                loginViewModelI2.h();
            } else {
                String idToken = result.getIdToken();
                if (idToken != null) {
                    if (z) {
                        String email = result.getEmail();
                        if (email != null) {
                            loginViewModelI2.o(email, idToken);
                        }
                    } else {
                        String email2 = result.getEmail();
                        if (email2 != null) {
                            loginViewModelI2.n(email2, idToken);
                        }
                    }
                }
            }
        } catch (ApiException e) {
            loginViewModelI2.n.d(new wv1(""));
            pa.d(e);
            pa.i(e);
            loginViewModelI2.h();
            e.getStatusCode();
        }
    }
}
