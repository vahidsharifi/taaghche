package ir.mservices.presentation.views;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import androidx.annotation.Keep;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.content.ContextCompat;
import defpackage.o1;
import defpackage.qk2;
import defpackage.yn2;
import ir.mservices.mybook.R;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"SoonBlockedPrivateApi"})
public final class ActionBarPopupWindow extends PopupWindow {
    public static final Field e;
    public static final boolean f;
    public static DecelerateInterpolator g;
    public static final a h;
    public AnimatorSet a;
    public boolean b;
    public ViewTreeObserver.OnScrollChangedListener c;
    public ViewTreeObserver d;

    public static class ActionBarPopupWindowLayout extends FrameLayout {
        public b a;
        public float b;
        public float c;
        public int d;
        public int e;
        public boolean f;
        public boolean g;
        public HashMap<View, Integer> h;
        public ScrollView i;
        public LinearLayout j;
        public Drawable k;

        public ActionBarPopupWindowLayout(Context context) {
            super(context);
            this.b = 1.0f;
            this.c = 1.0f;
            this.d = 255;
            this.e = 0;
            this.g = ActionBarPopupWindow.f;
            this.h = new HashMap<>();
            Drawable drawableMutate = getResources().getDrawable(R.drawable.popup_fixed).mutate();
            this.k = drawableMutate;
            drawableMutate.setColorFilter(new PorterDuffColorFilter(ContextCompat.getColor(context, R.color.background_color), PorterDuff.Mode.MULTIPLY));
            setPadding(qk2.c(2.0f, context), qk2.c(2.0f, context), qk2.c(2.0f, context), qk2.c(2.0f, context));
            setWillNotDraw(false);
            try {
                ScrollView scrollView = new ScrollView(context);
                this.i = scrollView;
                scrollView.setVerticalScrollBarEnabled(false);
                addView(this.i, new FrameLayout.LayoutParams(-2, -2));
            } catch (Exception e) {
                e.printStackTrace();
            }
            LinearLayout linearLayout = new LinearLayout(context);
            this.j = linearLayout;
            linearLayout.setOrientation(1);
            ScrollView scrollView2 = this.i;
            if (scrollView2 != null) {
                scrollView2.addView(this.j, new FrameLayout.LayoutParams(-2, -2));
            } else {
                addView(this.j, new FrameLayout.LayoutParams(-2, -2));
            }
        }

        public final View a(int i) {
            return this.j.getChildAt(i);
        }

        @Override // android.view.ViewGroup
        public final void addView(View view) {
            this.j.addView(view);
        }

        public final void b(View view) {
            if (this.g) {
                AnimatorSet animatorSet = new AnimatorSet();
                Animator[] animatorArr = new Animator[2];
                animatorArr[0] = ObjectAnimator.ofFloat(view, Key.ALPHA, 0.0f, 1.0f);
                float[] fArr = new float[2];
                fArr[0] = qk2.c(this.f ? 6.0f : -6.0f, getContext());
                fArr[1] = 0.0f;
                animatorArr[1] = ObjectAnimator.ofFloat(view, Key.TRANSLATION_Y, fArr);
                animatorSet.playTogether(animatorArr);
                animatorSet.setDuration(180L);
                animatorSet.setInterpolator(ActionBarPopupWindow.g);
                animatorSet.start();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            ActionBarPopupWindow actionBarPopupWindow;
            b bVar = this.a;
            if (bVar != null) {
                yn2 yn2Var = (yn2) bVar;
                yn2Var.getClass();
                if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (actionBarPopupWindow = yn2Var.a) != null && actionBarPopupWindow.isShowing()) {
                    yn2Var.a.dismiss();
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }

        @Keep
        public int getBackAlpha() {
            return this.d;
        }

        public float getBackScaleX() {
            return this.b;
        }

        public float getBackScaleY() {
            return this.c;
        }

        public int getItemsCount() {
            return this.j.getChildCount();
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            Drawable drawable = this.k;
            if (drawable != null) {
                drawable.setAlpha(this.d);
                getMeasuredHeight();
                if (this.f) {
                    this.k.setBounds(0, (int) ((1.0f - this.c) * getMeasuredHeight()), (int) (getMeasuredWidth() * this.b), getMeasuredHeight());
                } else {
                    this.k.setBounds(0, 0, (int) (getMeasuredWidth() * this.b), (int) (getMeasuredHeight() * this.c));
                }
                this.k.draw(canvas);
            }
        }

        public void setAnimationEnabled(boolean z) {
            this.g = z;
        }

        @Keep
        public void setBackAlpha(int i) {
            this.d = i;
        }

        @Keep
        public void setBackScaleX(float f) {
            this.b = f;
            invalidate();
        }

        @Keep
        public void setBackScaleY(float f) {
            this.c = f;
            if (this.g) {
                int itemsCount = getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    a(i).getVisibility();
                }
                int measuredHeight = getMeasuredHeight() - qk2.c(16.0f, getContext());
                if (this.f) {
                    for (int i2 = this.e; i2 >= 0; i2--) {
                        View viewA = a(i2);
                        if (viewA.getVisibility() == 0) {
                            if (this.h.get(viewA) != null) {
                                if (measuredHeight - (qk2.c(32.0f, getContext()) + (qk2.c(48.0f, getContext()) * r4.intValue())) > measuredHeight * f) {
                                    break;
                                }
                            }
                            this.e = i2 - 1;
                            b(viewA);
                        }
                    }
                } else {
                    for (int i3 = this.e; i3 < itemsCount; i3++) {
                        View viewA2 = a(i3);
                        if (viewA2.getVisibility() == 0) {
                            if (this.h.get(viewA2) != null) {
                                if ((qk2.c(48.0f, getContext()) * (r5.intValue() + 1)) - qk2.c(24.0f, getContext()) > measuredHeight * f) {
                                    break;
                                }
                            }
                            this.e = i3 + 1;
                            b(viewA2);
                        }
                    }
                }
            }
            invalidate();
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            this.k = drawable;
        }

        public void setDispatchKeyEventListener(b bVar) {
            this.a = bVar;
        }

        public void setShowedFromBotton(boolean z) {
            this.f = z;
        }
    }

    public class a implements ViewTreeObserver.OnScrollChangedListener {
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
        }
    }

    public interface b {
    }

    static {
        f = Build.VERSION.SDK_INT >= 18;
        g = new DecelerateInterpolator();
        Field declaredField = null;
        try {
            declaredField = PopupWindow.class.getDeclaredField("mOnScrollChangedListener");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
        e = declaredField;
        h = new a();
    }

    public ActionBarPopupWindow() {
        super(-2, -2);
        this.b = f;
        Field field = e;
        if (field != null) {
            try {
                this.c = (ViewTreeObserver.OnScrollChangedListener) field.get(this);
                field.set(this, h);
            } catch (Exception unused) {
                this.c = null;
            }
        }
    }

    public final void b(View view) {
        if (this.c != null) {
            ViewTreeObserver viewTreeObserver = view.getWindowToken() != null ? view.getViewTreeObserver() : null;
            ViewTreeObserver viewTreeObserver2 = this.d;
            if (viewTreeObserver != viewTreeObserver2) {
                if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                    this.d.removeOnScrollChangedListener(this.c);
                }
                this.d = viewTreeObserver;
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnScrollChangedListener(this.c);
                }
            }
        }
    }

    public final void c() {
        ViewTreeObserver viewTreeObserver;
        if (this.c == null || (viewTreeObserver = this.d) == null) {
            return;
        }
        if (viewTreeObserver.isAlive()) {
            this.d.removeOnScrollChangedListener(this.c);
        }
        this.d = null;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        setFocusable(false);
        if (!this.b) {
            try {
                super.dismiss();
            } catch (Exception unused) {
            }
            c();
            return;
        }
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ActionBarPopupWindowLayout actionBarPopupWindowLayout = (ActionBarPopupWindowLayout) getContentView();
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.a = animatorSet2;
        Animator[] animatorArr = new Animator[2];
        float[] fArr = new float[1];
        fArr[0] = qk2.c(actionBarPopupWindowLayout.f ? 5.0f : -5.0f, actionBarPopupWindowLayout.getContext());
        animatorArr[0] = ObjectAnimator.ofFloat(actionBarPopupWindowLayout, Key.TRANSLATION_Y, fArr);
        animatorArr[1] = ObjectAnimator.ofFloat(actionBarPopupWindowLayout, Key.ALPHA, 0.0f);
        animatorSet2.playTogether(animatorArr);
        this.a.setDuration(150L);
        this.a.addListener(new o1(this));
        this.a.start();
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2) {
        try {
            super.showAsDropDown(view, i, i2);
            b(view);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        super.showAtLocation(view, i, i2, i3);
        c();
    }

    @Override // android.widget.PopupWindow
    public final void update(View view, int i, int i2, int i3, int i4) {
        super.update(view, i, i2, i3, i4);
        b(view);
    }

    @Override // android.widget.PopupWindow
    public final void update(View view, int i, int i2) {
        super.update(view, i, i2);
        b(view);
    }
}
