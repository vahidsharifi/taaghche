package com.radaee.annotui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIIconButton extends Button {
    private static float ms_density = -1.0f;
    private int m_atype;
    private Bitmap m_bmp;
    private int m_icon;
    private LinearLayout m_layout;
    private UIAnnotPop m_popup;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UIIconButton.this.setIcon(((Integer) view.getTag()).intValue());
            UIIconButton.this.m_popup.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (UIIconButton.this.m_popup.isShowing()) {
                return;
            }
            int[] iArr = new int[2];
            UIIconButton.this.getLocationInWindow(iArr);
            UIAnnotPop uIAnnotPop = UIIconButton.this.m_popup;
            UIIconButton uIIconButton = UIIconButton.this;
            uIAnnotPop.show(uIIconButton, UIIconButton.this.Dp2Px(20.0f) + uIIconButton.getWidth() + iArr[0], iArr[1]);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UIIconButton.this.setIcon(((Integer) view.getTag()).intValue());
            UIIconButton.this.m_popup.dismiss();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (UIIconButton.this.m_popup.isShowing()) {
                return;
            }
            int[] iArr = new int[2];
            UIIconButton.this.getLocationInWindow(iArr);
            UIAnnotPop uIAnnotPop = UIIconButton.this.m_popup;
            UIIconButton uIIconButton = UIIconButton.this;
            uIAnnotPop.show(uIIconButton, UIIconButton.this.Dp2Px(20.0f) + uIIconButton.getWidth() + iArr[0], iArr[1]);
        }
    }

    public UIIconButton(Context context) {
        super(context);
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

    private void init_attach() {
        setIcon(0);
        setBackgroundColor(-1);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.pop_icon_attach, (ViewGroup) null);
        this.m_layout = linearLayout;
        c cVar = new c();
        setIcon((ImageView) linearLayout.findViewById(R.id.img_00), 0);
        LinearLayout linearLayout2 = (LinearLayout) this.m_layout.findViewById(R.id.view_00);
        linearLayout2.setTag(new Integer(0));
        linearLayout2.setOnClickListener(cVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_01), 1);
        LinearLayout linearLayout3 = (LinearLayout) this.m_layout.findViewById(R.id.view_01);
        linearLayout3.setTag(new Integer(1));
        linearLayout3.setOnClickListener(cVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_02), 2);
        LinearLayout linearLayout4 = (LinearLayout) this.m_layout.findViewById(R.id.view_02);
        linearLayout4.setTag(new Integer(2));
        linearLayout4.setOnClickListener(cVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_03), 3);
        LinearLayout linearLayout5 = (LinearLayout) this.m_layout.findViewById(R.id.view_03);
        linearLayout5.setTag(new Integer(3));
        linearLayout5.setOnClickListener(cVar);
        UIAnnotPop uIAnnotPop = new UIAnnotPop(this.m_layout, Dp2Px(160.0f), Dp2Px(this.m_layout.getChildCount() * 24));
        this.m_popup = uIAnnotPop;
        uIAnnotPop.setFocusable(true);
        this.m_popup.setTouchable(true);
        this.m_popup.setBackgroundDrawable(new ColorDrawable(0));
        setOnClickListener(new d());
    }

    private void init_text() {
        setIcon(0);
        setBackgroundColor(-1);
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.pop_icon_text, (ViewGroup) null);
        this.m_layout = linearLayout;
        a aVar = new a();
        setIcon((ImageView) linearLayout.findViewById(R.id.img_00), 0);
        LinearLayout linearLayout2 = (LinearLayout) this.m_layout.findViewById(R.id.view_00);
        linearLayout2.setTag(new Integer(0));
        linearLayout2.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_01), 1);
        LinearLayout linearLayout3 = (LinearLayout) this.m_layout.findViewById(R.id.view_01);
        linearLayout3.setTag(new Integer(1));
        linearLayout3.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_02), 2);
        LinearLayout linearLayout4 = (LinearLayout) this.m_layout.findViewById(R.id.view_02);
        linearLayout4.setTag(new Integer(2));
        linearLayout4.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_03), 3);
        LinearLayout linearLayout5 = (LinearLayout) this.m_layout.findViewById(R.id.view_03);
        linearLayout5.setTag(new Integer(3));
        linearLayout5.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_04), 4);
        LinearLayout linearLayout6 = (LinearLayout) this.m_layout.findViewById(R.id.view_04);
        linearLayout6.setTag(new Integer(4));
        linearLayout6.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_05), 5);
        LinearLayout linearLayout7 = (LinearLayout) this.m_layout.findViewById(R.id.view_05);
        linearLayout7.setTag(new Integer(5));
        linearLayout7.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_06), 6);
        LinearLayout linearLayout8 = (LinearLayout) this.m_layout.findViewById(R.id.view_06);
        linearLayout8.setTag(new Integer(6));
        linearLayout8.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_07), 7);
        LinearLayout linearLayout9 = (LinearLayout) this.m_layout.findViewById(R.id.view_07);
        linearLayout9.setTag(new Integer(7));
        linearLayout9.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_08), 8);
        LinearLayout linearLayout10 = (LinearLayout) this.m_layout.findViewById(R.id.view_08);
        linearLayout10.setTag(new Integer(8));
        linearLayout10.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_09), 9);
        LinearLayout linearLayout11 = (LinearLayout) this.m_layout.findViewById(R.id.view_09);
        linearLayout11.setTag(new Integer(9));
        linearLayout11.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_10), 10);
        LinearLayout linearLayout12 = (LinearLayout) this.m_layout.findViewById(R.id.view_10);
        linearLayout12.setTag(new Integer(10));
        linearLayout12.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_11), 11);
        LinearLayout linearLayout13 = (LinearLayout) this.m_layout.findViewById(R.id.view_11);
        linearLayout13.setTag(new Integer(11));
        linearLayout13.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_12), 12);
        LinearLayout linearLayout14 = (LinearLayout) this.m_layout.findViewById(R.id.view_12);
        linearLayout14.setTag(new Integer(12));
        linearLayout14.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_13), 13);
        LinearLayout linearLayout15 = (LinearLayout) this.m_layout.findViewById(R.id.view_13);
        linearLayout15.setTag(new Integer(13));
        linearLayout15.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_14), 14);
        LinearLayout linearLayout16 = (LinearLayout) this.m_layout.findViewById(R.id.view_14);
        linearLayout16.setTag(new Integer(14));
        linearLayout16.setOnClickListener(aVar);
        setIcon((ImageView) this.m_layout.findViewById(R.id.img_15), 15);
        LinearLayout linearLayout17 = (LinearLayout) this.m_layout.findViewById(R.id.view_15);
        linearLayout17.setTag(new Integer(15));
        linearLayout17.setOnClickListener(aVar);
        UIAnnotPop uIAnnotPop = new UIAnnotPop(this.m_layout, Dp2Px(140.0f), Dp2Px(this.m_layout.getChildCount() * 20) + Dp2Px(20.0f));
        this.m_popup = uIAnnotPop;
        uIAnnotPop.setFocusable(true);
        this.m_popup.setTouchable(true);
        this.m_popup.setBackgroundDrawable(new ColorDrawable(0));
        setOnClickListener(new b());
    }

    private void setIcon(ImageView imageView, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(-1);
        Global.drawAnnotIcon(this.m_atype, i, bitmapCreateBitmap);
        imageView.setImageBitmap(bitmapCreateBitmap);
    }

    public int getIcon() {
        return this.m_icon;
    }

    public void load(Page.Annotation annotation) {
        int iGetType = annotation.GetType();
        this.m_atype = iGetType;
        if (iGetType == 1) {
            init_text();
        } else if (iGetType == 17) {
            init_attach();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap = this.m_bmp;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, getWidth(), getHeight()), (Paint) null);
        }
    }

    public UIIconButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setIcon(int i) {
        this.m_icon = i;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(48, 48, Bitmap.Config.ARGB_8888);
        this.m_bmp = bitmapCreateBitmap;
        bitmapCreateBitmap.eraseColor(-1);
        Global.drawAnnotIcon(this.m_atype, this.m_icon, this.m_bmp);
        invalidate();
    }
}
