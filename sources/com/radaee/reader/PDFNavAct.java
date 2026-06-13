package com.radaee.reader;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.util.PDFGridItem;
import com.radaee.util.PDFGridView;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class PDFNavAct extends Activity implements AdapterView.OnItemClickListener {
    private String m_engine;
    private PDFGridView m_grid;
    private LinearLayout m_layout;
    private EditText m_path;
    private boolean m_pending = false;

    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ EditText a;
        public final /* synthetic */ PDFGridItem b;

        public a(EditText editText, PDFGridItem pDFGridItem) {
            this.a = editText;
            this.b = pDFGridItem;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            PDFNavAct.this.new c(this.b, this.a.getText().toString()).execute(new Void[0]);
        }
    }

    public class b implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class c extends AsyncTask<Void, Integer, Integer> {
        public ProgressDialog a;
        public Handler b;
        public a c;
        public PDFGridItem d;
        public String e;
        public String f;
        public int g;
        public Document h;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                PDFNavAct pDFNavAct = PDFNavAct.this;
                cVar.a = ProgressDialog.show(pDFNavAct, pDFNavAct.getString(R.string.please_wait), PDFNavAct.this.getString(R.string.thumbnail_creation_running), true);
            }
        }

        public c(PDFGridItem pDFGridItem, String str) {
            this.d = pDFGridItem;
            this.e = str;
        }

        @Override // android.os.AsyncTask
        public final Integer doInBackground(Void[] voidArr) {
            Document document = new Document();
            this.h = document;
            this.g = this.d.open_doc(document, this.e);
            this.f = this.d.get_name();
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            PDFNavAct.this.m_pending = false;
            int i = this.g;
            if (i == -10) {
                PDFNavAct pDFNavAct = PDFNavAct.this;
                pDFNavAct.onFail(this.h, pDFNavAct.getString(R.string.failed_invalid_path));
            } else if (i == -3) {
                PDFNavAct pDFNavAct2 = PDFNavAct.this;
                pDFNavAct2.onFail(this.h, pDFNavAct2.getString(R.string.failed_invalid_format));
            } else if (i == -2) {
                PDFNavAct pDFNavAct3 = PDFNavAct.this;
                pDFNavAct3.onFail(this.h, pDFNavAct3.getString(R.string.failed_encryption));
            } else if (i == -1) {
                this.h.Close();
                PDFNavAct.this.InputPswd(this.d);
            } else if (i != 0) {
                PDFNavAct pDFNavAct4 = PDFNavAct.this;
                pDFNavAct4.onFail(this.h, pDFNavAct4.getString(R.string.failed_unknown));
            } else {
                PDFNavAct.this.InitView(this.h, this.f);
            }
            ProgressDialog progressDialog = this.a;
            if (progressDialog != null) {
                progressDialog.dismiss();
            } else {
                this.b.removeCallbacks(this.c);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            PDFNavAct.this.m_pending = true;
            Handler handler = new Handler();
            this.b = handler;
            a aVar = new a();
            this.c = aVar;
            handler.postDelayed(aVar, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void InitView(Document document, String str) {
        String str2 = this.m_engine;
        if (str2 == null || str2.compareTo("OPENGL") != 0) {
            PDFViewAct.ms_tran_doc = document;
            startActivity(new Intent(this, (Class<?>) PDFViewAct.class));
        } else {
            PDFGLViewAct.ms_tran_doc = document;
            PDFGLViewAct.ms_tran_path = str;
            startActivity(new Intent(this, (Class<?>) PDFGLViewAct.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void InputPswd(PDFGridItem pDFGridItem) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.dlg_pswd, (ViewGroup) null);
        EditText editText = (EditText) linearLayout.findViewById(R.id.txt_password);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setPositiveButton(android.R.string.ok, new a(editText, pDFGridItem));
        builder.setNegativeButton(R.string.cancel, new b());
        builder.setTitle(R.string.input_password);
        builder.setCancelable(false);
        builder.setView(linearLayout);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFail(Document document, String str) {
        document.Close();
        Toast.makeText(this, str, 0).show();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    @SuppressLint({"InlinedApi"})
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Global.Init(this);
        this.m_engine = getIntent().getStringExtra("ENGINE");
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.pdf_nav, (ViewGroup) null);
        this.m_layout = linearLayout;
        this.m_grid = (PDFGridView) linearLayout.findViewById(R.id.pdf_nav);
        this.m_path = (EditText) this.m_layout.findViewById(R.id.txt_path);
        this.m_grid.PDFSetRootPath("/mnt");
        this.m_path.setText(this.m_grid.getPath());
        this.m_path.setEnabled(false);
        this.m_grid.setOnItemClickListener(this);
        setContentView(this.m_layout);
    }

    @Override // android.app.Activity
    @SuppressLint({"InlinedApi"})
    public void onDestroy() {
        Global.RemoveTmp();
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        if (this.m_pending) {
            return;
        }
        PDFGridItem pDFGridItem = (PDFGridItem) view;
        if (!pDFGridItem.is_dir()) {
            new c(pDFGridItem, null).execute(new Void[0]);
        } else {
            this.m_grid.PDFGotoSubdir(pDFGridItem.get_name());
            this.m_path.setText(this.m_grid.getPath());
        }
    }
}
