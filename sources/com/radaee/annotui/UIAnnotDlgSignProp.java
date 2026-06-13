package com.radaee.annotui;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Document;
import com.radaee.pdf.Page;
import com.radaee.pdf.Sign;
import com.radaee.viewlib.R;
import defpackage.p12;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotDlgSignProp extends UIAnnotDlg {
    private Document m_doc;

    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgSignProp.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onCancel();
            }
        }
    }

    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgSignProp.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onCancel();
            }
        }
    }

    public UIAnnotDlgSignProp(Context context) {
        super((RelativeLayout) LayoutInflater.from(context).inflate(R.layout.dlg_annot_signprop, (ViewGroup) null));
        setCancelable(false);
        setNegativeButton("Close", new a());
    }

    public void show(Page.Annotation annotation, Document document, UIAnnotMenu.IMemnuCallback iMemnuCallback) {
        setTitle("Annotation Property");
        this.m_annot = annotation;
        this.m_doc = document;
        this.m_callback = iMemnuCallback;
        TextView textView = (TextView) this.m_layout.findViewById(R.id.txt_issue);
        TextView textView2 = (TextView) this.m_layout.findViewById(R.id.txt_subject);
        TextView textView3 = (TextView) this.m_layout.findViewById(R.id.txt_version);
        TextView textView4 = (TextView) this.m_layout.findViewById(R.id.txt_reason);
        TextView textView5 = (TextView) this.m_layout.findViewById(R.id.txt_location);
        TextView textView6 = (TextView) this.m_layout.findViewById(R.id.txt_contact);
        TextView textView7 = (TextView) this.m_layout.findViewById(R.id.txt_mod);
        TextView textView8 = (TextView) this.m_layout.findViewById(R.id.txt_verify);
        Sign signGetSign = this.m_annot.GetSign();
        StringBuilder sbA = p12.a("Issue: ");
        sbA.append(signGetSign.GetIssue());
        textView.setText(sbA.toString());
        textView2.setText("Subject: " + signGetSign.GetSubject());
        textView3.setText("Version: " + signGetSign.GetVersion());
        textView4.setText("Reason: " + signGetSign.GetReason());
        textView5.setText("Location: " + signGetSign.GetLocation());
        textView6.setText("Contact: " + signGetSign.GetContact());
        textView7.setText("SignTime: " + signGetSign.GetModDateTime());
        if (this.m_doc.VerifySign(signGetSign) == 0) {
            textView8.setText("Verify: OK");
        } else {
            textView8.setText("Verify: Changed");
        }
        if (Build.VERSION.SDK_INT >= 17) {
            setOnDismissListener(new b());
        }
        create().show();
    }
}
