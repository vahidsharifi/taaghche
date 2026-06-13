package ir.mservices.presentation.purchase;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import defpackage.bj;
import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;

/* JADX INFO: loaded from: classes3.dex */
public class InfinityRowBtnProgressBar extends bj {
    public int V;
    public ImageView W;
    public TextView a0;
    public ImageView b0;
    public View c0;

    public InfinityRowBtnProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
    }

    @Override // defpackage.bj
    public final void c() {
        this.c0.setVisibility(8);
        this.a0.setVisibility(0);
        this.W.setVisibility(0);
        this.b0.setVisibility(0);
        this.V = 3;
    }

    @Override // defpackage.bj
    public int getState() {
        return this.V;
    }

    @Override // defpackage.bj
    public final void q() {
        w();
    }

    @Override // defpackage.bj
    public final void s(Context context) {
        View viewInflate = bj.U.inflate(R.layout.infinity_row_btn, (ViewGroup) this, false);
        this.c0 = viewInflate.findViewById(R.id.progressbar);
        this.b0 = (ImageView) viewInflate.findViewById(R.id.imageView4);
        this.a0 = (TextView) viewInflate.findViewById(R.id.download_from_infinity_title);
        this.W = (ImageView) viewInflate.findViewById(R.id.imageView5);
        addView(viewInflate);
        w();
    }

    @Override // defpackage.bj
    public void setProgress(int i) {
        w();
    }

    public void setTextColors(int i) {
        this.c0.setBackgroundColor(i);
        this.a0.setTextColor(i);
        this.W.setColorFilter(i);
        this.b0.setColorFilter(i);
    }

    @Override // defpackage.bj
    public final void t() {
        w();
    }

    @Override // defpackage.bj
    public final void u() {
        this.c0.setVisibility(8);
        this.a0.setVisibility(0);
        this.W.setVisibility(0);
        this.b0.setVisibility(0);
        this.V = 2;
    }

    @Override // defpackage.bj
    public final void v() {
        c();
        this.V = 5;
    }

    @Override // defpackage.bj
    public final void w() {
        this.c0.setVisibility(8);
        this.a0.setVisibility(0);
        this.W.setVisibility(0);
        this.b0.setVisibility(0);
        this.V = 0;
    }

    @Override // defpackage.bj
    public final void x() {
        this.c0.setVisibility(0);
        this.a0.setVisibility(8);
        this.W.setVisibility(8);
        this.b0.setVisibility(8);
        this.V = 1;
    }

    public InfinityRowBtnProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.V = 0;
    }
}
