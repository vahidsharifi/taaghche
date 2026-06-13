package ir.mservices.mybook.adapters.content;

import android.view.View;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.eu3;
import defpackage.mc;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ContentBoxHeaderViewHolder extends eu3 {
    public MainActivity b;
    public View c;

    @Optional
    @InjectView(R.id.headerContentCallToActionPanel)
    public TextView callToActionPanel;

    @Optional
    @InjectView(R.id.headerContentDes)
    public MyEllipsizeTextView des;

    @Optional
    @InjectView(R.id.headerContentSubTitle)
    public TextView subTitle;

    @Optional
    @InjectView(R.id.headerContentTitle)
    public TextView title;

    public ContentBoxHeaderViewHolder(MainActivity mainActivity, View view) {
        this.b = mainActivity;
        this.c = view;
        view.setClickable(true);
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.title.setTextColor(mcVarB.A(this.b));
        this.subTitle.setTextColor(mcVarB.S(this.b));
        this.des.setTextColor(mcVarB.S(this.b));
        this.callToActionPanel.setTextColor(mcVarB.A(this.b));
        this.callToActionPanel.setBackground(mcVarB.N0(this.b));
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.c;
    }
}
