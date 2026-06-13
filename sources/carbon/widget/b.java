package carbon.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.Display;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.RecyclerView;
import carbon.widget.b;
import defpackage.ia0;
import defpackage.k22;
import defpackage.n22;
import defpackage.nv;
import defpackage.q6;
import defpackage.qz0;
import defpackage.uz2;
import defpackage.ws2;
import defpackage.x6;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public final class b extends PopupWindow {
    public final Handler a;
    public final RecyclerView b;
    public k22 c;
    public MenuItem.OnMenuItemClickListener d;
    public View e;
    public uz2<n22> f;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            b.this.a();
        }
    }

    public b(Context context) {
        super(new RecyclerView(nv.a(context)), -2, -2);
        RecyclerView recyclerView = (RecyclerView) getContentView();
        this.b = recyclerView;
        recyclerView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setPadding(0, recyclerView.getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf), 0, recyclerView.getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf));
        recyclerView.setOutAnimator(q6.b());
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(android.R.color.transparent)));
        setTouchable(true);
        setFocusable(true);
        setOutsideTouchable(true);
        setAnimationStyle(0);
        setClippingEnabled(false);
        this.a = new Handler();
    }

    public final void a() {
        super.dismiss();
    }

    public final void b() {
        int[] iArr = new int[2];
        this.e.getLocationOnScreen(iArr);
        Display defaultDisplay = ((WindowManager) this.e.getContext().getSystemService("window")).getDefaultDisplay();
        boolean z = iArr[0] < (this.e.getWidth() + defaultDisplay.getWidth()) - iArr[0];
        boolean z2 = iArr[1] < (this.e.getHeight() + defaultDisplay.getHeight()) - iArr[1];
        uz2<n22> uz2Var = new uz2<>(n22.class, z ? ia0.a : x6.c);
        this.f = uz2Var;
        this.b.setAdapter(uz2Var);
        this.f.c(this.c.d());
        this.f.notifyDataSetChanged();
        this.f.a = new RecyclerView.b() { // from class: pz0
            @Override // carbon.widget.RecyclerView.b
            public final void a(Object obj, int i) {
                b bVar = this.a;
                MenuItem.OnMenuItemClickListener onMenuItemClickListener = bVar.d;
                if (onMenuItemClickListener != null) {
                    onMenuItemClickListener.onMenuItemClick(bVar.c.getItem(i));
                }
                bVar.dismiss();
            }
        };
        this.b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        showAtLocation(this.e, 51, 0, 0);
        boolean z3 = !z;
        if (z3 && z2) {
            update(this.e.getWidth() + (iArr[0] - this.b.getMeasuredWidth()), this.e.getHeight() + iArr[1], this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
        } else {
            boolean z4 = !z2;
            if (z3 && z4) {
                update(this.e.getWidth() + (iArr[0] - this.b.getMeasuredWidth()), iArr[1] - this.b.getMeasuredHeight(), this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
            } else if (z && z4) {
                update(iArr[0], iArr[1] - this.b.getMeasuredHeight(), this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
            } else {
                update(iArr[0], this.e.getHeight() + iArr[1], this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
            }
        }
        for (int i = 0; i < this.b.getChildCount(); i++) {
            LinearLayout linearLayout = (LinearLayout) this.b.getChildAt(i);
            linearLayout.setVisibility(4);
            this.a.postDelayed(new qz0(linearLayout, 0), z2 ? i * 50 : ((this.c.size() - 1) - i) * 50);
        }
        this.b.setAlpha(1.0f);
        this.b.setVisibility(0);
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        Animator animator;
        RecyclerView recyclerView = this.b;
        if (recyclerView.getVisibility() == 0 || recyclerView.H != null) {
            Animator animator2 = recyclerView.H;
            if (animator2 != null) {
                animator2.cancel();
            }
            Animator animator3 = recyclerView.G;
            if (animator3 == null) {
                recyclerView.setVisibility(4);
                animator = null;
                animator.addListener(new a());
            } else {
                recyclerView.H = animator3;
                animator3.addListener(new ws2(recyclerView));
                recyclerView.H.start();
            }
        } else {
            recyclerView.setVisibility(4);
        }
        animator = recyclerView.H;
        animator.addListener(new a());
    }
}
