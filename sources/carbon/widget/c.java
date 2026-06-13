package carbon.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.RecyclerView;
import defpackage.a70;
import defpackage.bm0;
import defpackage.d7;
import defpackage.e7;
import defpackage.hv;
import defpackage.k22;
import defpackage.n22;
import defpackage.s6;
import defpackage.uz2;
import defpackage.wd2;
import ir.mservices.mybook.R;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c extends RecyclerView {
    public static final /* synthetic */ int h0 = 0;
    public RecyclerView.b f0;
    public k22 g0;

    public class a implements Serializable {
    }

    public class b implements a70<a> {
        @Override // defpackage.a70
        public final /* bridge */ /* synthetic */ void a(a aVar) {
        }

        @Override // defpackage.a70
        public final View getView() {
            return null;
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutManager(new LinearLayoutManager(getContext()));
    }

    private void setMenuInternal(k22 k22Var) {
        this.g0 = k22Var;
        uz2 uz2Var = new uz2(n22.class, s6.b);
        uz2Var.d(wd2.class, e7.d);
        uz2Var.d(bm0.class, d7.e);
        setAdapter(uz2Var);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(k22Var.d());
        int i = 0;
        while (i < arrayList.size() - 1) {
            int i2 = i + 1;
            if (((MenuItem) arrayList.get(i)).getGroupId() != ((MenuItem) arrayList.get(i2)).getGroupId()) {
                arrayList.add(i2, new bm0());
                i = i2;
            }
            i++;
        }
        arrayList.add(0, new wd2(getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf)));
        arrayList.add(new wd2(getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf)));
        ((uz2) getAdapter()).c(arrayList);
    }

    public Menu getMenu() {
        return this.g0;
    }

    public void setMenu(int i) {
        setMenuInternal(hv.e(getContext(), i));
    }

    public void setOnItemClickedListener(RecyclerView.b bVar) {
        this.f0 = bVar;
    }

    public void setMenu(Menu menu) {
        setMenuInternal(hv.f(getContext(), menu));
    }

    public c(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setLayoutManager(new LinearLayoutManager(getContext()));
    }
}
