package com.radaee.annotui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class UIColorButton extends Button {
    private static float POPUP_HEIGHT = 160.0f;
    private static float ms_density = -1.0f;
    private int m_color;
    private int m_color_pop;
    private boolean m_enable;
    private boolean m_enable_mode;
    private RelativeLayout m_layout;
    private UIAnnotPop m_popup;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Switch r2 = (Switch) UIColorButton.this.m_layout.findViewById(R.id.tog_enable);
            UIColorButton.this.m_enable = r2.isChecked();
            if (UIColorButton.this.m_enable) {
                UIColorButton uIColorButton = UIColorButton.this;
                uIColorButton.m_color = uIColorButton.m_color_pop;
                UIColorButton uIColorButton2 = UIColorButton.this;
                uIColorButton2.setBackgroundColor(uIColorButton2.m_color);
                UIColorButton.this.setText("");
            } else {
                UIColorButton.this.m_color = ViewCompat.MEASURED_STATE_MASK;
                UIColorButton.this.m_color_pop = ViewCompat.MEASURED_STATE_MASK;
                UIColorButton uIColorButton3 = UIColorButton.this;
                uIColorButton3.setBackgroundColor(uIColorButton3.m_color);
                UIColorButton.this.setText("Disabled");
            }
            UIColorButton.this.m_popup.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UIColorButton.this.m_popup.dismiss();
        }
    }

    public class c implements SeekBar.OnSeekBarChangeListener {
        public c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            UIColorButton uIColorButton = UIColorButton.this;
            uIColorButton.m_color_pop = (i << 16) | (uIColorButton.m_color_pop & (-16711681));
            UIColorButton.this.m_layout.setBackgroundColor(UIColorButton.this.m_color_pop);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class d implements SeekBar.OnSeekBarChangeListener {
        public d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            UIColorButton uIColorButton = UIColorButton.this;
            uIColorButton.m_color_pop = (i << 8) | (uIColorButton.m_color_pop & (-65281));
            UIColorButton.this.m_layout.setBackgroundColor(UIColorButton.this.m_color_pop);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class e implements SeekBar.OnSeekBarChangeListener {
        public e() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            UIColorButton uIColorButton = UIColorButton.this;
            uIColorButton.m_color_pop = i | (uIColorButton.m_color_pop & InputDeviceCompat.SOURCE_ANY);
            UIColorButton.this.m_layout.setBackgroundColor(UIColorButton.this.m_color_pop);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (UIColorButton.this.m_popup.isShowing()) {
                return;
            }
            int[] iArr = new int[2];
            UIColorButton.this.getLocationInWindow(iArr);
            Switch r0 = (Switch) UIColorButton.this.m_layout.findViewById(R.id.tog_enable);
            r0.setChecked(UIColorButton.this.m_enable);
            if (UIColorButton.this.m_enable_mode) {
                r0.setVisibility(8);
                ((TextView) UIColorButton.this.m_layout.findViewById(R.id.txt_enable)).setVisibility(8);
                UIColorButton.this.m_popup.setHeight(UIColorButton.this.Dp2Px(UIColorButton.POPUP_HEIGHT - 30.0f));
            }
            UIColorButton.this.m_layout.setBackgroundColor(UIColorButton.this.m_color);
            UIColorButton uIColorButton = UIColorButton.this;
            uIColorButton.m_color_pop = uIColorButton.m_color;
            SeekBar seekBar = (SeekBar) UIColorButton.this.m_layout.findViewById(R.id.seek_clr_r);
            SeekBar seekBar2 = (SeekBar) UIColorButton.this.m_layout.findViewById(R.id.seek_clr_g);
            SeekBar seekBar3 = (SeekBar) UIColorButton.this.m_layout.findViewById(R.id.seek_clr_b);
            seekBar.setProgress((UIColorButton.this.m_color >> 16) & 255);
            seekBar2.setProgress((UIColorButton.this.m_color >> 8) & 255);
            seekBar3.setProgress(UIColorButton.this.m_color & 255);
            UIAnnotPop uIAnnotPop = UIColorButton.this.m_popup;
            UIColorButton uIColorButton2 = UIColorButton.this;
            uIAnnotPop.show(uIColorButton2, UIColorButton.this.Dp2Px(10.0f) + uIColorButton2.getWidth() + iArr[0], iArr[1]);
        }
    }

    public UIColorButton(Context context) {
        super(context);
        this.m_color = ViewCompat.MEASURED_STATE_MASK;
        this.m_color_pop = ViewCompat.MEASURED_STATE_MASK;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Dp2Px(float f2) {
        if (ms_density < 0.0f) {
            ms_density = getContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f2 * ms_density) + 0.5f);
    }

    private int Px2Dp(float f2) {
        if (ms_density < 0.0f) {
            ms_density = getContext().getResources().getDisplayMetrics().density;
        }
        return (int) ((f2 / ms_density) + 0.5f);
    }

    private void init() {
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(getContext()).inflate(R.layout.pop_color, (ViewGroup) null);
        this.m_layout = relativeLayout;
        relativeLayout.findViewById(R.id.btn_ok).setOnClickListener(new a());
        this.m_layout.findViewById(R.id.btn_cancel).setOnClickListener(new b());
        SeekBar seekBar = (SeekBar) this.m_layout.findViewById(R.id.seek_clr_r);
        SeekBar seekBar2 = (SeekBar) this.m_layout.findViewById(R.id.seek_clr_g);
        SeekBar seekBar3 = (SeekBar) this.m_layout.findViewById(R.id.seek_clr_b);
        seekBar.setMax(255);
        seekBar.setOnSeekBarChangeListener(new c());
        seekBar2.setMax(255);
        seekBar2.setOnSeekBarChangeListener(new d());
        seekBar3.setMax(255);
        seekBar3.setOnSeekBarChangeListener(new e());
        UIAnnotPop uIAnnotPop = new UIAnnotPop(this.m_layout, Dp2Px(120.0f), Dp2Px(POPUP_HEIGHT));
        this.m_popup = uIAnnotPop;
        uIAnnotPop.setFocusable(true);
        this.m_popup.setTouchable(true);
        this.m_popup.setBackgroundDrawable(new ColorDrawable(0));
        setOnClickListener(new f());
    }

    public int getColor() {
        return this.m_color;
    }

    public boolean getColorEnable() {
        return this.m_enable;
    }

    public void setColor(int i) {
        this.m_color = i;
        this.m_color_pop = i;
        setBackgroundColor(i);
    }

    public void setColorEnable(boolean z) {
        this.m_enable = z;
    }

    public void setColorMode(boolean z) {
        this.m_enable_mode = z;
    }

    public UIColorButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.m_color = ViewCompat.MEASURED_STATE_MASK;
        this.m_color_pop = ViewCompat.MEASURED_STATE_MASK;
        init();
    }
}
