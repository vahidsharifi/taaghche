package ir.mservices.mybook.viewholder;

import android.view.View;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.eu3;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class GenericItemViewHolder extends eu3 {
    public View b;

    @Optional
    @InjectView(R.id.generic_item_left_subtitle)
    public TextView leftSubTitle;

    @Optional
    @InjectView(R.id.generic_item_left_title)
    public TextView leftTitle;

    @Optional
    @InjectView(R.id.generic_item_right_subtitle)
    public TextView rightSubTitle;

    @Optional
    @InjectView(R.id.generic_item_right_title)
    public TextView rightTitle;

    public GenericItemViewHolder(View view) {
        ButterKnife.inject(this, view);
        qk3.b();
        this.b = view;
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }
}
