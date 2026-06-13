package ir.mservices.mybook.viewholder;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.eu3;
import defpackage.iq;
import defpackage.mc;
import defpackage.qk2;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class BoxHeaderViewHolder extends eu3 {
    public View b;

    @Optional
    @InjectView(R.id.tagTitle)
    public TextView more;

    @Optional
    @InjectView(R.id.itemBoxHeaderSubTitle)
    public TextView subTitle;

    @Optional
    @InjectView(R.id.itemBoxHeaderTitle)
    public TextView title;

    public BoxHeaderViewHolder(View view) {
        this.b = view;
        ButterKnife.inject(this, view);
        view.setClickable(true);
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }

    public final void b(iq iqVar, mc mcVar) {
        String str = iqVar.backgroundConfig.whiteColor;
        int headerColor = iqVar.getHeaderColor(this.b, iqVar, mcVar);
        this.b.setBackgroundColor(headerColor);
        if (qk2.t(headerColor)) {
            TextView textView = this.title;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.white));
            this.subTitle.setTextColor(ContextCompat.getColor(this.title.getContext(), R.color.text_light_third));
            this.more.setTextColor(ContextCompat.getColor(this.title.getContext(), R.color.text_light_secondary));
        } else {
            this.title.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            this.subTitle.setTextColor(ContextCompat.getColor(this.title.getContext(), R.color.text_third));
            this.more.setTextColor(ContextCompat.getColor(this.title.getContext(), R.color.text_secondary));
        }
        if (iqVar.getDestination().type == 0) {
            this.b.setEnabled(false);
            this.more.setVisibility(8);
            return;
        }
        this.b.setEnabled(true);
        this.more.setVisibility(0);
        if (qk2.t(headerColor)) {
            Drawable drawable = ContextCompat.getDrawable(this.b.getContext(), R.drawable.ic_arrow_left_black);
            DrawableCompat.setTint(DrawableCompat.wrap(drawable), ContextCompat.getColor(this.b.getContext(), R.color.white));
            this.more.setTextNormally(qk2.l(this.b.getContext(), this.b.getContext().getResources().getString(R.string.more), drawable));
        } else {
            Drawable drawable2 = ContextCompat.getDrawable(this.b.getContext(), R.drawable.ic_arrow_left_black);
            DrawableCompat.setTint(DrawableCompat.wrap(drawable2), ViewCompat.MEASURED_STATE_MASK);
            this.more.setTextNormally(qk2.l(this.b.getContext(), this.b.getContext().getResources().getString(R.string.more), drawable2));
        }
    }
}
