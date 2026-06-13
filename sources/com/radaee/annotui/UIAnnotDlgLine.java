package com.radaee.annotui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Page;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotDlgLine extends UIAnnotDlg {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            if (UIAnnotDlgLine.this.m_annot.IsLocked()) {
                Toast.makeText(UIAnnotDlgLine.this.getContext(), R.string.cannot_write_or_encrypted, 0).show();
            } else {
                UIAnnotDlgLine.this.m_annot.SetStrokeWidth(Float.parseFloat(((EditText) UIAnnotDlgLine.this.m_layout.findViewById(R.id.edit_lwidth)).getText().toString()));
                UIAnnotDlgLine.this.m_annot.SetStrokeDash(((UILStyleButton) UIAnnotDlgLine.this.m_layout.findViewById(R.id.btn_lstyle)).getDash());
                UIColorButton uIColorButton = (UIColorButton) UIAnnotDlgLine.this.m_layout.findViewById(R.id.btn_lcolor);
                SeekBar seekBar = (SeekBar) UIAnnotDlgLine.this.m_layout.findViewById(R.id.seek_alpha);
                int color = uIColorButton.getColor() & ViewCompat.MEASURED_SIZE_MASK;
                int progress = seekBar.getProgress();
                if (progress == 0) {
                    progress = 1;
                }
                int i2 = progress << 24;
                UIAnnotDlgLine.this.m_annot.SetStrokeColor(color | i2);
                UIColorButton uIColorButton2 = (UIColorButton) UIAnnotDlgLine.this.m_layout.findViewById(R.id.btn_fcolor);
                if (uIColorButton2.getColorEnable()) {
                    UIAnnotDlgLine.this.m_annot.SetFillColor((uIColorButton2.getColor() & ViewCompat.MEASURED_SIZE_MASK) | i2);
                } else {
                    UIAnnotDlgLine.this.m_annot.SetFillColor(0);
                }
                UIAnnotDlgLine.this.m_annot.SetLineStyle(((UILHeadButton) UIAnnotDlgLine.this.m_layout.findViewById(R.id.btn_lhead1)).getStyle() | (((UILHeadButton) UIAnnotDlgLine.this.m_layout.findViewById(R.id.btn_lhead2)).getStyle() << 16));
            }
            UIAnnotDlgLine.this.m_annot.SetLocked(((CheckBox) UIAnnotDlgLine.this.m_layout.findViewById(R.id.chk_lock)).isChecked());
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgLine.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onUpdate();
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgLine.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onCancel();
            }
        }
    }

    public class c implements SeekBar.OnSeekBarChangeListener {
        public final /* synthetic */ TextView a;

        public c(TextView textView) {
            this.a = textView;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            this.a.setText(String.format("%d", Integer.valueOf(i)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public UIAnnotDlgLine(Context context) {
        super((RelativeLayout) LayoutInflater.from(context).inflate(R.layout.dlg_annot_prop_line, (ViewGroup) null));
        setCancelable(false);
        setPositiveButton(R.string.ok, new a());
        setNegativeButton(R.string.cancel, new b());
    }

    public void show(Page.Annotation annotation, UIAnnotMenu.IMemnuCallback iMemnuCallback) {
        setTitle("Line Property");
        this.m_annot = annotation;
        this.m_callback = iMemnuCallback;
        ((EditText) this.m_layout.findViewById(R.id.edit_lwidth)).setText(String.valueOf(this.m_annot.GetStrokeWidth()));
        int iGetStrokeColor = this.m_annot.GetStrokeColor();
        int i = (iGetStrokeColor >> 24) & 255;
        int i2 = iGetStrokeColor | ViewCompat.MEASURED_STATE_MASK;
        UIColorButton uIColorButton = (UIColorButton) this.m_layout.findViewById(R.id.btn_lcolor);
        uIColorButton.setColorEnable(true);
        uIColorButton.setColor(i2);
        uIColorButton.setColorMode(true);
        int iGetFillColor = this.m_annot.GetFillColor();
        if (iGetFillColor != 0) {
            iGetFillColor |= ViewCompat.MEASURED_STATE_MASK;
        }
        UIColorButton uIColorButton2 = (UIColorButton) this.m_layout.findViewById(R.id.btn_fcolor);
        uIColorButton2.setColor(iGetFillColor);
        uIColorButton2.setColorEnable(iGetFillColor != 0);
        uIColorButton2.setColorMode(false);
        int iGetLineStyle = this.m_annot.GetLineStyle();
        ((UILHeadButton) this.m_layout.findViewById(R.id.btn_lhead1)).setStyle(65535 & iGetLineStyle);
        ((UILHeadButton) this.m_layout.findViewById(R.id.btn_lhead2)).setStyle(iGetLineStyle >> 16);
        SeekBar seekBar = (SeekBar) this.m_layout.findViewById(R.id.seek_alpha);
        TextView textView = (TextView) this.m_layout.findViewById(R.id.txt_alpha_val);
        seekBar.setMax(255);
        seekBar.setProgress(i);
        textView.setText(String.format("%d", Integer.valueOf(i)));
        seekBar.setOnSeekBarChangeListener(new c(textView));
        CheckBox checkBox = (CheckBox) this.m_layout.findViewById(R.id.chk_lock);
        if (this.m_annot.IsLocked()) {
            checkBox.setChecked(true);
        }
        create().show();
    }
}
