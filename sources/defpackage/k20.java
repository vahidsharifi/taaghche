package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import carbon.widget.ImageView;
import carbon.widget.LinearLayout;
import carbon.widget.TextView;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class k20 extends LinearLayout {
    public ImageView U;
    public TextView V;
    public ImageView W;
    public a a0;

    public interface a {
        void onDismiss();
    }

    public k20(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.carbon_chipStyle);
        n(attributeSet, R.attr.carbon_chipStyle);
    }

    public Drawable getIcon() {
        return this.U.getDrawable();
    }

    public View getIconView() {
        return this.U;
    }

    public String getText() {
        return (String) this.V.getText();
    }

    public View getTitleView() {
        return this.V;
    }

    public final void n(AttributeSet attributeSet, int i) {
        View.inflate(getContext(), R.layout.carbon_chip, this);
        this.V = (TextView) findViewById(R.id.carbon_chipText);
        this.U = (ImageView) findViewById(R.id.carbon_chipIcon);
        ImageView imageView = (ImageView) findViewById(R.id.carbon_chipClose);
        this.W = imageView;
        imageView.setOnClickListener(new i20(this, 0));
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.i, i, R.style.carbon_Chip);
        setCornerRadius(typedArrayObtainStyledAttributes.getDimension(13, 0.0f));
        setText(typedArrayObtainStyledAttributes.getString(6));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0);
        if (resourceId != 0) {
            setIcon(resourceId);
        } else {
            setIconVisible(false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void setIcon(int i) {
        this.U.setImageResource(i);
        setIconVisible(i != 0);
    }

    public void setIconVisible(boolean z) {
        this.U.setVisibility(z ? 0 : 8);
        setPadding(z ? 0 : (int) getResources().getDimension(R.dimen.carbon_chipPadding), getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    public void setOnRemoveListener(a aVar) {
        this.a0 = aVar;
    }

    public void setRemovable(boolean z) {
        this.W.setVisibility(z ? 0 : 8);
        setPadding(getPaddingLeft(), getPaddingTop(), z ? 0 : (int) getResources().getDimension(R.dimen.carbon_chipPadding), getPaddingBottom());
    }

    public void setText(String str) {
        if (str == null) {
            this.V.setVisibility(8);
        } else {
            this.V.setText(str);
            this.V.setVisibility(0);
        }
    }

    public k20(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        n(attributeSet, i);
    }

    public void setIcon(Drawable drawable) {
        this.U.setImageDrawable(drawable);
        setIconVisible(drawable != null);
    }

    public void setText(int i) {
        setText(getResources().getString(i));
    }

    public void setIcon(Bitmap bitmap) {
        this.U.setImageBitmap(bitmap);
        setIconVisible(bitmap != null);
    }
}
