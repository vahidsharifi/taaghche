package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes2.dex */
public final class n30 extends ak<o30> {
    public static final /* synthetic */ int m = 0;

    public n30(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    @Override // defpackage.ak
    public final bk a(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new o30(context, attributeSet);
    }

    public int getIndicatorDirection() {
        return ((o30) this.a).i;
    }

    @Px
    public int getIndicatorInset() {
        return ((o30) this.a).h;
    }

    @Px
    public int getIndicatorSize() {
        return ((o30) this.a).g;
    }

    public void setIndicatorDirection(int i) {
        ((o30) this.a).i = i;
        invalidate();
    }

    public void setIndicatorInset(@Px int i) {
        S s = this.a;
        if (((o30) s).h != i) {
            ((o30) s).h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(@Px int i) {
        int iMax = Math.max(i, getTrackThickness() * 2);
        S s = this.a;
        if (((o30) s).g != iMax) {
            ((o30) s).g = iMax;
            ((o30) s).getClass();
            invalidate();
        }
    }

    @Override // defpackage.ak
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((o30) this.a).getClass();
    }

    public n30(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        Context context2 = getContext();
        o30 o30Var = (o30) this.a;
        setIndeterminateDrawable(new uh1(context2, o30Var, new h30(o30Var), new l30(o30Var)));
        Context context3 = getContext();
        o30 o30Var2 = (o30) this.a;
        setProgressDrawable(new qk0(context3, o30Var2, new h30(o30Var2)));
    }
}
