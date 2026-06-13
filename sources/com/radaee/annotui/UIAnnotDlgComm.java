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
public class UIAnnotDlgComm extends UIAnnotDlg {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            if (UIAnnotDlgComm.this.m_annot.IsLocked()) {
                Toast.makeText(UIAnnotDlgComm.this.getContext(), R.string.cannot_write_or_encrypted, 0).show();
            } else {
                UIAnnotDlgComm.this.m_annot.SetStrokeWidth(Float.parseFloat(((EditText) UIAnnotDlgComm.this.m_layout.findViewById(R.id.edit_lwidth)).getText().toString()));
                UIAnnotDlgComm.this.m_annot.SetStrokeDash(((UILStyleButton) UIAnnotDlgComm.this.m_layout.findViewById(R.id.btn_lstyle)).getDash());
                UIColorButton uIColorButton = (UIColorButton) UIAnnotDlgComm.this.m_layout.findViewById(R.id.btn_lcolor);
                SeekBar seekBar = (SeekBar) UIAnnotDlgComm.this.m_layout.findViewById(R.id.seek_alpha);
                int color = uIColorButton.getColor() & ViewCompat.MEASURED_SIZE_MASK;
                int progress = seekBar.getProgress();
                if (progress == 0) {
                    progress = 1;
                }
                int i2 = progress << 24;
                UIAnnotDlgComm.this.m_annot.SetStrokeColor(color | i2);
                UIColorButton uIColorButton2 = (UIColorButton) UIAnnotDlgComm.this.m_layout.findViewById(R.id.btn_fcolor);
                if (uIColorButton2.getVisibility() != 8) {
                    if (uIColorButton2.getColorEnable()) {
                        UIAnnotDlgComm.this.m_annot.SetFillColor((uIColorButton2.getColor() & ViewCompat.MEASURED_SIZE_MASK) | i2);
                    } else {
                        UIAnnotDlgComm.this.m_annot.SetFillColor(0);
                    }
                }
            }
            UIAnnotDlgComm.this.m_annot.SetLocked(((CheckBox) UIAnnotDlgComm.this.m_layout.findViewById(R.id.chk_lock)).isChecked());
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgComm.this.m_callback;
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
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgComm.this.m_callback;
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

    public UIAnnotDlgComm(Context context) {
        super((RelativeLayout) LayoutInflater.from(context).inflate(R.layout.dlg_annot_prop_comm, (ViewGroup) null));
        setCancelable(false);
        setPositiveButton(R.string.ok, new a());
        setNegativeButton(R.string.cancel, new b());
    }

    public void show(Page.Annotation annotation, boolean z, UIAnnotMenu.IMemnuCallback iMemnuCallback) {
        setTitle("Annotation Property");
        this.m_annot = annotation;
        this.m_callback = iMemnuCallback;
        ((EditText) this.m_layout.findViewById(R.id.edit_lwidth)).setText(String.valueOf(this.m_annot.GetStrokeWidth()));
        ((UILStyleButton) this.m_layout.findViewById(R.id.btn_lstyle)).setDash(null);
        int iGetStrokeColor = this.m_annot.GetStrokeColor();
        int i = (iGetStrokeColor >> 24) & 255;
        int i2 = iGetStrokeColor | ViewCompat.MEASURED_STATE_MASK;
        UIColorButton uIColorButton = (UIColorButton) this.m_layout.findViewById(R.id.btn_lcolor);
        uIColorButton.setColorEnable(true);
        uIColorButton.setColor(i2);
        uIColorButton.setColorMode(true);
        UIColorButton uIColorButton2 = (UIColorButton) this.m_layout.findViewById(R.id.btn_fcolor);
        if (z) {
            int iGetFillColor = this.m_annot.GetFillColor();
            if (iGetFillColor != 0) {
                iGetFillColor |= ViewCompat.MEASURED_STATE_MASK;
            }
            uIColorButton2.setColor(iGetFillColor);
            uIColorButton2.setColorEnable(iGetFillColor != 0);
            uIColorButton2.setColorMode(false);
        } else {
            ((TextView) this.m_layout.findViewById(R.id.txt_fcolor)).setVisibility(8);
            uIColorButton2.setVisibility(8);
        }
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
