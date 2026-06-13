package com.radaee.util;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.radaee.pdf.Global;
import com.radaee.pdf.Page;
import com.radaee.reader.PDFGLViewAct;
import com.radaee.reader.PDFViewAct;
import com.radaee.util.BookmarkHandler;
import com.radaee.util.RadaeePluginCallback;
import com.radaee.viewlib.R;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class RadaeePDFManager implements RadaeePluginCallback.PDFReaderListener {
    public static final int CPU_BASED_LAYOUT = 1;
    public static final int GPU_BASED_LAYOUT = 0;
    public static boolean sHideAddBookmarkButton = false;
    public static boolean sHideAnnotButton = false;
    public static boolean sHideMoreButton = false;
    public static boolean sHideOutlineButton = false;
    public static boolean sHidePrintButton = false;
    public static boolean sHideRedoButton = false;
    public static boolean sHideSaveButton = false;
    public static boolean sHideSearchButton = false;
    public static boolean sHideSelectButton = false;
    public static boolean sHideShareButton = false;
    public static boolean sHideShowBookmarksButton = false;
    public static boolean sHideUndoButton = false;
    public static boolean sHideViewModeButton = false;
    private int mCurrentPage;
    private int mIconsBgColor;
    private int mLayoutType;
    private RadaeePluginCallback.PDFReaderListener mListener;
    private int mTitleBgColor;
    private int mViewMode;

    public RadaeePDFManager() {
        this(null);
    }

    public boolean activateLicense(Context context, int i, String str, String str2, String str3) {
        Global.mKey = str3;
        Global.mEmail = str2;
        Global.mCompany = str;
        Global.mLicenseType = i;
        return Global.Init(context);
    }

    public boolean addAnnotAttachment(String str) {
        return RadaeePluginCallback.getInstance().onAddAnnotAttachment(str);
    }

    public void addMarkupAnnotation(int i, int i2, int i3, int i4) {
        RadaeePluginCallback.getInstance().onAddMarkupAnnotation(i, i2, i3, i4);
    }

    public void addTextAnnotation(int i, float f, float f2, String str, String str2) {
        RadaeePluginCallback.getInstance().onAddTextAnnotation(i, f, f2, str, str2);
    }

    public String addToBookmarks(Context context, String str, int i, String str2) {
        if (!Global.isLicenseActivated()) {
            Global.Init(context);
        }
        if (URLUtil.isFileUrl(str)) {
            str = str.substring(str.indexOf("file://") + 7);
        }
        if (TextUtils.isEmpty(BookmarkHandler.getDbPath())) {
            BookmarkHandler.setDbPath(context.getFilesDir() + File.separator + "Bookmarks.db");
        }
        BookmarkHandler.BookmarkStatus bookmarkStatusAddToBookmarks = BookmarkHandler.addToBookmarks(str, i, str2);
        return bookmarkStatusAddToBookmarks == BookmarkHandler.BookmarkStatus.SUCCESS ? context.getString(R.string.bookmark_success, str2) : bookmarkStatusAddToBookmarks == BookmarkHandler.BookmarkStatus.ALREADY_ADDED ? context.getString(R.string.bookmark_already_added) : context.getString(R.string.bookmark_error);
    }

    public void closeReader() {
        RadaeePluginCallback.getInstance().closeReader();
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void didChangePage(int i) {
        this.mCurrentPage = i;
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.didChangePage(i);
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void didCloseReader() {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.didCloseReader();
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void didSearchTerm(String str, boolean z) {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.didSearchTerm(str, z);
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void didShowReader() {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.didShowReader();
        }
        if (this.mIconsBgColor != -1) {
            RadaeePluginCallback.getInstance().onSetIconsBGColor(this.mIconsBgColor);
        }
        if (this.mTitleBgColor != -1) {
            RadaeePluginCallback.getInstance().onSetToolbarBGColor(this.mTitleBgColor);
        }
        this.mTitleBgColor = -1;
        this.mIconsBgColor = -1;
    }

    public String encryptDocAs(String str, String str2, String str3, int i, int i2, String str4) {
        if (TextUtils.isEmpty(str)) {
            return "Invalid destination path";
        }
        if (URLUtil.isFileUrl(str)) {
            str = str.substring(str.indexOf("file://") + 7);
        }
        return RadaeePluginCallback.getInstance().onEncryptDocAs(str, str2, str3, i, i2, str4.getBytes()) ? "Success" : "Error";
    }

    public String extractTextFromPage(int i) {
        return RadaeePluginCallback.getInstance().onGetPageText(i);
    }

    public boolean flatAnnotAtPage(int i) {
        return RadaeePluginCallback.getInstance().flatAnnotAtPage(i);
    }

    public boolean flatAnnots() {
        return RadaeePluginCallback.getInstance().flatAnnots();
    }

    public String getBookmarksAsJson(String str) {
        if (URLUtil.isFileUrl(str)) {
            str = str.substring(str.indexOf("file://") + 7);
        }
        return BookmarkHandler.getBookmarksAsJson(str);
    }

    public int getCharIndex(int i, float f, float f2) {
        return RadaeePluginCallback.getInstance().onGetCharIndex(i, f, f2);
    }

    public String getJsonFormFields() {
        return RadaeePluginCallback.getInstance().onGetJsonFormFields();
    }

    public String getJsonFormFieldsAtPage(int i) {
        return RadaeePluginCallback.getInstance().onGetJsonFormFieldsAtPage(i);
    }

    public String getMarkupAnnotationDetails(int i) {
        return RadaeePluginCallback.getInstance().onGetMarkupAnnotationDetails(i);
    }

    public String getPDFCoordinates(int i, int i2) {
        return RadaeePluginCallback.getInstance().onGetPDFCoordinates(i, i2);
    }

    public String getPDFRect(int i, int i2, int i3, int i4) {
        return RadaeePluginCallback.getInstance().onGetPDFRect(i, i2, i3, i4);
    }

    public int getPageCount() {
        return RadaeePluginCallback.getInstance().onGetPageCount();
    }

    public int getPageNumber() {
        return this.mCurrentPage;
    }

    public String getScreenCoordinates(int i, float f, float f2) {
        return RadaeePluginCallback.getInstance().onGetScreenCoordinates(i, f, f2);
    }

    public String getScreenRect(int i, float f, float f2, float f3, float f4) {
        return RadaeePluginCallback.getInstance().onGetScreenRect(i, f, f2, f3, f4);
    }

    public String getTextAnnotationDetails(int i) {
        return RadaeePluginCallback.getInstance().onGetTextAnnotationDetails(i);
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void onAnnotTapped(Page.Annotation annotation) {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.onAnnotTapped(annotation);
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void onBlankTapped(int i) {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.onBlankTapped(i);
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void onDoubleTapped(int i, float f, float f2) {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.onDoubleTapped(i, f, f2);
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void onLongPressed(int i, float f, float f2) {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.onLongPressed(i, f, f2);
        }
    }

    public void openFromAssets(Context context, String str, String str2) {
        openFromAssets(context, str, str2, null);
    }

    public void openFromPath(Context context, String str, String str2, int i) {
        this.mLayoutType = i;
        Intent intent = new Intent(context, (Class<?>) (this.mLayoutType == 0 ? PDFGLViewAct.class : PDFViewAct.class));
        intent.addFlags(268435456);
        intent.putExtra("PDFPath", str);
        intent.putExtra("PDFPswd", str2);
        context.startActivity(intent);
    }

    public boolean removeBookmark(int i, String str) {
        if (URLUtil.isFileUrl(str)) {
            str = str.substring(str.indexOf("file://") + 7);
        }
        return BookmarkHandler.removeBookmark(i, str);
    }

    public String renderAnnotToFile(int i, int i2, String str, int i3, int i4) {
        return RadaeePluginCallback.getInstance().renderAnnotToFile(i, i2, str, i3, i4);
    }

    public boolean saveDocumentToPath(String str, String str2) {
        return RadaeePluginCallback.getInstance().saveDocumentToPath(str, str2);
    }

    public void setDebugMode(boolean z) {
        Global.debug_mode = z;
    }

    public void setFirstPageCover(boolean z) {
        this.mViewMode = z ? 6 : 4;
    }

    public String setFormFieldsWithJSON(String str) {
        return RadaeePluginCallback.getInstance().onSetFormFieldsWithJSON(str);
    }

    public void setIconsBGColor(int i) {
        this.mIconsBgColor = i;
        RadaeePluginCallback.getInstance().onSetIconsBGColor(i);
    }

    public void setImmersive(boolean z) {
        RadaeePluginCallback.getInstance().onSetImmersive(z);
    }

    public void setLayoutType(int i) {
        this.mLayoutType = i;
    }

    public void setReaderBGColor(int i) {
        Global.readerViewBgColor = i;
    }

    public void setReaderViewMode(int i) {
        this.mViewMode = i;
    }

    public void setThumbHeight(int i) {
        if (i > 0) {
            Global.thumbViewHeight = i;
        }
    }

    public void setThumbnailBGColor(int i) {
        Global.thumbViewBgColor = i;
    }

    public void setTitleBGColor(int i) {
        this.mTitleBgColor = i;
        RadaeePluginCallback.getInstance().onSetToolbarBGColor(i);
    }

    public void show(Context context, String str, String str2) {
        show(context, str, str2, false, false, 0, null, null, this.mLayoutType);
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void willCloseReader() {
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.willCloseReader();
        }
    }

    @Override // com.radaee.util.RadaeePluginCallback.PDFReaderListener
    public void willShowReader() {
        Global.def_view = this.mViewMode;
        RadaeePluginCallback.PDFReaderListener pDFReaderListener = this.mListener;
        if (pDFReaderListener != null) {
            pDFReaderListener.willShowReader();
        }
    }

    public RadaeePDFManager(RadaeePluginCallback.PDFReaderListener pDFReaderListener) {
        this.mViewMode = 0;
        this.mCurrentPage = -1;
        this.mIconsBgColor = -1;
        this.mTitleBgColor = -1;
        this.mLayoutType = 1;
        Global.navigationMode = 0;
        if (pDFReaderListener != null) {
            this.mListener = pDFReaderListener;
        }
        RadaeePluginCallback.getInstance().setListener(this);
    }

    public void openFromAssets(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, (Class<?>) (this.mLayoutType == 0 ? PDFGLViewAct.class : PDFViewAct.class));
        intent.addFlags(268435456);
        intent.putExtra("PDFAsset", str);
        intent.putExtra("PDFPswd", str2);
        intent.putExtra("BMPFormat", str3);
        context.startActivity(intent);
    }

    public boolean saveDocumentToPath(String str) {
        return RadaeePluginCallback.getInstance().saveDocumentToPath(str, "");
    }

    public void show(Context context, String str, String str2, boolean z, boolean z2, int i, String str3, String str4, int i2) {
        this.mLayoutType = i2;
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(context, context.getString(R.string.failed_invalid_path), 0).show();
            return;
        }
        String str5 = "PDFPath";
        if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
            str5 = "PDFHttp";
        } else if (URLUtil.isFileUrl(str)) {
            str = str.substring(str.indexOf("file://") + 7);
        }
        Global.sAnnotAuthor = str4;
        Intent intent = new Intent(context, (Class<?>) (this.mLayoutType == 0 ? PDFGLViewAct.class : PDFViewAct.class));
        intent.addFlags(268435456);
        intent.putExtra(str5, str);
        intent.putExtra("PDFPswd", str2);
        intent.putExtra("READ_ONLY", z);
        intent.putExtra("AUTOMATIC_SAVE", z2);
        intent.putExtra("GOTO_PAGE", i);
        intent.putExtra("BMPFormat", str3);
        context.startActivity(intent);
    }
}
