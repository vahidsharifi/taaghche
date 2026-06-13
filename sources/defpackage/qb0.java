package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.dg1;
import io.realm.l;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.ItemBottomsheetCreateUserCategoryBinding;
import ir.mservices.presentation.views.EditText;
import ir.mservices.presentation.views.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public class qb0 extends xa1 {
    public ItemBottomsheetCreateUserCategoryBinding i;
    public dg1.e j;
    public qs1 k;
    public oi3 l;

    public class a extends d72 {
        public a() {
        }

        @Override // defpackage.d72
        public final void a(boolean z) {
            qb0.this.i.buttonWithLoading.b(z);
            ma0.a(qb0.this.getActivity(), qb0.this.i.textInputLayout, z, 0);
        }

        @Override // defpackage.d72
        public final void b() {
            TextInputLayout textInputLayout = qb0.this.i.textInputLayout;
            textInputLayout.setErrorIconDrawable((Drawable) null);
            textInputLayout.setError(null);
        }
    }

    public class b {
        public b() {
        }
    }

    public static void B2(qb0 qb0Var, String str) {
        Toast.makeText(qb0Var.getActivity(), str, 1).show();
    }

    public static void C2(qb0 qb0Var, int i, String str) {
        qs1 qs1Var = qb0Var.k;
        if (qs1Var == null) {
            qb0Var.k = new qs1(i, str);
        } else {
            qs1Var.setTitle(str);
            qb0Var.k.setId(i);
        }
        dg1 dg1Var = qb0Var.l.c;
        final qs1 qs1Var2 = qb0Var.k;
        final pb0 pb0Var = new pb0(qb0Var);
        final he0 he0Var = (he0) dg1Var;
        synchronized (he0Var) {
            final l lVarB = he0Var.a.b();
            lVarB.f0(new k2(qs1Var2), new l.a.b() { // from class: yd0
                @Override // io.realm.l.a.b
                public final void m() {
                    he0 he0Var2 = he0Var;
                    l lVar = lVarB;
                    dg1.e eVar = pb0Var;
                    qs1 qs1Var3 = qs1Var2;
                    he0Var2.getClass();
                    lVar.close();
                    if (eVar != null) {
                        eVar.c1(qs1Var3);
                    }
                    he0Var2.b.d(new q3());
                }
            }, new ln2(lVarB));
        }
    }

    @Override // defpackage.r42, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = (dg1.e) arguments.getSerializable("CREATE_CATEGORY");
            this.k = (qs1) arguments.getSerializable("USER_CATEGORY");
        }
    }

    @Override // com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        y2(dialogOnCreateDialog);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        qk2.r(this.a);
        super.onDismiss(dialogInterface);
    }

    @Override // defpackage.r42
    public final String v2() {
        return this.k == null ? getContext().getResources().getString(R.string.create_user_category) : getContext().getResources().getString(R.string.rename_userCategory);
    }

    @Override // defpackage.r42
    public final View w2(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup) {
        ItemBottomsheetCreateUserCategoryBinding itemBottomsheetCreateUserCategoryBindingInflate = ItemBottomsheetCreateUserCategoryBinding.inflate(layoutInflater);
        this.i = itemBottomsheetCreateUserCategoryBindingInflate;
        itemBottomsheetCreateUserCategoryBindingInflate.setHandler(new b());
        this.i.inputEditText.setHighlightColor(getActivity().getResources().getColor(R.color.green_light));
        qs1 qs1Var = this.k;
        if (qs1Var != null) {
            this.i.inputEditText.setText(qs1Var.getTitle());
            EditText editText = this.i.inputEditText;
            editText.setSelection(editText.length());
        }
        this.i.buttonWithLoading.setEnabled(false);
        ItemBottomsheetCreateUserCategoryBinding itemBottomsheetCreateUserCategoryBinding = this.i;
        ma0.b(itemBottomsheetCreateUserCategoryBinding.textInputLayout, itemBottomsheetCreateUserCategoryBinding.inputEditText);
        this.i.inputEditText.addTextChangedListener(new a());
        new Handler().post(new p90(this, 2));
        return this.i.getRoot();
    }

    @Override // defpackage.r42
    public final void z2(mc mcVar) {
        this.i.textInputLayout.setBoxStrokeColorStateList(mcVar.p2(getActivity()));
        this.i.textInputLayout.setHintTextColor(mcVar.j2(getActivity()));
        this.i.textInputLayout.setStartIconTintList(mcVar.Q(getActivity()));
        this.i.inputEditText.setTextColor(mcVar.Q1(getActivity()));
    }
}
