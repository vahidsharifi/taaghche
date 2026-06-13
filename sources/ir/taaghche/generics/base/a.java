package ir.taaghche.generics.base;

import android.app.Dialog;
import android.os.Bundle;
import defpackage.fa1;
import defpackage.mc;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a extends fa1 {
    public ArrayList<d.a> p;

    @Override // ir.taaghche.generics.base.d
    public final void A2(mc mcVar) {
    }

    @Override // ir.taaghche.generics.base.d, com.google.android.material.bottomsheet.b, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        this.p = (ArrayList) getArguments().getSerializable("BUNDLE_ITEM_LIST");
        return super.onCreateDialog(bundle);
    }

    @Override // ir.taaghche.generics.base.d
    public final List<d.a> y2() {
        return this.p;
    }
}
