package com.radaee.reader;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.util.BookmarkHandler;
import com.radaee.util.CommonUtil;
import com.radaee.util.PDFThumbView;
import com.radaee.util.RadaeePDFManager;
import com.radaee.util.RadaeePluginCallback;
import com.radaee.view.GLLayout;
import com.radaee.view.ILayoutView;
import com.radaee.view.PDFLayout;
import com.radaee.view.PDFViewThumb;
import com.radaee.viewlib.R;
import defpackage.p12;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.Bidi;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PDFViewController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {
    public static final int BAR_ANNOT = 2;
    public static final int BAR_CMD = 1;
    public static final int BAR_FIND = 3;
    public static final int BAR_NONE = 0;
    public static final int MODIFIED_AND_SAVED = 2;
    public static final int MODIFIED_NOT_SAVED = 1;
    public static final int NAVIGATION_SEEK = 1;
    public static final int NAVIGATION_THUMBS = 0;
    public static final int NOT_MODIFIED = 0;
    private static int sFileState;
    private View btn_add_bookmark;
    private ImageView btn_annot;
    private ImageView btn_annot_back;
    private ImageView btn_annot_editbox;
    private ImageView btn_annot_ink;
    private ImageView btn_annot_line;
    private ImageView btn_annot_note;
    private ImageView btn_annot_oval;
    private ImageView btn_annot_polygon;
    private ImageView btn_annot_polyline;
    private ImageView btn_annot_rect;
    private ImageView btn_annot_stamp;
    private ImageView btn_find;
    private ImageView btn_find_back;
    private ImageView btn_find_next;
    private ImageView btn_find_prev;
    private ImageView btn_more;
    private ImageView btn_outline;
    private View btn_pages_list;
    private View btn_print;
    private ImageView btn_redo;
    private View btn_save;
    private ImageView btn_select;
    private View btn_share;
    private View btn_show_bookmarks;
    private ImageView btn_undo;
    private ImageView btn_view;
    private EditText edit_find;
    private TextView lab_page;
    private PDFThumbView mThumbView;
    private PDFTopBar m_bar_annot;
    private PDFTopBar m_bar_cmd;
    private PDFTopBar m_bar_find;
    private PDFBotBar m_bar_seek;
    private String m_docPath;
    private boolean m_isAsset;
    private PDFMenu m_menu_more;
    private PDFMenu m_menu_view;
    private RelativeLayout m_parent;
    private PDFBotBar m_thumb_view;
    private ILayoutView m_view;
    private SeekBar seek_page;
    private View view_dual;
    private View view_horz;
    private View view_single;
    private View view_vert;
    private int m_bar_status = 0;
    private int mNavigationMode = Global.navigationMode;
    private boolean m_set = false;
    private String m_find_str = null;
    private RadaeePluginCallback.PDFControllerListener mControllerListner = new f();

    public class a implements PDFViewThumb.PDFThumbListener {
        public a() {
        }

        @Override // com.radaee.view.PDFViewThumb.PDFThumbListener
        public final void OnPageClicked(int i) {
            PDFViewController.this.m_view.PDFGotoPage(i);
        }
    }

    public class b implements TextView.OnEditorActionListener {
        public b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            PDFViewController.this.activateSearch(1);
            return true;
        }
    }

    public class c implements View.OnFocusChangeListener {
        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z) {
            if (z) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
            }
        }
    }

    public class d extends PrintDocumentAdapter {
        public int a = 0;
        public final /* synthetic */ String b;

        public d(String str) {
            this.b = str;
        }

        @Override // android.print.PrintDocumentAdapter
        public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
            this.a = PDFViewController.this.m_view.PDFGetDoc().GetPageCount();
            if (cancellationSignal.isCanceled()) {
                layoutResultCallback.onLayoutCancelled();
            } else if (this.a > 0) {
                layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(this.b).setContentType(0).setPageCount(this.a).build(), true);
            } else {
                layoutResultCallback.onLayoutFailed(PDFViewController.this.m_parent.getContext().getString(R.string.pdf_print_calculation_failed));
            }
        }

        @Override // android.print.PrintDocumentAdapter
        public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
            try {
                if (TextUtils.isEmpty(PDFViewController.this.m_docPath)) {
                    writeResultCallback.onWriteFailed(PDFViewController.this.m_parent.getContext().getString(R.string.pdf_print_not_available));
                    return;
                }
                InputStream inputStreamOpen = PDFViewController.this.m_isAsset ? PDFViewController.this.m_parent.getContext().getAssets().open(PDFViewController.this.m_docPath) : new FileInputStream(PDFViewController.this.m_docPath);
                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
                byte[] bArr = new byte[1024];
                if (cancellationSignal.isCanceled()) {
                    writeResultCallback.onWriteCancelled();
                    inputStreamOpen.close();
                    fileOutputStream.close();
                } else {
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i <= 0) {
                            writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                writeResultCallback.onWriteFailed(e.toString());
            }
        }
    }

    public class e implements BookmarkHandler.BookmarkListener {
        public e() {
        }

        @Override // com.radaee.util.BookmarkHandler.BookmarkListener
        public final void onBookmarkClickedListener(int i) {
            PDFViewController.this.m_view.PDFGotoPage(i);
        }
    }

    public class f implements RadaeePluginCallback.PDFControllerListener {
        public f() {
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final boolean flatAnnotAtPage(int i) {
            Page pageGetPage;
            if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened() || i >= PDFViewController.this.m_view.PDFGetDoc().GetPageCount() || (pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i)) == null || !pageGetPage.FlatAnnots() || i != PDFViewController.this.m_view.PDFGetCurrPage()) {
                return false;
            }
            PDFViewController.this.m_view.PDFUpdateCurrPage();
            return true;
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final boolean flatAnnots() {
            if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) {
                return false;
            }
            for (int i = 0; i < PDFViewController.this.m_view.PDFGetDoc().GetPageCount(); i++) {
                if (!flatAnnotAtPage(i)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final boolean onAddAnnotAttachment(String str) {
            return PDFViewController.this.m_view.PDFGetDoc() != null && PDFViewController.this.m_view.PDFGetDoc().IsOpened() && PDFViewController.this.m_view.PDFCanSave() && PDFViewController.this.m_view.PDFSetAttachment(str);
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final void onAddMarkupAnnotation(int i, int i2, int i3, int i4) {
            Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
            pageGetPage.ObjsStart();
            pageGetPage.AddAnnotMarkup(i3, i4, i2);
            pageGetPage.Close();
            PDFViewController.this.m_view.PDFUpdateCurrPage();
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final void onAddTextAnnotation(int i, float f, float f2, String str, String str2) {
            Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
            pageGetPage.AddAnnotText(new float[]{f, f2});
            Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(pageGetPage.GetAnnotCount() - 1);
            annotationGetAnnot.SetPopupText(str);
            annotationGetAnnot.SetPopupSubject(str2);
            pageGetPage.Close();
            PDFViewController.this.m_view.PDFUpdateCurrPage();
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final boolean onEncryptDocAs(String str, String str2, String str3, int i, int i2, byte[] bArr) {
            return PDFViewController.this.m_view.PDFGetDoc() != null && PDFViewController.this.m_view.PDFGetDoc().IsOpened() && PDFViewController.this.m_view.PDFGetDoc().EncryptAs(str, str2, str3, i, i2, bArr);
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final int onGetCharIndex(int i, float f, float f2) {
            Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
            pageGetPage.ObjsStart();
            int iObjsGetCharIndex = pageGetPage.ObjsGetCharIndex(new float[]{f, f2});
            pageGetPage.Close();
            return iObjsGetCharIndex;
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetJsonFormFields() {
            try {
                if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) {
                    return "Document not set";
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < PDFViewController.this.m_view.PDFGetDoc().GetPageCount(); i++) {
                    Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
                    pageGetPage.ObjsStart();
                    JSONObject jSONObjectConstructPageJsonFormFields = CommonUtil.constructPageJsonFormFields(pageGetPage, i);
                    if (jSONObjectConstructPageJsonFormFields != null) {
                        jSONArray.put(jSONObjectConstructPageJsonFormFields);
                    }
                }
                if (jSONArray.length() <= 0) {
                    return "";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Pages", jSONArray);
                return jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                return "ERROR";
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetJsonFormFieldsAtPage(int i) {
            if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) {
                return "Document not set";
            }
            if (i >= PDFViewController.this.m_view.PDFGetDoc().GetPageCount()) {
                return "Page index error";
            }
            Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
            JSONObject jSONObjectConstructPageJsonFormFields = CommonUtil.constructPageJsonFormFields(pageGetPage, i);
            pageGetPage.Close();
            return jSONObjectConstructPageJsonFormFields != null ? jSONObjectConstructPageJsonFormFields.toString() : "";
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetMarkupAnnotationDetails(int i) {
            Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < pageGetPage.GetAnnotCount(); i2++) {
                Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(i2);
                if (annotationGetAnnot.GetType() >= 9 && annotationGetAnnot.GetType() <= 12) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(TtmlNode.LEFT, annotationGetAnnot.GetRect()[0]);
                        jSONObject.put("bottom", annotationGetAnnot.GetRect()[1]);
                        jSONObject.put(TtmlNode.RIGHT, annotationGetAnnot.GetRect()[2]);
                        jSONObject.put("top", annotationGetAnnot.GetRect()[3]);
                        jSONObject.put("type", annotationGetAnnot.GetType());
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
            pageGetPage.Close();
            return jSONArray.toString();
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetPDFCoordinates(int i, int i2) {
            GLLayout.PDFPos pDFPosPDFGetPos;
            float f;
            float f2;
            int i3;
            JSONObject jSONObject = new JSONObject();
            if (PDFViewController.this.m_view instanceof PDFLayoutView) {
                PDFLayout.PDFPos pDFPosPDFGetPos2 = ((PDFLayoutView) PDFViewController.this.m_view).PDFGetPos(i, i2);
                if (pDFPosPDFGetPos2 == null) {
                    return "ERROR";
                }
                f = pDFPosPDFGetPos2.x;
                f2 = pDFPosPDFGetPos2.y;
                i3 = pDFPosPDFGetPos2.pageno;
            } else {
                if (!(PDFViewController.this.m_view instanceof PDFGLLayoutView) || (pDFPosPDFGetPos = ((PDFGLLayoutView) PDFViewController.this.m_view).PDFGetPos(i, i2)) == null) {
                    return "ERROR";
                }
                f = pDFPosPDFGetPos.x;
                f2 = pDFPosPDFGetPos.y;
                i3 = pDFPosPDFGetPos.pageno;
            }
            try {
                jSONObject.put("x", f);
                jSONObject.put("y", f2);
                jSONObject.put("pageno", i3);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "ERROR";
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetPDFRect(int i, int i2, int i3, int i4) {
            PDFGLLayoutView pDFGLLayoutView;
            GLLayout.PDFPos pDFPosPDFGetPos;
            float f;
            float f2;
            float f3;
            float f4;
            int i5;
            JSONObject jSONObject = new JSONObject();
            if (PDFViewController.this.m_view instanceof PDFLayoutView) {
                PDFLayoutView pDFLayoutView = (PDFLayoutView) PDFViewController.this.m_view;
                PDFLayout.PDFPos pDFPosPDFGetPos2 = pDFLayoutView.PDFGetPos(i, i2);
                if (pDFPosPDFGetPos2 == null) {
                    return "ERROR";
                }
                f = pDFPosPDFGetPos2.x;
                f2 = pDFPosPDFGetPos2.y;
                PDFLayout.PDFPos pDFPosPDFGetPos3 = pDFLayoutView.PDFGetPos(i3, i4);
                if (pDFPosPDFGetPos3 == null) {
                    return "ERROR";
                }
                f3 = pDFPosPDFGetPos3.x;
                f4 = pDFPosPDFGetPos3.y;
                i5 = pDFPosPDFGetPos2.pageno;
            } else {
                if (!(PDFViewController.this.m_view instanceof PDFGLLayoutView) || (pDFPosPDFGetPos = (pDFGLLayoutView = (PDFGLLayoutView) PDFViewController.this.m_view).PDFGetPos(i, i2)) == null) {
                    return "ERROR";
                }
                f = pDFPosPDFGetPos.x;
                f2 = pDFPosPDFGetPos.y;
                GLLayout.PDFPos pDFPosPDFGetPos4 = pDFGLLayoutView.PDFGetPos(i3, i4);
                if (pDFPosPDFGetPos4 == null) {
                    return "ERROR";
                }
                f3 = pDFPosPDFGetPos4.x;
                f4 = pDFPosPDFGetPos4.y;
                i5 = pDFPosPDFGetPos.pageno;
            }
            try {
                jSONObject.put(TtmlNode.LEFT, f);
                jSONObject.put("top", f2);
                jSONObject.put(TtmlNode.RIGHT, f3);
                jSONObject.put("bottom", f4);
                jSONObject.put("pageno", i5);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "ERROR";
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final int onGetPageCount() {
            if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) {
                return -1;
            }
            return PDFViewController.this.m_view.PDFGetDoc().GetPageCount();
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetPageText(int i) {
            return (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) ? "Document not set" : i >= PDFViewController.this.m_view.PDFGetDoc().GetPageCount() ? "Page index error" : CommonUtil.getPageText(PDFViewController.this.m_view.PDFGetDoc(), i);
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetScreenCoordinates(int i, float f, float f2) {
            int iGetScreenX = PDFViewController.this.m_view.GetScreenX(f, i);
            int iGetScreenY = PDFViewController.this.m_view.GetScreenY(f2, i);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("x", iGetScreenX);
                jSONObject.put("y", iGetScreenY);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "ERROR";
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetScreenRect(int i, float f, float f2, float f3, float f4) {
            int iGetScreenX = PDFViewController.this.m_view.GetScreenX(f, i);
            int iGetScreenX2 = PDFViewController.this.m_view.GetScreenX(f3, i);
            int iGetScreenY = PDFViewController.this.m_view.GetScreenY(f2, i);
            int iGetScreenY2 = PDFViewController.this.m_view.GetScreenY(f4, i);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TtmlNode.LEFT, iGetScreenX);
                jSONObject.put("top", iGetScreenY);
                jSONObject.put(TtmlNode.RIGHT, iGetScreenX2);
                jSONObject.put("bottom", iGetScreenY2);
                jSONObject.put("pageno", i);
                return jSONObject.toString();
            } catch (JSONException unused) {
                return "ERROR";
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onGetTextAnnotationDetails(int i) {
            Page pageGetPage = PDFViewController.this.m_view.PDFGetDoc().GetPage(i);
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < pageGetPage.GetAnnotCount(); i2++) {
                try {
                    Page.Annotation annotationGetAnnot = pageGetPage.GetAnnot(i2);
                    if (annotationGetAnnot.GetType() == 1) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(TtmlNode.LEFT, annotationGetAnnot.GetRect()[0]);
                        jSONObject.put("bottom", annotationGetAnnot.GetRect()[1]);
                        jSONObject.put(TtmlNode.RIGHT, annotationGetAnnot.GetRect()[2]);
                        jSONObject.put("top", annotationGetAnnot.GetRect()[3]);
                        jSONObject.put("subject", annotationGetAnnot.GetPopupSubject());
                        jSONObject.put("text", annotationGetAnnot.GetPopupText());
                        jSONArray.put(jSONObject);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            pageGetPage.Close();
            return jSONArray.toString();
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String onSetFormFieldsWithJSON(String str) {
            if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) {
                return "Document not set";
            }
            if (!PDFViewController.this.m_view.PDFCanSave()) {
                return "Document instance is readonly";
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.optJSONArray("Pages") == null) {
                    return "\"Pages\" attribute is missing";
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Pages");
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    CommonUtil.parsePageJsonFormFields(jSONArrayOptJSONArray.getJSONObject(i), PDFViewController.this.m_view.PDFGetDoc());
                }
                PDFViewController.this.m_view.PDFUpdateCurrPage();
                return "property set successfully";
            } catch (Exception e) {
                e.printStackTrace();
                return "ERROR";
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final void onSetIconsBGColor(int i) {
            try {
                PDFViewController.this.btn_view.setColorFilter(i);
                PDFViewController.this.btn_find.setColorFilter(i);
                PDFViewController.this.btn_find_back.setColorFilter(i);
                PDFViewController.this.btn_find_next.setColorFilter(i);
                PDFViewController.this.btn_find_prev.setColorFilter(i);
                PDFViewController.this.btn_annot.setColorFilter(i);
                PDFViewController.this.btn_select.setColorFilter(i);
                PDFViewController.this.btn_outline.setColorFilter(i);
                PDFViewController.this.btn_undo.setColorFilter(i);
                PDFViewController.this.btn_redo.setColorFilter(i);
                PDFViewController.this.btn_more.setColorFilter(i);
                PDFViewController.this.btn_annot_back.setColorFilter(i);
                PDFViewController.this.btn_annot_polygon.setColorFilter(i);
                PDFViewController.this.btn_annot_polyline.setColorFilter(i);
                PDFViewController.this.btn_annot_ink.setColorFilter(i);
                PDFViewController.this.btn_annot_line.setColorFilter(i);
                PDFViewController.this.btn_annot_rect.setColorFilter(i);
                PDFViewController.this.btn_annot_oval.setColorFilter(i);
                PDFViewController.this.btn_annot_stamp.setColorFilter(i);
                PDFViewController.this.btn_annot_note.setColorFilter(i);
                PDFViewController.this.btn_annot_editbox.setColorFilter(i);
                ((ImageView) PDFViewController.this.view_vert.findViewById(R.id.imageView1)).setColorFilter(i);
                ((ImageView) PDFViewController.this.view_horz.findViewById(R.id.horz)).setColorFilter(i);
                ((ImageView) PDFViewController.this.view_single.findViewById(R.id.imageView2)).setColorFilter(i);
                ((ImageView) PDFViewController.this.view_dual.findViewById(R.id.imageView3)).setColorFilter(i);
                ((ImageView) PDFViewController.this.btn_add_bookmark.findViewById(R.id.add_bookmark_icon)).setColorFilter(i);
                ((ImageView) PDFViewController.this.btn_show_bookmarks.findViewById(R.id.show_bookmarks_icon)).setColorFilter(i);
                ((ImageView) PDFViewController.this.btn_save.findViewById(R.id.save_icon)).setColorFilter(i);
                ((ImageView) PDFViewController.this.btn_print.findViewById(R.id.print_icon)).setColorFilter(i);
                ((ImageView) PDFViewController.this.btn_share.findViewById(R.id.share_icon)).setColorFilter(i);
            } catch (Exception e) {
                e.getMessage();
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final void onSetImmersive(boolean z) {
            int i = PDFViewController.this.m_bar_status;
            if (i == 0) {
                if (z) {
                    return;
                }
                PDFViewController.this.m_bar_cmd.BarShow();
                if (PDFViewController.this.mNavigationMode == 0) {
                    PDFViewController.this.m_thumb_view.BarShow();
                } else if (PDFViewController.this.mNavigationMode == 1) {
                    PDFViewController.this.m_bar_seek.BarShow();
                }
                PDFViewController.this.m_bar_status = 1;
                return;
            }
            if (i == 1) {
                if (z) {
                    PDFViewController.this.m_menu_view.MenuDismiss();
                    PDFViewController.this.m_menu_more.MenuDismiss();
                    PDFViewController.this.m_bar_cmd.BarHide();
                    if (PDFViewController.this.mNavigationMode == 0) {
                        PDFViewController.this.m_thumb_view.BarHide();
                    } else if (PDFViewController.this.mNavigationMode == 1) {
                        PDFViewController.this.m_bar_seek.BarHide();
                    }
                    PDFViewController.this.m_bar_status = 0;
                    return;
                }
                return;
            }
            if (i != 2) {
                if (i == 3 && z) {
                    PDFViewController.this.m_bar_find.BarHide();
                    PDFViewController.this.m_bar_status = 0;
                    return;
                }
                return;
            }
            PDFViewController pDFViewController = PDFViewController.this;
            pDFViewController.SetBtnChecked(pDFViewController.btn_annot_polygon, false);
            PDFViewController pDFViewController2 = PDFViewController.this;
            pDFViewController2.SetBtnChecked(pDFViewController2.btn_annot_polyline, false);
            PDFViewController pDFViewController3 = PDFViewController.this;
            pDFViewController3.SetBtnChecked(pDFViewController3.btn_annot_ink, false);
            PDFViewController pDFViewController4 = PDFViewController.this;
            pDFViewController4.SetBtnChecked(pDFViewController4.btn_annot_line, false);
            PDFViewController pDFViewController5 = PDFViewController.this;
            pDFViewController5.SetBtnChecked(pDFViewController5.btn_annot_rect, false);
            PDFViewController pDFViewController6 = PDFViewController.this;
            pDFViewController6.SetBtnChecked(pDFViewController6.btn_annot_oval, false);
            PDFViewController pDFViewController7 = PDFViewController.this;
            pDFViewController7.SetBtnChecked(pDFViewController7.btn_annot_editbox, false);
            PDFViewController pDFViewController8 = PDFViewController.this;
            pDFViewController8.SetBtnChecked(pDFViewController8.btn_annot_stamp, false);
            PDFViewController pDFViewController9 = PDFViewController.this;
            pDFViewController9.SetBtnChecked(pDFViewController9.btn_annot_note, false);
            if (z) {
                PDFViewController.this.m_bar_annot.BarHide();
                PDFViewController.this.m_bar_status = 0;
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final void onSetToolbarBGColor(int i) {
            try {
                PDFViewController.this.m_bar_cmd.BarGetView().getBackground().setColorFilter(i, PorterDuff.Mode.SRC_IN);
                PDFViewController.this.m_bar_annot.BarGetView().getBackground().setColorFilter(i, PorterDuff.Mode.SRC_IN);
                PDFViewController.this.m_menu_view.MenuGetView().getBackground().setColorFilter(i, PorterDuff.Mode.SRC_IN);
                PDFViewController.this.m_menu_more.MenuGetView().getBackground().setColorFilter(i, PorterDuff.Mode.SRC_IN);
            } catch (Exception e) {
                e.getMessage();
            }
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final String renderAnnotToFile(int i, int i2, String str, int i3, int i4) {
            return (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) ? "Document not set" : i >= PDFViewController.this.m_view.PDFGetDoc().GetPageCount() ? "Page index error" : CommonUtil.renderAnnotToFile(PDFViewController.this.m_view.PDFGetDoc(), i, i2, str, i3, i4);
        }

        @Override // com.radaee.util.RadaeePluginCallback.PDFControllerListener
        public final boolean saveDocumentToPath(String str, String str2) {
            if (str.indexOf("file://") != -1) {
                str = str.substring(str.indexOf("file://") + 7);
            }
            String str3 = str;
            if (PDFViewController.this.m_view.PDFGetDoc() == null || !PDFViewController.this.m_view.PDFGetDoc().IsOpened()) {
                return false;
            }
            if (!PDFViewController.this.m_view.PDFGetDoc().IsEncrypted()) {
                return PDFViewController.this.m_view.PDFGetDoc().SaveAs(str3, false);
            }
            return PDFViewController.this.m_view.PDFGetDoc().EncryptAs(str3, str2, str2, 4, 4, "123456789abcdefghijklmnopqrstuvw".getBytes());
        }
    }

    public PDFViewController(RelativeLayout relativeLayout, ILayoutView iLayoutView, String str, boolean z) {
        this.m_parent = relativeLayout;
        this.m_view = iLayoutView;
        this.m_docPath = str;
        this.m_isAsset = z;
        sFileState = 0;
        this.m_bar_cmd = new PDFTopBar(relativeLayout, R.layout.bar_cmd);
        this.m_bar_find = new PDFTopBar(this.m_parent, R.layout.bar_find);
        this.m_bar_annot = new PDFTopBar(this.m_parent, R.layout.bar_annot);
        this.m_menu_view = new PDFMenu(this.m_parent, R.layout.pop_view, 160, 180);
        this.m_menu_more = new PDFMenu(this.m_parent, R.layout.pop_more, 180, 220);
        RelativeLayout relativeLayout2 = (RelativeLayout) this.m_bar_cmd.BarGetView();
        this.btn_view = (ImageView) relativeLayout2.findViewById(R.id.btn_view);
        this.btn_find = (ImageView) relativeLayout2.findViewById(R.id.btn_find);
        this.btn_annot = (ImageView) relativeLayout2.findViewById(R.id.btn_annot);
        this.btn_select = (ImageView) relativeLayout2.findViewById(R.id.btn_select);
        this.btn_outline = (ImageView) relativeLayout2.findViewById(R.id.btn_outline);
        this.btn_undo = (ImageView) relativeLayout2.findViewById(R.id.btn_undo);
        this.btn_redo = (ImageView) relativeLayout2.findViewById(R.id.btn_redo);
        this.btn_more = (ImageView) relativeLayout2.findViewById(R.id.btn_more);
        RelativeLayout relativeLayout3 = (RelativeLayout) this.m_bar_find.BarGetView();
        int i = R.id.btn_back;
        this.btn_find_back = (ImageView) relativeLayout3.findViewById(i);
        this.btn_find_prev = (ImageView) relativeLayout3.findViewById(R.id.btn_left);
        this.btn_find_next = (ImageView) relativeLayout3.findViewById(R.id.btn_right);
        this.edit_find = (EditText) relativeLayout3.findViewById(R.id.txt_find);
        RelativeLayout relativeLayout4 = (RelativeLayout) this.m_bar_annot.BarGetView();
        this.btn_annot_back = (ImageView) relativeLayout4.findViewById(i);
        this.btn_annot_ink = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_ink);
        this.btn_annot_polygon = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_polygon);
        this.btn_annot_polyline = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_polyline);
        this.btn_annot_line = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_line);
        this.btn_annot_rect = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_rect);
        this.btn_annot_oval = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_oval);
        this.btn_annot_stamp = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_stamp);
        this.btn_annot_note = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_note);
        this.btn_annot_editbox = (ImageView) relativeLayout4.findViewById(R.id.btn_annot_editbox);
        RelativeLayout relativeLayout5 = (RelativeLayout) this.m_menu_view.MenuGetView();
        this.view_vert = relativeLayout5.findViewById(R.id.view_vert);
        this.view_horz = relativeLayout5.findViewById(R.id.view_horz);
        this.view_single = relativeLayout5.findViewById(R.id.view_single);
        this.view_dual = relativeLayout5.findViewById(R.id.view_dual);
        RelativeLayout relativeLayout6 = (RelativeLayout) this.m_menu_more.MenuGetView();
        this.btn_save = relativeLayout6.findViewById(R.id.save);
        this.btn_print = relativeLayout6.findViewById(R.id.print);
        this.btn_share = relativeLayout6.findViewById(R.id.share);
        this.btn_pages_list = relativeLayout6.findViewById(R.id.edit_pages);
        this.btn_add_bookmark = relativeLayout6.findViewById(R.id.add_bookmark);
        this.btn_show_bookmarks = relativeLayout6.findViewById(R.id.show_bookmarks);
        this.btn_view.setOnClickListener(this);
        this.btn_find.setOnClickListener(this);
        this.btn_annot.setOnClickListener(this);
        this.btn_select.setOnClickListener(this);
        this.btn_outline.setOnClickListener(this);
        this.btn_undo.setOnClickListener(this);
        this.btn_redo.setOnClickListener(this);
        this.btn_more.setOnClickListener(this);
        this.btn_save.setOnClickListener(this);
        this.btn_print.setOnClickListener(this);
        this.btn_share.setOnClickListener(this);
        this.btn_add_bookmark.setOnClickListener(this);
        this.btn_show_bookmarks.setOnClickListener(this);
        this.btn_find_back.setOnClickListener(this);
        this.btn_find_prev.setOnClickListener(this);
        this.btn_find_next.setOnClickListener(this);
        this.btn_annot_back.setOnClickListener(this);
        this.btn_annot_ink.setOnClickListener(this);
        this.btn_annot_polygon.setOnClickListener(this);
        this.btn_annot_polyline.setOnClickListener(this);
        this.btn_annot_line.setOnClickListener(this);
        this.btn_annot_rect.setOnClickListener(this);
        this.btn_annot_oval.setOnClickListener(this);
        this.btn_annot_stamp.setOnClickListener(this);
        this.btn_annot_note.setOnClickListener(this);
        this.btn_annot_editbox.setOnClickListener(this);
        this.view_vert.setOnClickListener(this);
        this.view_horz.setOnClickListener(this);
        this.view_single.setOnClickListener(this);
        this.view_dual.setOnClickListener(this);
        SetBtnEnabled(this.btn_annot, this.m_view.PDFCanSave());
        SetBtnEnabled(this.btn_save, this.m_view.PDFCanSave());
        SetBtnEnabled(this.btn_print, this.m_view.PDFCanSave() || this.m_isAsset);
        if (!Global.isLicenseActivated()) {
            this.btn_find.setVisibility(8);
            this.btn_annot.setVisibility(8);
            this.btn_select.setVisibility(8);
            this.btn_undo.setVisibility(8);
            this.btn_redo.setVisibility(8);
        } else if (Global.mLicenseType == 0) {
            this.btn_annot.setVisibility(8);
            this.btn_select.setVisibility(8);
            this.btn_undo.setVisibility(8);
            this.btn_redo.setVisibility(8);
        }
        RadaeePluginCallback.getInstance().setControllerListener(this.mControllerListner);
        BookmarkHandler.setDbPath(this.m_parent.getContext().getFilesDir() + File.separator + "Bookmarks.db");
        if (Build.VERSION.SDK_INT < 19) {
            this.btn_print.setVisibility(8);
        }
        int i2 = this.mNavigationMode;
        if (i2 == 0) {
            PDFBotBar pDFBotBar = new PDFBotBar(this.m_parent, R.layout.thumb_view);
            this.m_thumb_view = pDFBotBar;
            PDFThumbView pDFThumbView = (PDFThumbView) pDFBotBar.BarGetView().findViewById(R.id.thumb_view);
            this.mThumbView = pDFThumbView;
            pDFThumbView.thumbOpen(this.m_view.PDFGetDoc(), new a(), Global.rtol);
        } else if (i2 == 1) {
            PDFBotBar pDFBotBar2 = new PDFBotBar(this.m_parent, R.layout.bar_seek);
            this.m_bar_seek = pDFBotBar2;
            RelativeLayout relativeLayout7 = (RelativeLayout) pDFBotBar2.BarGetView();
            TextView textView = (TextView) relativeLayout7.findViewById(R.id.lab_page);
            this.lab_page = textView;
            textView.setTextColor(-1);
            SeekBar seekBar = (SeekBar) relativeLayout7.findViewById(R.id.seek_page);
            this.seek_page = seekBar;
            seekBar.setOnSeekBarChangeListener(this);
            this.seek_page.setMax(this.m_view.PDFGetDoc().GetPageCount() - 1);
        }
        EditText editText = this.edit_find;
        if (editText != null) {
            editText.setOnEditorActionListener(new b());
            this.edit_find.setOnFocusChangeListener(new c());
        }
        this.btn_save.setVisibility(RadaeePDFManager.sHideSaveButton ? 8 : 0);
        this.btn_more.setVisibility(RadaeePDFManager.sHideMoreButton ? 8 : 0);
        this.btn_undo.setVisibility(RadaeePDFManager.sHideUndoButton ? 8 : 0);
        this.btn_redo.setVisibility(RadaeePDFManager.sHideRedoButton ? 8 : 0);
        this.btn_print.setVisibility(RadaeePDFManager.sHidePrintButton ? 8 : 0);
        this.btn_annot.setVisibility(RadaeePDFManager.sHideAnnotButton ? 8 : 0);
        this.btn_find.setVisibility(RadaeePDFManager.sHideSearchButton ? 8 : 0);
        this.btn_share.setVisibility(RadaeePDFManager.sHideShareButton ? 8 : 0);
        this.btn_select.setVisibility(RadaeePDFManager.sHideSelectButton ? 8 : 0);
        this.btn_view.setVisibility(RadaeePDFManager.sHideViewModeButton ? 8 : 0);
        this.btn_outline.setVisibility(RadaeePDFManager.sHideOutlineButton ? 8 : 0);
        this.btn_add_bookmark.setVisibility(RadaeePDFManager.sHideAddBookmarkButton ? 8 : 0);
        this.btn_show_bookmarks.setVisibility(RadaeePDFManager.sHideShowBookmarksButton ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void SetBtnChecked(ImageView imageView, boolean z) {
        if (z) {
            imageView.setBackgroundResource(R.color.btn_pressed_color);
        } else {
            imageView.setBackgroundColor(0);
        }
        this.m_set = z;
    }

    private void SetBtnEnabled(View view, boolean z) {
        if (z) {
            view.setEnabled(true);
            view.setBackgroundColor(0);
        } else {
            view.setEnabled(false);
            view.setBackgroundResource(R.color.btn_disabled_color);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void activateSearch(int i) {
        String string = this.edit_find.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ((InputMethodManager) this.m_parent.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.edit_find.getWindowToken(), 0);
        String strBidiFormatCheck = bidiFormatCheck(string);
        if (strBidiFormatCheck.equals(this.m_find_str)) {
            this.m_view.PDFFind(i);
            return;
        }
        this.m_find_str = strBidiFormatCheck;
        this.m_view.PDFFindStart(strBidiFormatCheck, Global.g_case_sensitive, Global.g_match_whole_word);
        this.m_view.PDFFind(i);
    }

    private void addToBookmarks() {
        try {
            if (TextUtils.isEmpty(this.m_docPath)) {
                Toast.makeText(this.m_parent.getContext(), R.string.bookmark_error, 0).show();
            } else {
                Toast.makeText(this.m_parent.getContext(), new RadaeePDFManager().addToBookmarks(this.m_parent.getContext(), this.m_docPath, this.m_view.PDFGetCurrPage(), this.m_parent.getContext().getString(R.string.bookmark_label, Integer.valueOf(this.m_view.PDFGetCurrPage() + 1))), 0).show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private String bidiFormatCheck(String str) {
        if (!Global.selRTOL) {
            return str;
        }
        Bidi bidi = new Bidi(str, -1);
        if (!bidi.isMixed() && !bidi.isLeftToRight()) {
            return str;
        }
        int baseLevel = bidi.getBaseLevel();
        String string = "";
        String string2 = string;
        for (int i = 0; i < bidi.getLength(); i++) {
            if (bidi.getLevelAt(i) != baseLevel || bidi.isLeftToRight()) {
                StringBuilder sbA = p12.a(string2);
                sbA.append(str.charAt(i));
                string2 = sbA.toString();
                int i2 = i + 1;
                if (i2 == bidi.getLength() || (i2 < bidi.getLength() && bidi.getLevelAt(i2) == baseLevel && !bidi.isLeftToRight())) {
                    StringBuilder sbA2 = p12.a(string);
                    sbA2.append(new StringBuilder(string2).reverse().toString());
                    string = sbA2.toString();
                    string2 = "";
                }
            } else {
                StringBuilder sbA3 = p12.a(string);
                sbA3.append(str.charAt(i));
                string = sbA3.toString();
            }
        }
        return string;
    }

    public static int getFileState() {
        return sFileState;
    }

    @TargetApi(19)
    private void printPDF() {
        String string;
        PrintManager printManager = (PrintManager) this.m_parent.getContext().getSystemService("print");
        if (TextUtils.isEmpty(this.m_docPath)) {
            String str = UUID.randomUUID().toString() + ".pdf";
            StringBuilder sbA = p12.a("");
            sbA.append(TextUtils.substring(str, str.lastIndexOf("/") + 1, str.length()).replace(".pdf", "_print.pdf"));
            string = sbA.toString();
        } else {
            String str2 = this.m_docPath;
            StringBuilder sbA2 = p12.a("");
            sbA2.append(TextUtils.substring(str2, str2.lastIndexOf("/") + 1, str2.length()).replace(".pdf", "_print.pdf"));
            string = sbA2.toString();
        }
        printManager.print(string, new d(string), null);
    }

    private void sharePDF() {
        if (TextUtils.isEmpty(this.m_docPath)) {
            Toast.makeText(this.m_parent.getContext(), R.string.pdf_share_not_available, 0).show();
            return;
        }
        Uri uriFromFile = Uri.fromFile(new File(this.m_docPath));
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.STREAM", uriFromFile);
        this.m_parent.getContext().startActivity(intent);
    }

    private void showBookmarks() {
        if (TextUtils.isEmpty(this.m_docPath)) {
            Toast.makeText(this.m_parent.getContext(), R.string.bookmark_error, 0).show();
        } else {
            BookmarkHandler.showBookmarks(this.m_parent.getContext(), this.m_docPath, new e());
        }
    }

    public PDFThumbView GetThumbView() {
        return this.mThumbView;
    }

    public void OnAnnotTapped(Page.Annotation annotation) {
        int i = this.m_bar_status;
        if (i == 1) {
            if (annotation != null) {
                this.m_bar_cmd.BarHide();
                int i2 = this.mNavigationMode;
                if (i2 == 0) {
                    this.m_thumb_view.BarHide();
                } else if (i2 == 1) {
                    this.m_bar_seek.BarHide();
                }
                this.m_bar_status = 0;
                return;
            }
            return;
        }
        if (i == 2) {
            if (annotation != null) {
                this.m_bar_annot.BarHide();
                this.m_bar_status = 0;
                return;
            }
            return;
        }
        if (i == 3 && annotation != null) {
            this.m_bar_find.BarHide();
            this.m_bar_status = 0;
        }
    }

    public boolean OnBackPressed() {
        int i = this.m_bar_status;
        if (i == 0) {
            return true;
        }
        if (i == 1) {
            if (this.m_set) {
                OnSelectEnd();
            }
            this.m_menu_view.MenuDismiss();
            this.m_menu_more.MenuDismiss();
            this.m_bar_cmd.BarHide();
            int i2 = this.mNavigationMode;
            if (i2 == 0) {
                this.m_thumb_view.BarHide();
            } else if (i2 == 1) {
                this.m_bar_seek.BarHide();
            }
            this.m_bar_status = 0;
            return false;
        }
        if (i != 2) {
            if (i != 3) {
                return false;
            }
            this.m_bar_find.BarHide();
            this.m_bar_status = 0;
            ((InputMethodManager) this.m_parent.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.edit_find.getWindowToken(), 0);
            this.m_find_str = null;
            this.m_view.PDFFindEnd();
            return false;
        }
        if (this.m_set) {
            this.m_view.PDFCancelAnnot();
            this.m_set = false;
            boolean zPDFCanSave = this.m_view.PDFCanSave();
            SetBtnEnabled(this.btn_annot_ink, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_polygon, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_polyline, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_line, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_rect, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_oval, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_stamp, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_note, zPDFCanSave);
            SetBtnEnabled(this.btn_annot_editbox, zPDFCanSave);
        }
        this.m_bar_annot.BarHide();
        this.m_bar_status = 0;
        return false;
    }

    public void OnBlankTapped() {
        int i = this.m_bar_status;
        if (i == 0) {
            this.m_bar_cmd.BarShow();
            int i2 = this.mNavigationMode;
            if (i2 == 0) {
                this.m_thumb_view.BarShow();
            } else if (i2 == 1) {
                this.m_bar_seek.BarShow();
            }
            this.m_bar_status = 1;
            return;
        }
        if (i != 1) {
            if (i == 2) {
                this.m_bar_annot.BarHide();
                this.m_bar_status = 0;
                return;
            } else {
                if (i != 3) {
                    return;
                }
                this.m_bar_find.BarHide();
                this.m_bar_status = 0;
                ((InputMethodManager) this.m_parent.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.edit_find.getWindowToken(), 0);
                return;
            }
        }
        this.m_menu_view.MenuDismiss();
        this.m_menu_more.MenuDismiss();
        this.m_bar_cmd.BarHide();
        int i3 = this.mNavigationMode;
        if (i3 == 0) {
            this.m_thumb_view.BarHide();
        } else if (i3 == 1) {
            this.m_bar_seek.BarHide();
        }
        this.m_bar_status = 0;
    }

    public void OnPageChanged(int i) {
        int i2 = this.mNavigationMode;
        if (i2 == 1) {
            this.lab_page.setText(String.format(Locale.ENGLISH, "%d", Integer.valueOf(i + 1)));
            this.seek_page.setProgress(i);
        } else if (i2 == 0) {
            this.mThumbView.thumbGotoPage(i);
        }
    }

    public void OnSelectEnd() {
        this.m_view.PDFSetSelect();
        SetBtnChecked(this.btn_select, false);
        SetBtnEnabled(this.btn_view, true);
        SetBtnEnabled(this.btn_find, true);
        SetBtnEnabled(this.btn_annot, this.m_view.PDFCanSave());
    }

    public void SetPagesListener(View.OnClickListener onClickListener) {
        this.btn_pages_list.setOnClickListener(onClickListener);
    }

    public String getFindQuery() {
        return this.m_find_str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.btn_view) {
            this.m_menu_view.MenuShow(0, this.m_bar_cmd.BarGetHeight());
            return;
        }
        if (view == this.btn_select) {
            if (this.m_set) {
                OnSelectEnd();
                return;
            }
            this.m_view.PDFSetSelect();
            SetBtnChecked(this.btn_select, true);
            SetBtnEnabled(this.btn_view, false);
            SetBtnEnabled(this.btn_find, false);
            SetBtnEnabled(this.btn_annot, false);
            return;
        }
        if (view == this.btn_outline) {
            CommonUtil.showPDFOutlines(this.m_view, this.m_parent.getContext());
            return;
        }
        if (view == this.btn_find) {
            this.m_bar_cmd.BarSwitch(this.m_bar_find);
            int i = this.mNavigationMode;
            if (i == 0) {
                this.m_thumb_view.BarHide();
            } else if (i == 1) {
                this.m_bar_seek.BarHide();
            }
            this.m_bar_status = 3;
            return;
        }
        if (view == this.btn_undo) {
            this.m_view.PDFUndo();
            return;
        }
        if (view == this.btn_redo) {
            this.m_view.PDFRedo();
            return;
        }
        if (view == this.btn_more) {
            this.m_menu_more.MenuShow(this.m_parent.getWidth() - this.m_menu_more.getWidth(), this.m_bar_cmd.BarGetHeight());
            return;
        }
        if (view == this.btn_save) {
            savePDF();
            this.m_menu_more.MenuDismiss();
            return;
        }
        if (view == this.btn_print) {
            printPDF();
            this.m_menu_more.MenuDismiss();
            return;
        }
        if (view == this.btn_share) {
            sharePDF();
            this.m_menu_more.MenuDismiss();
            return;
        }
        if (view == this.btn_add_bookmark) {
            addToBookmarks();
            this.m_menu_more.MenuDismiss();
            return;
        }
        if (view == this.btn_show_bookmarks) {
            showBookmarks();
            this.m_menu_more.MenuDismiss();
            return;
        }
        if (view == this.btn_find_prev) {
            activateSearch(-1);
            return;
        }
        if (view == this.btn_find_next) {
            activateSearch(1);
            return;
        }
        if (view == this.btn_annot) {
            this.m_bar_cmd.BarSwitch(this.m_bar_annot);
            int i2 = this.mNavigationMode;
            if (i2 == 0) {
                this.m_thumb_view.BarHide();
            } else if (i2 == 1) {
                this.m_bar_seek.BarHide();
            }
            this.m_bar_status = 2;
            return;
        }
        if (view == this.btn_annot_ink) {
            if (this.m_set) {
                this.m_view.PDFSetInk(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_ink, false);
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetInk(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnChecked(this.btn_annot_ink, true);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_polygon) {
            if (this.m_set) {
                this.m_view.PDFSetPolygon(1);
                SetBtnChecked(this.btn_annot_polygon, false);
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetPolygon(0);
            SetBtnChecked(this.btn_annot_polygon, true);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_polyline) {
            if (this.m_set) {
                this.m_view.PDFSetPolyline(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_polyline, false);
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetPolyline(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnChecked(this.btn_annot_polyline, true);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_line) {
            if (this.m_set) {
                this.m_view.PDFSetLine(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_line, false);
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetLine(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnChecked(this.btn_annot_line, true);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_rect) {
            if (this.m_set) {
                this.m_view.PDFSetRect(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_rect, false);
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetRect(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnChecked(this.btn_annot_rect, true);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_oval) {
            if (this.m_set) {
                this.m_view.PDFSetEllipse(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_oval, false);
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetEllipse(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnChecked(this.btn_annot_oval, true);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_stamp) {
            if (this.m_set) {
                this.m_view.PDFSetStamp(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_stamp, false);
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetStamp(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnChecked(this.btn_annot_stamp, true);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_note) {
            if (this.m_set) {
                this.m_view.PDFSetNote(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_note, false);
                SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
                return;
            }
            this.m_view.PDFSetNote(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnChecked(this.btn_annot_note, true);
            SetBtnEnabled(this.btn_annot_editbox, false);
            return;
        }
        if (view == this.btn_annot_editbox) {
            if (this.m_set) {
                this.m_view.PDFSetEditbox(1);
                SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
                SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
                SetBtnChecked(this.btn_annot_editbox, false);
                return;
            }
            this.m_view.PDFSetEditbox(0);
            SetBtnEnabled(this.btn_annot_polygon, false);
            SetBtnEnabled(this.btn_annot_polyline, false);
            SetBtnEnabled(this.btn_annot_ink, false);
            SetBtnEnabled(this.btn_annot_line, false);
            SetBtnEnabled(this.btn_annot_rect, false);
            SetBtnEnabled(this.btn_annot_oval, false);
            SetBtnEnabled(this.btn_annot_stamp, false);
            SetBtnEnabled(this.btn_annot_note, false);
            SetBtnChecked(this.btn_annot_editbox, true);
            return;
        }
        if (view == this.btn_annot_back) {
            this.m_view.PDFCancelAnnot();
            this.m_set = false;
            SetBtnEnabled(this.btn_annot_polygon, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_polyline, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_ink, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_line, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_rect, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_oval, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_stamp, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_note, this.m_view.PDFCanSave());
            SetBtnEnabled(this.btn_annot_editbox, this.m_view.PDFCanSave());
            this.m_bar_annot.BarSwitch(this.m_bar_cmd);
            int i3 = this.mNavigationMode;
            if (i3 == 0) {
                this.m_thumb_view.BarShow();
            } else if (i3 == 1) {
                this.m_bar_seek.BarShow();
            }
            this.m_bar_status = 1;
            return;
        }
        if (view == this.btn_find_back) {
            this.m_bar_find.BarSwitch(this.m_bar_cmd);
            int i4 = this.mNavigationMode;
            if (i4 == 0) {
                this.m_thumb_view.BarShow();
            } else if (i4 == 1) {
                this.m_bar_seek.BarShow();
            }
            this.m_bar_status = 1;
            ((InputMethodManager) this.m_parent.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.edit_find.getWindowToken(), 0);
            this.m_find_str = null;
            this.m_view.PDFFindEnd();
            return;
        }
        if (view == this.view_vert) {
            this.m_view.PDFSetView(0);
            this.m_menu_view.MenuDismiss();
            return;
        }
        if (view == this.view_horz) {
            this.m_view.PDFSetView(1);
            this.m_menu_view.MenuDismiss();
        } else if (view == this.view_single) {
            this.m_view.PDFSetView(3);
            this.m_menu_view.MenuDismiss();
        } else if (view == this.view_dual) {
            this.m_view.PDFSetView(6);
            this.m_menu_view.MenuDismiss();
        }
    }

    public void onConfigChanged() {
    }

    public void onDestroy() {
        PDFThumbView pDFThumbView = this.mThumbView;
        if (pDFThumbView != null) {
            pDFThumbView.thumbClose();
            this.mThumbView = null;
        }
    }

    public void onPageModified(int i) {
        sFileState = 1;
        if (this.mNavigationMode == 0) {
            this.mThumbView.thumbUpdatePage(i);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        this.lab_page.setText(String.format(Locale.ENGLISH, "%d", Integer.valueOf(seekBar.getProgress() + 1)));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.m_view.PDFGotoPage(seekBar.getProgress());
    }

    public void savePDF() {
        if (this.m_view.PDFSave()) {
            sFileState = 2;
            Toast.makeText(this.m_parent.getContext(), R.string.saved_message, 0).show();
        }
    }

    public void setNavigationMode(int i) {
        this.mNavigationMode = i;
    }
}
