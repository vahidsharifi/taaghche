package defpackage;

import android.widget.Toast;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.generics.base.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zy extends ia1 {
    public static final /* synthetic */ int q = 0;
    public xx2 p;

    @Override // ir.taaghche.generics.base.d
    public final void A2(mc mcVar) {
    }

    public final void C2(int i) {
        if (i == 1) {
            ((MainActivity) getActivity()).x0(false, false);
        } else if (i == 0) {
            ((MainActivity) getActivity()).x0(true, false);
        }
        Toast.makeText(getActivity(), getString(R.string.change_currency_unit_done), 0).show();
    }

    @Override // ir.taaghche.generics.base.d
    public final List<d.a> y2() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new d.C0154d(getContext().getResources().getString(R.string.tooman), !this.p.e(), new yy(this, i)));
        arrayList.add(new d.C0154d(this.p.d(), this.p.e(), new xy(this, i)));
        return arrayList;
    }
}
