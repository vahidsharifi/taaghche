package com.radaee.reader;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.radaee.pdf.Document;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.util.PDFAssetStream;
import com.radaee.util.PDFHttpStream;
import com.radaee.util.PDFThumbView;
import com.radaee.util.RadaeePluginCallback;
import com.radaee.view.ILayoutView;
import com.radaee.viewlib.R;

/* JADX INFO: loaded from: classes2.dex */
public class PDFGLViewAct extends Activity implements ILayoutView.PDFLayoutListener {
    private static int m_tmp_index;
    public static Document ms_tran_doc;
    public static String ms_tran_path;
    private String mFindQuery = "";
    private boolean mDidShowReader = false;
    private PDFAssetStream m_asset_stream = null;
    private PDFHttpStream m_http_stream = null;
    private Document m_doc = null;
    private String m_path = null;
    private RelativeLayout m_layout = null;
    private PDFGLLayoutView m_view = null;
    private PDFViewController m_controller = null;
    private boolean need_save_doc = false;

    public class a implements RadaeePluginCallback.PDFActivityListener {
        public a() {
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFActivityListener
        public final void closeReader() {
            PDFGLViewAct.this.onClose(false);
            PDFGLViewAct.this.finish();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intent = new Intent();
            intent.setClass(PDFGLViewAct.this, PDFPagesAct.class);
            PDFPagesAct.ms_tran_doc = PDFGLViewAct.this.m_doc;
            PDFGLViewAct.this.startActivityForResult(intent, 10000);
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (this.a) {
                PDFGLViewAct.super.onBackPressed();
            }
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean a;

        public d(boolean z) {
            this.a = z;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (PDFGLViewAct.this.m_controller != null) {
                PDFGLViewAct.this.m_controller.savePDF();
            }
            if (this.a) {
                PDFGLViewAct.super.onBackPressed();
            }
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public final /* synthetic */ RadioGroup a;
        public final /* synthetic */ String b;

        public e(RadioGroup radioGroup, String str) {
            this.a = radioGroup;
            this.b = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        @SuppressLint({"NewApi"})
        public final void onClick(DialogInterface dialogInterface, int i) {
            if (this.a.getCheckedRadioButtonId() == R.id.rad_copy) {
                ((ClipboardManager) PDFGLViewAct.this.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Radaee", this.b));
                PDFGLViewAct pDFGLViewAct = PDFGLViewAct.this;
                Toast.makeText(pDFGLViewAct, pDFGLViewAct.getString(R.string.copy_text, this.b), 0).show();
            } else if (PDFGLViewAct.this.m_view.PDFCanSave()) {
                if (!(this.a.getCheckedRadioButtonId() == R.id.rad_highlight ? PDFGLViewAct.this.m_view.PDFSetSelMarkup(0) : this.a.getCheckedRadioButtonId() == R.id.rad_underline ? PDFGLViewAct.this.m_view.PDFSetSelMarkup(1) : this.a.getCheckedRadioButtonId() == R.id.rad_strikeout ? PDFGLViewAct.this.m_view.PDFSetSelMarkup(2) : this.a.getCheckedRadioButtonId() == R.id.rad_squiggly ? PDFGLViewAct.this.m_view.PDFSetSelMarkup(4) : false)) {
                    Toast.makeText(PDFGLViewAct.this, R.string.annotation_failed, 0).show();
                }
            } else {
                Toast.makeText(PDFGLViewAct.this, R.string.cannot_write_or_encrypted, 0).show();
            }
            dialogInterface.dismiss();
            if (PDFGLViewAct.this.m_controller != null) {
                PDFGLViewAct.this.m_controller.OnSelectEnd();
            }
        }
    }

    public class f implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class g extends AsyncTask<Void, Integer, Integer> {
        public boolean a;
        public ProgressDialog b;
        public Handler c;
        public a d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                g gVar = g.this;
                gVar.b = ProgressDialog.show(PDFGLViewAct.this, "Please wait", "Loading PDF file...", true);
            }
        }

        public g(boolean z) {
            this.a = z;
        }

        @Override // android.os.AsyncTask
        public final Integer doInBackground(Void[] voidArr) {
            PDFGLViewAct.this.m_doc.GetPagesMaxSize();
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Integer num) {
            PDFGLViewAct.this.m_view.PDFOpen(PDFGLViewAct.this.m_doc, PDFGLViewAct.this);
            PDFGLViewAct.this.m_view.setReadOnly(PDFGLViewAct.this.getIntent().getBooleanExtra("READ_ONLY", false));
            PDFGLViewAct pDFGLViewAct = PDFGLViewAct.this;
            pDFGLViewAct.m_controller = new PDFViewController(pDFGLViewAct.m_layout, PDFGLViewAct.this.m_view, PDFGLViewAct.this.m_path, (PDFGLViewAct.this.m_asset_stream == null && PDFGLViewAct.this.m_http_stream == null) ? false : true);
            PDFGLViewAct.this.m_controller.SetPagesListener(new com.radaee.reader.f(this));
            PDFGLViewAct.this.need_save_doc = this.a;
            ProgressDialog progressDialog = this.b;
            if (progressDialog != null) {
                progressDialog.dismiss();
            } else {
                this.c.removeCallbacks(this.d);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            Handler handler = new Handler();
            this.c = handler;
            a aVar = new a();
            this.d = aVar;
            handler.postDelayed(aVar, 1000L);
        }
    }

    private final void ProcessOpenResult(int i) {
        if (i == -10) {
            onFail("Open Failed: Access denied or Invalid path");
            return;
        }
        if (i == -3) {
            onFail("Open Failed: Damaged or Invalid PDF file");
            return;
        }
        if (i == -2) {
            onFail("Open Failed: Unknown Encryption");
            return;
        }
        if (i == -1) {
            onFail("Open Failed: Invalid Password");
        } else if (i != 0) {
            onFail("Open Failed: Unknown Error");
        } else {
            new g(false).execute(new Void[0]);
        }
    }

    public static int getFileState() {
        return PDFViewController.getFileState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClose(boolean z) {
        if (getFileState() != 1) {
            if (z) {
                super.onBackPressed();
            }
        } else {
            if (!getIntent().getBooleanExtra("AUTOMATIC_SAVE", false) && !Global.g_save_doc) {
                new AlertDialog.Builder(this).setTitle(R.string.exiting).setMessage(R.string.save_msg).setPositiveButton(R.string.yes, new d(z)).setNegativeButton(R.string.no, new c(z)).show();
                return;
            }
            PDFViewController pDFViewController = this.m_controller;
            if (pDFViewController != null) {
                pDFViewController.savePDF();
            }
            if (z) {
                super.onBackPressed();
            }
        }
    }

    private void onFail(String str) {
        this.m_doc.Close();
        this.m_doc = null;
        Toast.makeText(this, str, 0).show();
        finish();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFAnnotTapped(int i, Page.Annotation annotation) {
        if (annotation != null) {
            RadaeePluginCallback.getInstance().onAnnotTapped(annotation);
            if (!this.m_view.PDFCanSave() && annotation.GetType() != 2) {
                return;
            }
        }
        PDFViewController pDFViewController = this.m_controller;
        if (pDFViewController != null) {
            pDFViewController.OnAnnotTapped(annotation);
        }
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFBlankTapped() {
        PDFViewController pDFViewController = this.m_controller;
        if (pDFViewController != null) {
            pDFViewController.OnBlankTapped();
        }
        RadaeePluginCallback.getInstance().onBlankTapped(this.m_view.PDFGetCurrPage());
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public boolean OnPDFDoubleTapped(float f2, float f3) {
        RadaeePluginCallback.getInstance().onDoubleTapped(this.m_view.PDFGetCurrPage(), f2, f3);
        return false;
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFLongPressed(float f2, float f3) {
        RadaeePluginCallback.getInstance().onLongPressed(this.m_view.PDFGetCurrPage(), f2, f3);
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFOpen3D(String str) {
        Toast.makeText(this, "todo: play 3D module", 0).show();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFOpenAttachment(String str) {
        Toast.makeText(this, "todo: treat attachment", 0).show();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFOpenJS(String str) {
        Toast.makeText(this, "todo: execute java script", 0).show();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFOpenMovie(String str) {
        Toast.makeText(this, "todo: play movie", 0).show();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFOpenSound(int[] iArr, String str) {
        Toast.makeText(this, "todo: play sound", 0).show();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFOpenURI(String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            startActivity(intent);
        } catch (Exception unused) {
            Toast.makeText(this, "todo: open url:" + str, 0).show();
        }
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFPageChanged(int i) {
        PDFViewController pDFViewController = this.m_controller;
        if (pDFViewController != null) {
            pDFViewController.OnPageChanged(i);
        }
        RadaeePluginCallback.getInstance().didChangePage(i);
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFPageDisplayed(Canvas canvas, ILayoutView.IVPage iVPage) {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFPageModified(int i) {
        PDFViewController pDFViewController = this.m_controller;
        if (pDFViewController != null) {
            pDFViewController.onPageModified(i);
        }
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFPageRendered(ILayoutView.IVPage iVPage) {
        if (this.mDidShowReader) {
            return;
        }
        RadaeePluginCallback.getInstance().didShowReader();
        this.mDidShowReader = true;
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFSearchFinished(boolean z) {
        if (this.mFindQuery.equals(this.m_controller.getFindQuery())) {
            return;
        }
        this.mFindQuery = this.m_controller.getFindQuery();
        RadaeePluginCallback.getInstance().didSearchTerm(this.mFindQuery, z);
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFSelectEnd(String str) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(this).inflate(R.layout.dlg_text, (ViewGroup) null);
        RadioGroup radioGroup = (RadioGroup) linearLayout.findViewById(R.id.rad_group);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setPositiveButton(R.string.ok, new e(radioGroup, str));
        builder.setNegativeButton(R.string.cancel, new f());
        builder.setTitle(R.string.process_selected_text);
        builder.setCancelable(false);
        builder.setView(linearLayout);
        builder.create().show();
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFZoomEnd() {
    }

    @Override // com.radaee.view.ILayoutView.PDFLayoutListener
    public void OnPDFZoomStart() {
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 10000 && i2 == 1) {
            boolean[] booleanArrayExtra = intent.getBooleanArrayExtra("removal");
            int[] intArrayExtra = intent.getIntArrayExtra("rotate");
            if (booleanArrayExtra == null || intArrayExtra == null) {
                return;
            }
            PDFThumbView pDFThumbViewGetThumbView = this.m_controller.GetThumbView();
            this.m_view.PDFSaveView();
            pDFThumbViewGetThumbView.thumbSave();
            Document documentPDFGetDoc = this.m_view.PDFGetDoc();
            int length = booleanArrayExtra.length;
            while (length > 0) {
                length--;
                if (booleanArrayExtra[length]) {
                    documentPDFGetDoc.RemovePage(length);
                } else if ((intArrayExtra[length] >> 16) != (intArrayExtra[length] & 65535)) {
                    documentPDFGetDoc.SetPageRotate(length, intArrayExtra[length] & 65535);
                }
            }
            pDFThumbViewGetThumbView.thumbRestore();
            this.m_view.PDFRestoreView();
            OnPDFPageModified(0);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        PDFViewController pDFViewController = this.m_controller;
        if (pDFViewController == null || pDFViewController.OnBackPressed()) {
            onClose(true);
        }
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
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this).inflate(R.layout.pdf_gllayout, (ViewGroup) null);
        this.m_layout = relativeLayout;
        this.m_view = (PDFGLLayoutView) relativeLayout.findViewById(R.id.pdf_view);
        RadaeePluginCallback.getInstance().setActivityListener(new a());
        RadaeePluginCallback.getInstance().willShowReader();
        Intent intent = getIntent();
        Document document = ms_tran_doc;
        if (document != null) {
            this.m_doc = document;
            this.m_path = ms_tran_path;
            ms_tran_doc = null;
            ms_tran_path = null;
            new g(true).execute(new Void[0]);
        } else {
            String stringExtra = intent.getStringExtra("PDFAsset");
            String stringExtra2 = intent.getStringExtra("PDFPath");
            String stringExtra3 = intent.getStringExtra("PDFPswd");
            String stringExtra4 = intent.getStringExtra("PDFHttp");
            if (stringExtra4 != null && stringExtra4 != "") {
                PDFHttpStream pDFHttpStream = new PDFHttpStream();
                this.m_http_stream = pDFHttpStream;
                pDFHttpStream.open(stringExtra4);
                Document document2 = new Document();
                this.m_doc = document2;
                ProcessOpenResult(document2.OpenStream(this.m_http_stream, stringExtra3));
            } else if (stringExtra != null && stringExtra != "") {
                PDFAssetStream pDFAssetStream = new PDFAssetStream();
                this.m_asset_stream = pDFAssetStream;
                pDFAssetStream.open(getAssets(), stringExtra);
                Document document3 = new Document();
                this.m_doc = document3;
                this.m_path = stringExtra;
                ProcessOpenResult(document3.OpenStream(this.m_asset_stream, stringExtra3));
            } else if (stringExtra2 != null && stringExtra2 != "") {
                Document document4 = new Document();
                this.m_doc = document4;
                ProcessOpenResult(document4.Open(stringExtra2, stringExtra3));
            }
        }
        setContentView(this.m_layout);
    }

    @Override // android.app.Activity
    @SuppressLint({"InlinedApi"})
    public void onDestroy() {
        RadaeePluginCallback.getInstance().willCloseReader();
        if (this.m_doc != null) {
            this.m_view.PDFClose();
            this.m_doc.Close();
            this.m_doc = null;
        }
        PDFAssetStream pDFAssetStream = this.m_asset_stream;
        if (pDFAssetStream != null) {
            pDFAssetStream.close();
            this.m_asset_stream = null;
        }
        PDFHttpStream pDFHttpStream = this.m_http_stream;
        if (pDFHttpStream != null) {
            pDFHttpStream.close();
            this.m_http_stream = null;
        }
        Global.RemoveTmp();
        super.onDestroy();
        RadaeePluginCallback.getInstance().didCloseReader();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (this.m_doc == null) {
            Document documentBundleRestore = Document.BundleRestore(bundle);
            this.m_doc = documentBundleRestore;
            this.m_view.PDFOpen(documentBundleRestore, this);
            PDFViewController pDFViewController = new PDFViewController(this.m_layout, this.m_view, this.m_path, (this.m_asset_stream == null && this.m_http_stream == null) ? false : true);
            this.m_controller = pDFViewController;
            pDFViewController.SetPagesListener(new b());
            this.need_save_doc = true;
        }
        this.m_view.BundleRestorePos(bundle);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.m_doc == null) {
            this.m_doc = this.m_view.PDFGetDoc();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Document document;
        super.onSaveInstanceState(bundle);
        this.m_view.BundleSavePos(bundle);
        if (!this.need_save_doc || (document = this.m_doc) == null) {
            return;
        }
        Document.BundleSave(bundle, document);
        this.m_doc = null;
    }
}
