package ir.mservices.mybook.viewholder;

import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import defpackage.eu3;
import defpackage.mc;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class DropDownMenueHolder extends eu3 {
    public View b;

    @Optional
    @InjectView(R.id.dropDownImage)
    public ImageView image;

    @Optional
    @InjectView(R.id.dropDownTitle)
    public TextView title;

    public DropDownMenueHolder(View view) {
        this.b = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        View view2 = this.b;
        view2.setBackgroundColor(mcVarB.S1(view2.getContext()));
        this.title.setTextColor(mcVarB.Q1(this.b.getContext()));
        this.image.setColorFilter(mcVarB.Q1(this.b.getContext()));
    }

    @Override // defpackage.eu3
    public final View a() {
        return this.b;
    }

    public final void b(String str, int i) {
        ContextCompat.getColor(this.b.getContext(), R.color.text_primary);
        this.title.setText(str);
        this.image.setImageResource(i);
    }
}
