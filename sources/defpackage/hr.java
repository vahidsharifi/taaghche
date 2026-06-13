package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.LinearLayout;
import carbon.widget.RecyclerView;
import carbon.widget.TextView;
import ir.mservices.mybook.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class hr extends LinearLayout {
    public k22 U;
    public TextView V;
    public RecyclerView W;
    public a a0;

    public enum a {
        List,
        /* JADX INFO: Fake field, exist only in values array */
        Grid
    }

    public hr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a0 = a.List;
        n();
    }

    public Menu getMenu() {
        return this.U;
    }

    public a getStyle() {
        return this.a0;
    }

    public final void n() {
        View.inflate(getContext(), R.layout.carbon_bottomsheet, this);
        setOrientation(1);
        this.V = (TextView) findViewById(R.id.carbon_bottomSheetTitle);
        this.W = (RecyclerView) findViewById(R.id.carbon_bottomSheetRecycler);
    }

    public final void o() {
        a aVar = a.List;
        if (this.U == null) {
            return;
        }
        this.W.setLayoutManager(this.a0 == aVar ? new LinearLayoutManager(getContext()) : new GridLayoutManager(getContext(), 3));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.U.d());
        if (this.a0 == aVar) {
            int i = 0;
            while (i < arrayList.size() - 1) {
                int i2 = i + 1;
                if (((MenuItem) arrayList.get(i)).getGroupId() != ((MenuItem) arrayList.get(i2)).getGroupId()) {
                    arrayList.add(i2, new bm0());
                    i = i2;
                }
                i++;
            }
            arrayList.add(new wd2(getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf)));
        }
        uz2 uz2Var = new uz2(n22.class, this.a0 == aVar ? fr.b : gr.a);
        uz2Var.d(wd2.class, dr.b);
        uz2Var.d(bm0.class, er.a);
        uz2Var.c(arrayList);
        this.W.setAdapter(uz2Var);
    }

    public void setMenu(int i) {
        this.U = hv.e(getContext(), i);
        o();
    }

    public void setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
    }

    public void setStyle(a aVar) {
        this.a0 = aVar;
        o();
    }

    public void setTitle(String str) {
        this.V.setText(str);
        this.V.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        o();
    }

    public void setMenu(Menu menu) {
        this.U = hv.f(getContext(), menu);
        o();
    }

    public hr(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a0 = a.List;
        n();
    }
}
