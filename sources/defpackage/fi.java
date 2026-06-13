package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import carbon.widget.ImageView;
import carbon.widget.LinearLayout;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class fi extends LinearLayout {
    public final LinearLayout U;
    public final View V;
    public boolean W;
    public final ImageView a0;
    public final TextView b0;

    public fi(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(getContext(), R.layout.carbon_banner, this);
        this.W = true;
        View viewFindViewById = findViewById(R.id.carbon_banner_buttons);
        kb.b(viewFindViewById, "findViewById(R.id.carbon_banner_buttons)");
        this.U = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.carbon_banner_content);
        kb.b(viewFindViewById2, "findViewById(R.id.carbon_banner_content)");
        this.V = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.carbon_bannerIcon);
        kb.b(viewFindViewById3, "findViewById(R.id.carbon_bannerIcon)");
        this.a0 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.carbon_bannerText);
        kb.b(viewFindViewById4, "findViewById(R.id.carbon_bannerText)");
        this.b0 = (TextView) viewFindViewById4;
        n(attributeSet);
    }

    private final void setIcon(Drawable drawable) {
        this.a0.setVisibility(drawable == null ? 8 : 0);
        this.a0.setImageDrawable(drawable);
    }

    private final void setText(String str) {
        TextView textView = this.b0;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!this.W) {
            super.addView(view, i, layoutParams);
            return;
        }
        if (view instanceof Button) {
            LinearLayout.b bVar = new LinearLayout.b();
            if (this.U.getChildCount() > 0) {
                ((LinearLayout.LayoutParams) bVar).topMargin = getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf);
                if (Build.VERSION.SDK_INT >= 17) {
                    bVar.setMarginStart(getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf));
                }
                ((LinearLayout.LayoutParams) bVar).leftMargin = getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf);
            }
            this.U.addView(view, i, bVar);
        }
    }

    public final void n(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.e);
        setIcon(typedArrayObtainStyledAttributes.getDrawable(1));
        setText(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // carbon.widget.LinearLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.U.getWidth() > getWidth() - this.V.getWidth()) {
            this.U.getLayoutParams().width = -1;
            super.onMeasure(i, i2);
        }
        if (this.U.getWidth() >= getWidth()) {
            this.U.setOrientation(1);
            super.onMeasure(i, i2);
        }
    }

    public fi(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(getContext(), R.layout.carbon_banner, this);
        this.W = true;
        View viewFindViewById = findViewById(R.id.carbon_banner_buttons);
        kb.b(viewFindViewById, "findViewById(R.id.carbon_banner_buttons)");
        this.U = (carbon.widget.LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.carbon_banner_content);
        kb.b(viewFindViewById2, "findViewById(R.id.carbon_banner_content)");
        this.V = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.carbon_bannerIcon);
        kb.b(viewFindViewById3, "findViewById(R.id.carbon_bannerIcon)");
        this.a0 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.carbon_bannerText);
        kb.b(viewFindViewById4, "findViewById(R.id.carbon_bannerText)");
        this.b0 = (TextView) viewFindViewById4;
        n(attributeSet);
    }
}
