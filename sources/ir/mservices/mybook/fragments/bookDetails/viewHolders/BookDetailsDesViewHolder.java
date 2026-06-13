package ir.mservices.mybook.fragments.bookDetails.viewHolders;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.mc;
import defpackage.qk3;
import defpackage.tn;
import ir.mservices.mybook.R;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.MyEllipsizeTextView;

/* JADX INFO: loaded from: classes2.dex */
public class BookDetailsDesViewHolder extends tn {
    public static final /* synthetic */ int d = 0;
    public MainActivity b;
    public View c;

    @Optional
    @InjectView(R.id.bookDetailsDescTextView)
    public MyEllipsizeTextView descTextView;

    @Optional
    @InjectView(R.id.bookDetailsDescDivider)
    public View divider;

    @Optional
    @InjectView(R.id.bookDetailsDescIcon)
    public ImageView icon;

    @Optional
    @InjectView(R.id.bookDetailsDescTitle)
    public TextView title;

    public BookDetailsDesViewHolder(MainActivity mainActivity, View view) {
        super(view);
        this.c = view;
        this.b = mainActivity;
        ButterKnife.inject(this, view);
        this.descTextView.setMovementMethod(LinkMovementMethod.getInstance());
        mc mcVarB = qk3.b();
        this.descTextView.setTextColor(mcVarB.S(this.b));
        this.divider.setBackgroundColor(mcVarB.u0(this.b));
    }
}
