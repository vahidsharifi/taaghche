package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import carbon.widget.FrameLayout;
import carbon.widget.ImageView;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class iw0 extends LinearLayout {
    public ImageView U;
    public boolean V;
    public FrameLayout W;
    public View a0;

    public iw0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = true;
        n();
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view, int i, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    public final void n() {
        View.inflate(getContext(), R.layout.carbon_expansionpanel, this);
        this.U = (ImageView) findViewById(R.id.carbon_groupExpandedIndicator);
        this.a0 = findViewById(R.id.carbon_expansionPanelHeader);
        this.W = (FrameLayout) findViewById(R.id.carbon_expansionPanelContent);
        setOrientation(1);
        this.a0.setOnClickListener(new hw0(this, 0));
    }

    public void setExpanded(boolean z) {
        this.U.setRotation(z ? 180.0f : 0.0f);
        this.W.setVisibility(z ? 0 : 8);
        this.V = z;
    }

    public iw0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.V = true;
        n();
    }
}
