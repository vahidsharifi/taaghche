package defpackage;

import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import defpackage.zx2;
import ir.mservices.mybook.databinding.DialogFragmentSelectInterestBinding;
import ir.mservices.mybook.dialogfragments.GenreSuccessDialogFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class k63 extends fp1 implements y31<zx2<? extends String>, jq3> {
    public final /* synthetic */ g63 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k63(g63 g63Var) {
        super(1);
        this.a = g63Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y31
    public final jq3 invoke(zx2<? extends String> zx2Var) {
        zx2<? extends String> zx2Var2 = zx2Var;
        kb.f(zx2Var2, "response");
        if (zx2Var2 instanceof zx2.c) {
            g63 g63Var = this.a;
            if (g63Var.p) {
                Toast.makeText(g63Var.getContext(), (CharSequence) ((zx2.c) zx2Var2).a, 0).show();
                this.a.dismissAllowingStateLoss();
            } else {
                String str = (String) ((zx2.c) zx2Var2).a;
                GenreSuccessDialogFragment genreSuccessDialogFragment = new GenreSuccessDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("BUNDLE_MESSAGE", str);
                genreSuccessDialogFragment.setArguments(bundle);
                genreSuccessDialogFragment.g = new ar1(g63Var);
                FragmentManager fragmentManager = g63Var.getFragmentManager();
                if (fragmentManager != null) {
                    genreSuccessDialogFragment.show(fragmentManager, "");
                }
            }
        } else if (zx2Var2 instanceof zx2.b) {
            DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding = this.a.k;
            if (dialogFragmentSelectInterestBinding == null) {
                kb.m("binding");
                throw null;
            }
            dialogFragmentSelectInterestBinding.registerInterest.a();
        } else if (zx2Var2 instanceof zx2.a) {
            if (((zx2.a) zx2Var2).a) {
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding2 = this.a.k;
                if (dialogFragmentSelectInterestBinding2 == null) {
                    kb.m("binding");
                    throw null;
                }
                dialogFragmentSelectInterestBinding2.registerInterest.c();
            } else {
                DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding3 = this.a.k;
                if (dialogFragmentSelectInterestBinding3 == null) {
                    kb.m("binding");
                    throw null;
                }
                dialogFragmentSelectInterestBinding3.registerInterest.a();
            }
        }
        return jq3.a;
    }
}
