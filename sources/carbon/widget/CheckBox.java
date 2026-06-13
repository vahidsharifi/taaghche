package carbon.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import defpackage.b20;
import defpackage.h61;
import defpackage.hv;
import defpackage.p12;
import defpackage.ss;
import defpackage.uy2;

/* JADX INFO: loaded from: classes.dex */
public class CheckBox extends TextView implements Checkable {
    public static final int[] m0 = {R.attr.state_checked};
    public static final int[] n0 = {ir.mservices.mybook.R.attr.carbon_state_indeterminate};
    public Drawable h0;
    public float i0;
    public ss j0;
    public b20.a k0;
    public a l0;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public b20.a a;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            StringBuilder sbA = p12.a("CheckBox.SavedState{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" checked=");
            sbA.append(this.a);
            sbA.append("}");
            return sbA.toString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a.ordinal());
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = b20.a.values()[parcel.readInt()];
        }
    }

    public interface a {
        void a();
    }

    public CheckBox(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.h, R.attr.checkboxStyle, 5), attributeSet, R.attr.checkboxStyle);
        this.k0 = b20.a.UNCHECKED;
        u(attributeSet, R.attr.checkboxStyle);
    }

    @Override // carbon.widget.TextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.h0 != null) {
            this.h0.setState(getDrawableState());
        }
    }

    public ss getButtonGravity() {
        return this.j0;
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        Drawable drawable;
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        return (!v() || (drawable = this.h0) == null) ? compoundPaddingLeft : (int) (drawable.getIntrinsicWidth() + this.i0 + compoundPaddingLeft);
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Drawable drawable;
        int compoundPaddingRight = super.getCompoundPaddingRight();
        return (v() || (drawable = this.h0) == null) ? compoundPaddingRight : (int) (drawable.getIntrinsicWidth() + this.i0 + compoundPaddingRight);
    }

    @Override // android.widget.Checkable
    @ViewDebug.ExportedProperty
    public final boolean isChecked() {
        return this.k0 == b20.a.CHECKED;
    }

    @Override // android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.h0;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // carbon.widget.TextView, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, m0);
        }
        if (this.k0 == b20.a.INDETERMINATE) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, n0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable = this.h0;
        if (drawable != null) {
            int gravity = getGravity() & 112;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int height = gravity != 16 ? gravity != 80 ? 0 : getHeight() - intrinsicHeight : (getHeight() - intrinsicHeight) / 2;
            drawable.setBounds(v() ? getPaddingLeft() : (getWidth() - intrinsicWidth) - getPaddingRight(), height, v() ? getPaddingLeft() + intrinsicWidth : getWidth() - getPaddingRight(), intrinsicHeight + height);
            Drawable background = getBackground();
            if (background != null) {
                boolean z = background instanceof uy2;
            }
        }
        super.onDraw(canvas);
        if (drawable != null) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (scrollX == 0 && scrollY == 0) {
                drawable.draw(canvas);
                return;
            }
            canvas.translate(scrollX, scrollY);
            drawable.draw(canvas);
            canvas.translate(-scrollX, -scrollY);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(CheckBox.class.getName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.a);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.k0;
        return savedState;
    }

    @Override // android.view.View
    public final boolean performClick() {
        toggle();
        a aVar = this.l0;
        if (aVar != null) {
            isChecked();
            aVar.a();
        }
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    public void setButtonDrawable(Drawable drawable) {
        Drawable drawable2 = this.h0;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.h0);
            }
            this.h0 = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                drawable.setVisible(getVisibility() == 0, false);
                setMinHeight(drawable.getIntrinsicHeight());
                w();
            }
        }
    }

    public void setButtonGravity(ss ssVar) {
        this.j0 = ssVar;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setChecked(z ? b20.a.CHECKED : b20.a.UNCHECKED);
    }

    public void setOnCheckedChangeListener(a aVar) {
        this.l0 = aVar;
    }

    @Deprecated
    public void setTint(@Nullable ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        w();
    }

    @Override // carbon.widget.TextView, defpackage.nl3
    public void setTintList(ColorStateList colorStateList) {
        super.setTintList(colorStateList);
        w();
    }

    @Override // carbon.widget.TextView, defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        super.setTintMode(mode);
        w();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    public final void u(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.h, i, ir.mservices.mybook.R.style.carbon_CheckBox);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, ir.mservices.mybook.R.drawable.carbon_defaultdrawable);
        setButtonDrawable(resourceId == ir.mservices.mybook.R.drawable.carbon_defaultdrawable ? !isInEditMode() ? new b20(getContext(), ir.mservices.mybook.R.raw.carbon_checkbox_checked, ir.mservices.mybook.R.raw.carbon_checkbox_unchecked, ir.mservices.mybook.R.raw.carbon_checkbox_filled, new PointF(-0.09f, 0.11f)) : getResources().getDrawable(R.drawable.checkbox_on_background) : ContextCompat.getDrawable(getContext(), resourceId));
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 2) {
                this.i0 = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
            } else if (index == 0) {
                setChecked(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == 3) {
                this.j0 = ss.values()[typedArrayObtainStyledAttributes.getInt(index, 0)];
            }
        }
        hv.o(this, typedArrayObtainStyledAttributes, 4);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean v() {
        if (this.j0 != ss.LEFT) {
            if ((ViewCompat.getLayoutDirection(this) == 1) || this.j0 != ss.START) {
                if (!(ViewCompat.getLayoutDirection(this) == 1) || this.j0 != ss.END) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // carbon.widget.TextView, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.h0;
    }

    public final void w() {
        Drawable drawable = this.h0;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.h0 = drawableMutate;
            ColorStateList colorStateList = this.r;
            if (colorStateList == null || this.s == null) {
                hv.w(drawableMutate, null);
            } else {
                hv.w(drawableMutate, colorStateList);
                hv.y(this.h0, this.s);
            }
            if (this.h0.isStateful()) {
                this.h0.setState(getDrawableState());
            }
        }
    }

    public void setChecked(b20.a aVar) {
        if (this.k0 != aVar) {
            this.k0 = aVar;
            refreshDrawableState();
        }
    }

    @Override // carbon.widget.TextView
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    public CheckBox(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.h, i, 5), attributeSet, i);
        this.k0 = b20.a.UNCHECKED;
        u(attributeSet, i);
    }
}
