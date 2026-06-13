package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import carbon.widget.Button;
import carbon.widget.EditText;
import carbon.widget.LinearLayout;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class ip0 extends PopupWindow {
    public EditText a;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ip0.super.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ MenuItem a;

        public b(MenuItem menuItem) {
            this.a = menuItem;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ip0.this.a.onTextContextMenuItem(this.a.getItemId());
            ip0.this.dismiss();
        }
    }

    public ip0(Context context) {
        super(LayoutInflater.from(context).inflate(R.layout.carbon_editormenu, (ViewGroup) null, false));
        getContentView().setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(android.R.color.transparent)));
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(0);
        setClippingEnabled(false);
    }

    public final void b() {
        super.dismiss();
    }

    public final void c(MenuItem menuItem, Button button) {
        if (menuItem == null) {
            button.setVisibility(8);
            return;
        }
        button.setText(menuItem.getTitle());
        button.setOnClickListener(new b(menuItem));
        button.setVisibility(0);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        LinearLayout linearLayout = (LinearLayout) getContentView().findViewById(R.id.carbon_menuContainer);
        linearLayout.setVisibility(4);
        linearLayout.getAnimator().addListener(new a());
    }

    @Override // android.widget.PopupWindow
    public final void update() {
        if (this.a == null) {
            return;
        }
        Resources resources = getContentView().getContext().getResources();
        int dimension = (int) resources.getDimension(R.dimen.carbon_padding);
        int dimension2 = (int) resources.getDimension(R.dimen.carbon_menuHeight);
        this.a.getWindowVisibleDisplayFrame(new Rect());
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        LinearLayout linearLayout = (LinearLayout) getContentView().findViewById(R.id.carbon_menuContent);
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(dimension2, 1073741824));
        int i = iArr[0] - dimension;
        int i2 = dimension * 2;
        update(i, (iArr[1] - i2) - linearLayout.getMeasuredHeight(), linearLayout.getMeasuredWidth() + i2, linearLayout.getMeasuredHeight() + i2);
        super.update();
    }
}
