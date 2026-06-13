package com.radaee.annotui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.radaee.annotui.UIAnnotMenu;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.util.FileBrowserAdt;
import com.radaee.util.FileBrowserView;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class UIAnnotDlgSign extends UIAnnotDlg {
    private Document m_doc;

    public class a implements View.OnClickListener {
        public final /* synthetic */ Context a;
        public final /* synthetic */ EditText b;

        /* JADX INFO: renamed from: com.radaee.annotui.UIAnnotDlgSign$a$a, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0099a implements DialogInterface.OnClickListener {
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }

        public class b implements DialogInterface.OnShowListener {
            public final /* synthetic */ AlertDialog a;

            /* JADX INFO: renamed from: com.radaee.annotui.UIAnnotDlgSign$a$b$a, reason: collision with other inner class name */
            public class C0100a implements AdapterView.OnItemClickListener {
                public final /* synthetic */ FileBrowserView a;

                public C0100a(FileBrowserView fileBrowserView) {
                    this.a = fileBrowserView;
                }

                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                    FileBrowserAdt.SnatchItem snatchItem = (FileBrowserAdt.SnatchItem) this.a.getItemAtPosition(i);
                    if (snatchItem.m_item.is_dir()) {
                        this.a.FileGotoSubdir(snatchItem.m_item.get_name());
                    } else {
                        a.this.b.setText(snatchItem.m_item.get_path());
                        b.this.a.dismiss();
                    }
                }
            }

            public b(AlertDialog alertDialog) {
                this.a = alertDialog;
            }

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                FileBrowserView fileBrowserView = (FileBrowserView) this.a.findViewById(R.id.fb_view);
                ((TextView) this.a.findViewById(R.id.txt_filter)).setText("*.p12 *.pfx");
                fileBrowserView.FileInit("/mnt", new String[]{".p12", ".pfx"});
                fileBrowserView.setOnItemClickListener(new C0100a(fileBrowserView));
            }
        }

        public a(Context context, EditText editText) {
            this.a = context;
            this.b = editText;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AlertDialog.Builder builder = new AlertDialog.Builder(UIAnnotDlgSign.this.m_layout.getContext());
            builder.setTitle("Please select cert file");
            builder.setView(((LayoutInflater) this.a.getSystemService("layout_inflater")).inflate(R.layout.dlg_browser, (ViewGroup) null));
            builder.setNegativeButton("Close", new DialogInterfaceOnClickListenerC0099a());
            AlertDialog alertDialogCreate = builder.create();
            alertDialogCreate.setOnShowListener(new b(alertDialogCreate));
            alertDialogCreate.show();
        }
    }

    public class b implements DialogInterface.OnClickListener {
        public final /* synthetic */ UISignView a;
        public final /* synthetic */ EditText b;

        public b(UISignView uISignView, EditText editText) {
            this.a = uISignView;
            this.b = editText;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            EditText editText = (EditText) UIAnnotDlgSign.this.m_layout.findViewById(R.id.edit_pswd);
            Document.DocForm docFormSignMakeForm = this.a.SignMakeForm(UIAnnotDlgSign.this.m_doc, UIAnnotDlgSign.this.m_annot);
            if (docFormSignMakeForm == null) {
                Toast.makeText(UIAnnotDlgSign.this.getContext(), "Form is empty", 1).show();
                return;
            }
            int iSignField = UIAnnotDlgSign.this.m_annot.SignField(docFormSignMakeForm, this.b.getText().toString(), editText.getText().toString(), !TextUtils.isEmpty(Global.sAnnotAuthor) ? Global.sAnnotAuthor : "radaee", "", "", "");
            if (iSignField != 0) {
                if (iSignField == -5) {
                    Toast.makeText(UIAnnotDlgSign.this.getContext(), "Sign failed, can't open cert file.", 1).show();
                    return;
                } else {
                    Toast.makeText(UIAnnotDlgSign.this.getContext(), "Sign failed.", 1).show();
                    return;
                }
            }
            dialogInterface.dismiss();
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgSign.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onUpdate();
            }
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
            UIAnnotMenu.IMemnuCallback iMemnuCallback = UIAnnotDlgSign.this.m_callback;
            if (iMemnuCallback != null) {
                iMemnuCallback.onCancel();
            }
        }
    }

    public class d implements View.OnLayoutChangeListener {
        public final /* synthetic */ UISignView a;

        public d(UISignView uISignView) {
            this.a = uISignView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            view.removeOnLayoutChangeListener(this);
            float width = this.a.getWidth();
            float fDp2px = (i4 - i2) - UIAnnotDlgSign.dp2px(UIAnnotDlgSign.this.getContext(), 104.0f);
            float[] fArrGetRect = UIAnnotDlgSign.this.m_annot.GetRect();
            float f = width / (fArrGetRect[2] - fArrGetRect[0]);
            float f2 = fDp2px / (fArrGetRect[3] - fArrGetRect[1]);
            if (f > f2) {
                f = f2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) ((fArrGetRect[2] - fArrGetRect[0]) * f), (int) ((fArrGetRect[3] - fArrGetRect[1]) * f));
            layoutParams.addRule(3, R.id.txt_hwriting);
            layoutParams.addRule(14);
            this.a.setLayoutParams(layoutParams);
        }
    }

    public UIAnnotDlgSign(Context context) {
        super((RelativeLayout) LayoutInflater.from(context).inflate(R.layout.dlg_annot_signature, (ViewGroup) null));
        setCancelable(false);
        Button button = (Button) this.m_layout.findViewById(R.id.btn_browser);
        UISignView uISignView = (UISignView) this.m_layout.findViewById(R.id.sign_pad);
        EditText editText = (EditText) this.m_layout.findViewById(R.id.edit_path);
        button.setOnClickListener(new a(context, editText));
        setPositiveButton("OK", new b(uISignView, editText));
        setNegativeButton("Cancel", new c());
        this.m_layout.addOnLayoutChangeListener(new d(uISignView));
    }

    public static float dp2px(Context context, float f) {
        return f * context.getResources().getDisplayMetrics().density;
    }

    public void show(Page.Annotation annotation, Document document, UIAnnotMenu.IMemnuCallback iMemnuCallback) {
        setTitle("Sign the Field");
        this.m_annot = annotation;
        this.m_doc = document;
        this.m_callback = iMemnuCallback;
        create().show();
    }
}
