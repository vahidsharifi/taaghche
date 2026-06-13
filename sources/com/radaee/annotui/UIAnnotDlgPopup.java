package com.radaee.annotui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Page;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotDlgPopup extends UIAnnotDlg {

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            UIAnnotDlgPopup.this.m_annot.SetPopupSubject(((EditText) UIAnnotDlgPopup.this.m_layout.findViewById(R.id.txt_subj)).getText().toString());
            UIAnnotDlgPopup.this.m_annot.SetPopupText(((EditText) UIAnnotDlgPopup.this.m_layout.findViewById(R.id.txt_content)).getText().toString());
            dialogInterface.dismiss();
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgPopup.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onCancel();
            }
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgPopup.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onCancel();
            }
        }
    }

    public UIAnnotDlgPopup(Context context) {
        super((RelativeLayout) LayoutInflater.from(context).inflate(R.layout.dlg_annot_popup, (ViewGroup) null));
        setCancelable(false);
        setPositiveButton(R.string.ok, new a());
        setNegativeButton(R.string.cancel, new b());
    }

    public void show(Page.Annotation annotation, UIAnnotMenu.IMemnuCallback iMemnuCallback) {
        this.m_annot = annotation;
        this.m_callback = iMemnuCallback;
        String strGetPopupLabel = annotation.GetPopupLabel();
        if (strGetPopupLabel == null || strGetPopupLabel.isEmpty()) {
            setTitle("Popup Text");
        } else {
            setTitle(strGetPopupLabel);
        }
        ((EditText) this.m_layout.findViewById(R.id.txt_subj)).setText(this.m_annot.GetPopupSubject());
        ((EditText) this.m_layout.findViewById(R.id.txt_content)).setText(this.m_annot.GetPopupText());
        create().show();
    }
}
