package defpackage;

import android.os.Bundle;
import androidx.annotation.Nullable;
import ir.mservices.mybook.R;
import ir.taaghche.generics.base.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class lp0 extends db1 {
    public static final /* synthetic */ int s = 0;
    public qs1 p;
    public a q;
    public oi3 r;

    public interface a extends Serializable {
        void W(qs1 qs1Var);
    }

    @Override // ir.taaghche.generics.base.d
    public final void A2(mc mcVar) {
    }

    @Override // ir.taaghche.generics.base.d, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.p = (qs1) arguments.getSerializable("USER_CATEGORY");
            this.q = (a) arguments.getSerializable("ON_DELETE");
        }
    }

    @Override // ir.taaghche.generics.base.d
    public final String w2() {
        qs1 qs1Var = this.p;
        if (qs1Var == null && je0.u(qs1Var.getTitle())) {
            return null;
        }
        if (qk2.a(this.p.getTitle())) {
            return this.p.getTitle();
        }
        return this.p.getTitle() + " - " + tf3.a(this.p.getBookCount()) + " " + getString(R.string.book);
    }

    @Override // ir.taaghche.generics.base.d
    public final List<d.a> y2() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d.e(getString(R.string.rename_userCategory), new jp0(this, 0)));
        arrayList.add(new d.e(getString(R.string.delete_user_category), new i20(this, 1)));
        return arrayList;
    }
}
