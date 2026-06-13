package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class p63 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public View a;
    public TextView b;

    public p63(View view) {
        super(view);
        this.a = view;
        View viewFindViewById = view.findViewById(R.id.txtTitle);
        kb.e(viewFindViewById, "view.findViewById(R.id.txtTitle)");
        this.b = (TextView) viewFindViewById;
    }
}
