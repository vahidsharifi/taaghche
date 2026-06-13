package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import carbon.widget.DropDown;
import carbon.widget.LinearLayout;
import carbon.widget.TableView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class xi3 extends LinearLayout {
    public TableView U;
    public LinearLayout V;
    public View W;

    public xi3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        n();
    }

    public View getFooter() {
        return this.W;
    }

    public View getHeader() {
        return this.V;
    }

    public TableView getTableView() {
        return this.U;
    }

    public final void n() {
        View.inflate(getContext(), R.layout.carbon_tablelayout, this);
        setOrientation(1);
        this.V = (LinearLayout) findViewById(R.id.carbon_tableHeader);
        this.U = (TableView) findViewById(R.id.carbon_table);
        this.W = findViewById(R.id.carbon_tableFooter);
        ((DropDown) findViewById(R.id.carbon_tableRowNumber)).setItems(new String[]{"10", "20", "50"});
    }

    public void setAdapter(TableView.a aVar) {
        this.U.setAdapter(null);
        this.V.removeAllViews();
        throw null;
    }

    public xi3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        n();
    }
}
