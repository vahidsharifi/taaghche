package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.eq;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bq extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public String a;
    public String b;
    public MainActivity c;
    public qm d;
    public pk0 e;
    public ArrayList<jp> f = new ArrayList<>();

    public bq(MainActivity mainActivity, qm qmVar) {
        this.c = mainActivity;
        b(qmVar, false, null, this.a, this.b);
    }

    public final void b(qm qmVar, boolean z, pk0 pk0Var, String str, String str2) {
        this.e = pk0Var;
        this.d = qmVar == null ? new qm() : qmVar;
        if (str == null) {
            str = "";
        }
        this.a = str;
        if (str2 == null) {
            str2 = "";
        }
        this.b = str2;
        List listAsList = Arrays.asList(qmVar.getBooks());
        List listAsList2 = Arrays.asList(qmVar.getSecondRowbooks());
        ArrayList<jp> arrayList = new ArrayList<>();
        arrayList.addAll(listAsList);
        arrayList.addAll(listAsList2);
        this.f = arrayList;
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        qm qmVar = this.d;
        if (qmVar == null) {
            return 0;
        }
        return Math.max(qmVar.getBooks().length, this.d.getSecondRowbooks().length);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        jp jpVar = this.d.getBooks().length > i ? this.d.getBooks()[i] : null;
        jp jpVar2 = this.d.getSecondRowbooks().length > i ? this.d.getSecondRowbooks()[i] : null;
        eq eqVar = (eq) viewHolder;
        ArrayList<jp> arrayList = this.f;
        qm qmVar = this.d;
        boolean z = qmVar.hasTextbook;
        boolean z2 = qmVar.showPrice;
        boolean z3 = qmVar.hasOffInFirstRow;
        boolean z4 = qmVar.hasOffInSecondRow;
        pk0 pk0Var = this.e;
        String str = this.b;
        if (jpVar != null) {
            eq.a aVar = eqVar.b;
            int iIndexOf = arrayList.indexOf(jpVar);
            i2 = 0;
            eq.a.a(aVar, arrayList, iIndexOf, z2, z3, pk0Var, str);
            eqVar.b.a.setVisibility(0);
        } else {
            i2 = 0;
            eqVar.b.a.setVisibility(8);
        }
        if (jpVar2 == null) {
            eqVar.c.a.setVisibility(8);
        } else {
            eq.a.a(eqVar.c, arrayList, arrayList.indexOf(jpVar2), z2, z4, pk0Var, str);
            eqVar.c.a.setVisibility(i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new eq(this.c, LayoutInflater.from(this.c).inflate(R.layout.item_tow_row_column, viewGroup, false));
    }
}
