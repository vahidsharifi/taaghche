package ir.mservices.mybook.adapters.miniBannerBox;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.ButterKnife;
import butterknife.InjectView;
import butterknife.Optional;
import carbon.widget.ImageView;
import defpackage.mc;
import defpackage.qk3;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class MiniBannerBoxRecyclerHolder extends RecyclerView.ViewHolder {
    public View a;

    @Optional
    @InjectView(R.id.miniBannerBoxImageDes)
    public TextView des;

    @Optional
    @InjectView(R.id.miniBannerBoxImageView)
    public ImageView image;

    @Optional
    @InjectView(R.id.miniBannerBoxImageTitle)
    public TextView title;

    public MiniBannerBoxRecyclerHolder(@NonNull View view) {
        super(view);
        this.a = view;
        ButterKnife.inject(this, view);
        mc mcVarB = qk3.b();
        this.title.setTextColor(mcVarB.A(this.a.getContext()));
        this.des.setTextColor(mcVarB.S(this.a.getContext()));
    }
}
