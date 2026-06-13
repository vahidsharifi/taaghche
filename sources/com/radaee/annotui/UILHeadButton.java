package com.radaee.annotui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class UILHeadButton extends Button {
    private static float ms_density = -1.0f;
    private LinearLayout m_layout;
    private Paint m_paint_fill;
    private Paint m_paint_stroke;
    private UIAnnotPop m_popup;
    private int m_style;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UILHeadButton.this.setStyle(((UILHeadView) view).getStyle());
            UILHeadButton.this.m_popup.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (UILHeadButton.this.m_popup.isShowing()) {
                return;
            }
            int[] iArr = new int[2];
            UILHeadButton.this.getLocationInWindow(iArr);
            UIAnnotPop uIAnnotPop = UILHeadButton.this.m_popup;
            UILHeadButton uILHeadButton = UILHeadButton.this;
            uIAnnotPop.show(uILHeadButton, UILHeadButton.this.Dp2Px(10.0f) + uILHeadButton.getWidth() + iArr[0], iArr[1]);
        }
    }

    public UILHeadButton(Context context) {
        super(context);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Dp2Px(float f) {
        if (ms_density < 0.0f) {
            ms_density = getContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f * ms_density) + 0.5f);
    }

    private int Px2Dp(float f) {
        if (ms_density < 0.0f) {
            ms_density = getContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f / ms_density) + 0.5f);
    }

    private void init() {
        setBackgroundColor(-1);
        Paint paint = new Paint();
        this.m_paint_stroke = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.m_paint_stroke.setStrokeWidth(Dp2Px(1.0f));
        this.m_paint_stroke.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint2 = new Paint();
        this.m_paint_fill = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.m_paint_fill.setColor(-8355712);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.pop_lhead, (ViewGroup) null);
        this.m_layout = linearLayout;
        a aVar = new a();
        ((UILHeadView) linearLayout.findViewById(R.id.vw_lhead0)).setOnClickListener(aVar);
        UILHeadView uILHeadView = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead1);
        uILHeadView.setStyle(1);
        uILHeadView.setOnClickListener(aVar);
        UILHeadView uILHeadView2 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead2);
        uILHeadView2.setStyle(2);
        uILHeadView2.setOnClickListener(aVar);
        UILHeadView uILHeadView3 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead3);
        uILHeadView3.setStyle(3);
        uILHeadView3.setOnClickListener(aVar);
        UILHeadView uILHeadView4 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead4);
        uILHeadView4.setStyle(4);
        uILHeadView4.setOnClickListener(aVar);
        UILHeadView uILHeadView5 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead5);
        uILHeadView5.setStyle(5);
        uILHeadView5.setOnClickListener(aVar);
        UILHeadView uILHeadView6 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead6);
        uILHeadView6.setStyle(6);
        uILHeadView6.setOnClickListener(aVar);
        UILHeadView uILHeadView7 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead7);
        uILHeadView7.setStyle(7);
        uILHeadView7.setOnClickListener(aVar);
        UILHeadView uILHeadView8 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead8);
        uILHeadView8.setStyle(8);
        uILHeadView8.setOnClickListener(aVar);
        UILHeadView uILHeadView9 = (UILHeadView) this.m_layout.findViewById(R.id.vw_lhead9);
        uILHeadView9.setStyle(9);
        uILHeadView9.setOnClickListener(aVar);
        UIAnnotPop uIAnnotPop = new UIAnnotPop(this.m_layout, Dp2Px(120.0f), Dp2Px(this.m_layout.getChildCount() * 30));
        this.m_popup = uIAnnotPop;
        uIAnnotPop.setFocusable(true);
        this.m_popup.setTouchable(true);
        this.m_popup.setBackgroundDrawable(new ColorDrawable(0));
        setOnClickListener(new b());
    }

    public int getStyle() {
        return this.m_style;
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float fDp2Px = Dp2Px(1.0f);
        float f = 8.0f * fDp2Px;
        float width = getWidth() - fDp2Px;
        float height = getHeight() * 0.5f;
        canvas.drawLine(f, height, width, height, this.m_paint_stroke);
        Path path = new Path();
        switch (this.m_style) {
            case 1:
                canvas.drawLine(f + Dp2Px(8.66f), height - Dp2Px(2.5f), f, height, this.m_paint_stroke);
                canvas.drawLine(f, height, f + Dp2Px(8.66f), height + Dp2Px(2.5f), this.m_paint_stroke);
                break;
            case 2:
                path.moveTo(Dp2Px(8.66f) + f, height - Dp2Px(2.5f));
                path.lineTo(f, height);
                path.lineTo(f + Dp2Px(8.66f), height + Dp2Px(2.5f));
                path.close();
                canvas.drawPath(path, this.m_paint_fill);
                canvas.drawPath(path, this.m_paint_stroke);
                break;
            case 3:
                RectF rectF = new RectF(f - Dp2Px(5.0f), height - Dp2Px(5.0f), f + Dp2Px(5.0f), height + Dp2Px(5.0f));
                canvas.drawRect(rectF, this.m_paint_fill);
                canvas.drawRect(rectF, this.m_paint_stroke);
                break;
            case 4:
                canvas.drawCircle(f, height, Dp2Px(5.0f), this.m_paint_fill);
                canvas.drawCircle(f, height, Dp2Px(5.0f), this.m_paint_stroke);
                break;
            case 5:
                canvas.drawLine(f, height - Dp2Px(5.0f), f, height + Dp2Px(5.0f), this.m_paint_stroke);
                break;
            case 6:
                path.moveTo(f - Dp2Px(3.535f), height);
                path.lineTo(f, height - Dp2Px(3.535f));
                path.lineTo(Dp2Px(3.535f) + f, height);
                path.lineTo(f, height + Dp2Px(3.535f));
                path.close();
                canvas.drawPath(path, this.m_paint_fill);
                canvas.drawPath(path, this.m_paint_stroke);
                break;
            case 7:
                canvas.drawLine(f - Dp2Px(8.66f), height - Dp2Px(2.5f), f, height, this.m_paint_stroke);
                canvas.drawLine(f, height, f - Dp2Px(8.66f), height + Dp2Px(2.5f), this.m_paint_stroke);
                break;
            case 8:
                path.moveTo(f - Dp2Px(8.66f), height - Dp2Px(2.5f));
                path.lineTo(f, height);
                path.lineTo(f - Dp2Px(8.66f), height + Dp2Px(2.5f));
                path.close();
                canvas.drawPath(path, this.m_paint_fill);
                canvas.drawPath(path, this.m_paint_stroke);
                break;
            case 9:
                canvas.drawLine(f + Dp2Px(2.5f), height - Dp2Px(4.33f), f - Dp2Px(2.5f), height + Dp2Px(4.33f), this.m_paint_stroke);
                break;
        }
    }

    public void setStyle(int i) {
        this.m_style = i;
        invalidate();
    }

    public UILHeadButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }
}
