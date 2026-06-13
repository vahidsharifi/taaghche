package com.radaee.annotui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.radaee.pdf.Page;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotMenu {
    private static float ms_density = -1.0f;
    private Page.Annotation m_annot;
    private IMemnuCallback m_callback;
    private Boolean m_has_edit;
    private Boolean m_has_perform;
    private Boolean m_has_property;
    private Boolean m_has_remove;
    private LinearLayout m_view;

    public interface IMemnuCallback {
        void onCancel();

        void onPerform();

        void onRemove();

        void onUpdate();
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new UIAnnotDlgPopup(UIAnnotMenu.this.m_view.getContext()).show(UIAnnotMenu.this.m_annot, UIAnnotMenu.this.m_callback);
            UIAnnotMenu.this.hide();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x00a9  */
        @Override // android.view.View.OnClickListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onClick(android.view.View r4) {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.radaee.annotui.UIAnnotMenu.b.onClick(android.view.View):void");
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (UIAnnotMenu.this.m_callback != null) {
                UIAnnotMenu.this.m_callback.onRemove();
            }
            UIAnnotMenu.this.hide();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (UIAnnotMenu.this.m_callback != null) {
                UIAnnotMenu.this.m_callback.onPerform();
            }
            UIAnnotMenu.this.hide();
        }
    }

    public UIAnnotMenu(RelativeLayout relativeLayout) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(relativeLayout.getContext()).inflate(R.layout.pop_annot, (ViewGroup) null);
        this.m_view = linearLayout;
        relativeLayout.addView(linearLayout);
        this.m_view.setVisibility(8);
        this.m_view.setLayoutParams(new RelativeLayout.LayoutParams(-2, this.m_view.getContext().getResources().getDimensionPixelOffset(R.dimen.annot_menu_btn_size)));
        ((ImageButton) this.m_view.findViewById(R.id.btn_annot_edit)).setOnClickListener(new a());
        ((ImageButton) this.m_view.findViewById(R.id.btn_annot_property)).setOnClickListener(new b());
        ((ImageButton) this.m_view.findViewById(R.id.btn_annot_remove)).setOnClickListener(new c());
        ((ImageButton) this.m_view.findViewById(R.id.btn_annot_perform)).setOnClickListener(new d());
    }

    private int Dp2Px(float f) {
        if (ms_density < 0.0f) {
            ms_density = this.m_view.getContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f * ms_density) + 0.5f);
    }

    private int Px2Dp(float f) {
        if (ms_density < 0.0f) {
            ms_density = this.m_view.getContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f / ms_density) + 0.5f);
    }

    private float calculateX(float[] fArr, int i) {
        float f = this.m_view.getContext().getResources().getDisplayMetrics().widthPixels;
        float f2 = fArr[2] - fArr[0];
        float dimensionPixelOffset = this.m_view.getContext().getResources().getDimensionPixelOffset(R.dimen.annot_menu_btn_size) * i;
        float f3 = ((f2 - dimensionPixelOffset) / 2.0f) + fArr[0];
        float f4 = dimensionPixelOffset + f3;
        return f4 >= f ? f3 - ((f4 - f) + this.m_view.getContext().getResources().getDimensionPixelOffset(R.dimen.annot_menu_bar_margin)) : f3 <= 0.0f ? this.m_view.getContext().getResources().getDimensionPixelOffset(R.dimen.annot_menu_bar_margin) : f3;
    }

    private float calculateY(float[] fArr) {
        float f = fArr[1];
        int dimensionPixelOffset = this.m_view.getContext().getResources().getDimensionPixelOffset(R.dimen.annot_menu_btn_size);
        Resources resources = this.m_view.getContext().getResources();
        int i = R.dimen.annot_menu_bar_margin;
        float dimensionPixelOffset2 = f - (resources.getDimensionPixelOffset(i) + dimensionPixelOffset);
        if (dimensionPixelOffset2 >= 0.0f) {
            return dimensionPixelOffset2;
        }
        return this.m_view.getContext().getResources().getDimensionPixelOffset(i) + fArr[3];
    }

    public void hide() {
        this.m_view.setVisibility(8);
    }

    public boolean show(Page.Annotation annotation, float[] fArr, IMemnuCallback iMemnuCallback) {
        int i;
        this.m_annot = annotation;
        this.m_callback = iMemnuCallback;
        int iGetType = annotation.GetType();
        boolean z = (iGetType == 20 || iGetType == 3) ? false : true;
        this.m_has_perform = Boolean.valueOf(iGetType == 2 || iGetType == 17 || iGetType == 18 || iGetType == 19 || iGetType == 25 || iGetType == 26);
        this.m_has_edit = Boolean.valueOf(iGetType == 1 || iGetType == 4 || iGetType == 5 || iGetType == 6 || iGetType == 7 || iGetType == 8 || iGetType == 9 || iGetType == 10 || iGetType == 11 || iGetType == 12 || iGetType == 13 || iGetType == 15);
        this.m_has_remove = Boolean.valueOf(iGetType != 0);
        this.m_has_property = Boolean.valueOf((iGetType == 0 || iGetType == 2 || iGetType == 13 || iGetType == 26) ? false : true);
        if (this.m_has_perform.booleanValue()) {
            this.m_view.findViewById(R.id.btn_annot_perform).setVisibility(0);
            i = 1;
        } else {
            this.m_view.findViewById(R.id.btn_annot_perform).setVisibility(8);
            i = 0;
        }
        if (this.m_has_edit.booleanValue()) {
            i++;
            this.m_view.findViewById(R.id.btn_annot_edit).setVisibility(0);
        } else {
            this.m_view.findViewById(R.id.btn_annot_edit).setVisibility(8);
        }
        if (this.m_has_remove.booleanValue()) {
            i++;
            this.m_view.findViewById(R.id.btn_annot_remove).setVisibility(0);
        } else {
            this.m_view.findViewById(R.id.btn_annot_remove).setVisibility(8);
        }
        if (this.m_has_property.booleanValue()) {
            i++;
            this.m_view.findViewById(R.id.btn_annot_property).setVisibility(0);
        } else {
            this.m_view.findViewById(R.id.btn_annot_property).setVisibility(8);
        }
        if (!z) {
            this.m_view.setVisibility(8);
            return false;
        }
        this.m_view.setX(calculateX(fArr, i));
        this.m_view.setY(calculateY(fArr));
        this.m_view.setVisibility(0);
        return true;
    }
}
