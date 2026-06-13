package carbon.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.MenuBuilder;
import carbon.drawable.DefaultColorStateList;
import carbon.widget.LinearLayout;
import defpackage.cv;
import defpackage.dv;
import defpackage.ev;
import defpackage.fv;
import defpackage.nv;
import defpackage.sq;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class BottomBar extends FrameLayout {
    public static final /* synthetic */ int b0 = 0;
    public LinearLayout U;
    public Menu V;
    public View W;
    public MenuItem.OnMenuItemClickListener a0;

    public BottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View.inflate(context, R.layout.carbon_bottombar, this);
        this.U = (LinearLayout) findViewById(R.id.carbon_bottomBarContent);
    }

    public int getSelectedIndex() {
        View view = this.W;
        if (view == null) {
            return -1;
        }
        return this.U.indexOfChild(view);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        setSelectedIndex(savedState.a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = getSelectedIndex();
        return savedState;
    }

    public final void q(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.carbon_bottomIcon);
        imageView.setSelected(false);
        TextView textView = (TextView) view.findViewById(R.id.carbon_bottomText);
        textView.setSelected(false);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getResources().getDimension(R.dimen.carbon_bottomBarActiveTextSize) / getResources().getDimension(R.dimen.carbon_bottomBarInactiveTextSize), 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new cv(textView, 2));
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((-getResources().getDimension(R.dimen.carbon_1dip)) * 2.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ev(imageView, 2));
        valueAnimatorOfFloat2.start();
    }

    public final void r(View view) {
        this.W = view;
        ImageView imageView = (ImageView) view.findViewById(R.id.carbon_bottomIcon);
        imageView.setSelected(true);
        TextView textView = (TextView) view.findViewById(R.id.carbon_bottomText);
        textView.setSelected(true);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, getResources().getDimension(R.dimen.carbon_bottomBarActiveTextSize) / getResources().getDimension(R.dimen.carbon_bottomBarInactiveTextSize));
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new dv(textView, 3));
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, (-getResources().getDimension(R.dimen.carbon_1dip)) * 2.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new fv(imageView, 2));
        valueAnimatorOfFloat2.start();
    }

    public void setMenu(int i) {
        MenuBuilder menuBuilder = new MenuBuilder(nv.a(getContext()));
        new MenuInflater(getContext()).inflate(i, menuBuilder);
        setMenu(menuBuilder);
    }

    public void setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.a0 = onMenuItemClickListener;
    }

    public void setSelectedIndex(int i) {
        View view = this.W;
        if (view != null) {
            q(view);
        }
        r(this.U.getChildAt(i));
    }

    public static class SavedState implements Parcelable {
        public int a;
        public Parcelable b;
        public static final AnonymousClass1 c = new SavedState() { // from class: carbon.widget.BottomBar.SavedState.1
        };
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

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

        public SavedState() {
            this.b = null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            parcel.writeParcelable(this.b, i);
            parcel.writeInt(this.a);
        }

        public SavedState(Parcelable parcelable) {
            this.b = parcelable == c ? null : parcelable;
        }

        public SavedState(Parcel parcel) {
            Parcelable parcelable = parcel.readParcelable(BottomBar.class.getClassLoader());
            this.b = parcelable == null ? c : parcelable;
            this.a = parcel.readInt();
        }
    }

    public BottomBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View.inflate(context, R.layout.carbon_bottombar, this);
        this.U = (LinearLayout) findViewById(R.id.carbon_bottomBarContent);
    }

    public void setMenu(Menu menu) {
        this.V = menu;
        this.U.removeAllViews();
        this.U.setWeightSum(menu.size());
        for (int i = 0; i < menu.size(); i++) {
            MenuItem item = menu.getItem(i);
            View viewInflate = View.inflate(getContext(), R.layout.carbon_bottombar_item, null);
            viewInflate.setOnClickListener(new sq(this, viewInflate, item, 0));
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.carbon_bottomIcon);
            imageView.setTintList(new DefaultColorStateList(getContext()));
            imageView.setImageDrawable(item.getIcon());
            TextView textView = (TextView) viewInflate.findViewById(R.id.carbon_bottomText);
            textView.setTextColor(new DefaultColorStateList(getContext()));
            textView.setText(item.getTitle());
            this.U.addView(viewInflate, new LinearLayout.b(0, -1, 1.0f));
        }
    }
}
