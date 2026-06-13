package com.radaee.annotui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.ViewCompat;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Page;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotDlgIcon extends UIAnnotDlg {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            if (UIAnnotDlgIcon.this.m_annot.IsLocked()) {
                Toast.makeText(UIAnnotDlgIcon.this.getContext(), R.string.cannot_write_or_encrypted, 0).show();
            } else {
                UIAnnotDlgIcon.this.m_annot.SetIcon(((UIIconButton) UIAnnotDlgIcon.this.m_layout.findViewById(R.id.btn_icon)).getIcon());
                UIColorButton uIColorButton = (UIColorButton) UIAnnotDlgIcon.this.m_layout.findViewById(R.id.btn_fcolor);
                SeekBar seekBar = (SeekBar) UIAnnotDlgIcon.this.m_layout.findViewById(R.id.seek_alpha);
                int color = uIColorButton.getColor() & ViewCompat.MEASURED_SIZE_MASK;
                int progress = seekBar.getProgress();
                if (progress == 0) {
                    progress = 1;
                }
                UIAnnotDlgIcon.this.m_annot.SetFillColor(color | (progress << 24));
            }
            UIAnnotDlgIcon.this.m_annot.SetLocked(((CheckBox) UIAnnotDlgIcon.this.m_layout.findViewById(R.id.chk_lock)).isChecked());
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgIcon.this.m_callback;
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
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgIcon.this.m_callback;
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

    public UIAnnotDlgIcon(Context context) {
        super((RelativeLayout) LayoutInflater.from(context).inflate(R.layout.dlg_annot_prop_icon, (ViewGroup) null));
        setCancelable(false);
        setPositiveButton(R.string.ok, new a());
        setNegativeButton(R.string.cancel, new b());
    }

    public void show(Page.Annotation annotation, UIAnnotMenu.IMemnuCallback iMemnuCallback) {
        if (annotation.GetType() == 1) {
            setTitle("Sticky Note Annotation Property");
        } else if (annotation.GetType() == 17) {
            setTitle("File Attachment Annotation Property");
        }
        this.m_annot = annotation;
        this.m_callback = iMemnuCallback;
        UIIconButton uIIconButton = (UIIconButton) this.m_layout.findViewById(R.id.btn_icon);
        uIIconButton.load(this.m_annot);
        uIIconButton.setIcon(this.m_annot.GetIcon());
        UIColorButton uIColorButton = (UIColorButton) this.m_layout.findViewById(R.id.btn_fcolor);
        int iGetFillColor = this.m_annot.GetFillColor();
        int i = (iGetFillColor >> 24) & 255;
        int i2 = iGetFillColor | ViewCompat.MEASURED_STATE_MASK;
        uIColorButton.setColor(i2);
        uIColorButton.setColorEnable(i2 != 0);
        uIColorButton.setColorMode(false);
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
