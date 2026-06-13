package com.radaee.pdf;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.radaee.pdf.adv.Obj;
import com.radaee.pdf.adv.Ref;

/* JADX INFO: loaded from: classes2.dex */
public class Document {
    public long hand_val;

    public class DocFont {
        public Document doc;
        public long hand;

        public DocFont() {
        }

        public float GetAscent() {
            return Document.getFontAscent(this.doc.hand_val, this.hand);
        }

        public float GetDescent() {
            return Document.getFontDescent(this.doc.hand_val, this.hand);
        }
    }

    public class DocForm {
        public long hand;
        public Document m_doc;

        public DocForm() {
        }

        public ResFont AddResFont(DocFont docFont) {
            if (docFont == null) {
                return null;
            }
            long jAddFormResFont = Document.addFormResFont(this.m_doc.hand_val, this.hand, docFont.hand);
            if (jAddFormResFont == 0) {
                return null;
            }
            ResFont resFont = new ResFont();
            resFont.hand = jAddFormResFont;
            return resFont;
        }

        public ResForm AddResForm(DocForm docForm) {
            if (docForm == null) {
                return null;
            }
            long jAddFormResForm = Document.addFormResForm(this.m_doc.hand_val, this.hand, docForm.hand);
            if (jAddFormResForm == 0) {
                return null;
            }
            ResForm resForm = new ResForm();
            resForm.hand = jAddFormResForm;
            return resForm;
        }

        public ResGState AddResGState(DocGState docGState) {
            if (docGState == null) {
                return null;
            }
            long jAddFormResGState = Document.addFormResGState(this.m_doc.hand_val, this.hand, docGState.hand);
            if (jAddFormResGState == 0) {
                return null;
            }
            ResGState resGState = new ResGState();
            resGState.hand = jAddFormResGState;
            return resGState;
        }

        public ResImage AddResImage(DocImage docImage) {
            if (docImage == null) {
                return null;
            }
            long jAddFormResImage = Document.addFormResImage(this.m_doc.hand_val, this.hand, docImage.hand);
            if (jAddFormResImage == 0) {
                return null;
            }
            ResImage resImage = new ResImage();
            resImage.hand = jAddFormResImage;
            return resImage;
        }

        public void SetContent(PageContent pageContent, float f, float f2, float f3, float f4) {
            if (pageContent == null) {
                return;
            }
            Document.setFormContent(this.m_doc.hand_val, this.hand, f, f2, f3, f4, pageContent.hand);
        }

        public void SetTransparency(boolean z, boolean z2) {
            Document.setFormTransparency(this.m_doc.hand_val, this.hand, z, z2);
        }

        public void finalize() throws Throwable {
            Document document = this.m_doc;
            if (document != null) {
                Document.freeForm(document.hand_val, this.hand);
                this.m_doc = null;
            }
            this.hand = 0L;
            super.finalize();
        }
    }

    public class DocGState {
        public Document doc;
        public long hand;

        public DocGState() {
        }

        public boolean SetBlendMode(int i) {
            return Document.setGStateBlendMode(this.doc.hand_val, this.hand, i);
        }

        public boolean SetFillAlpha(int i) {
            return Document.setGStateFillAlpha(this.doc.hand_val, this.hand, i);
        }

        public boolean SetStrokeAlpha(int i) {
            return Document.setGStateStrokeAlpha(this.doc.hand_val, this.hand, i);
        }

        public boolean SetStrokeDash(float[] fArr, float f) {
            return Document.setGStateStrokeDash(this.doc.hand_val, this.hand, fArr, f);
        }
    }

    public class DocImage {
        public long hand;

        public DocImage() {
        }
    }

    public static class ImportContext {
        public long hand;
        public Document m_doc;

        public ImportContext(Document document, long j) {
            this.hand = j;
            this.m_doc = document;
        }

        public void Destroy() {
            Document.importEnd(this.m_doc.hand_val, this.hand);
            this.hand = 0L;
        }
    }

    public class Outline {
        public long hand;

        public Outline() {
        }

        public boolean AddChild(String str, int i, float f) {
            return Document.addOutlineChild(Document.this.hand_val, this.hand, str, i, f);
        }

        public boolean AddNext(String str, int i, float f) {
            return Document.addOutlineNext(Document.this.hand_val, this.hand, str, i, f);
        }

        public Outline GetChild() {
            long outlineChild = Document.getOutlineChild(Document.this.hand_val, this.hand);
            if (outlineChild == 0) {
                return null;
            }
            Outline outline = Document.this.new Outline();
            outline.hand = outlineChild;
            return outline;
        }

        public int GetDest() {
            return Document.getOutlineDest(Document.this.hand_val, this.hand);
        }

        public String GetFileLink() {
            return Document.getOutlineFileLink(Document.this.hand_val, this.hand);
        }

        public Outline GetNext() {
            long outlineNext = Document.getOutlineNext(Document.this.hand_val, this.hand);
            if (outlineNext == 0) {
                return null;
            }
            Outline outline = Document.this.new Outline();
            outline.hand = outlineNext;
            return outline;
        }

        public String GetTitle() {
            return Document.getOutlineTitle(Document.this.hand_val, this.hand);
        }

        public String GetURI() {
            return Document.getOutlineURI(Document.this.hand_val, this.hand);
        }

        public boolean RemoveFromDoc() {
            boolean zRemoveOutline = Document.removeOutline(Document.this.hand_val, this.hand);
            this.hand = 0L;
            return zRemoveOutline;
        }

        public boolean SetTitle(String str) {
            return Document.setOutlineTitle(Document.this.hand_val, this.hand, str);
        }
    }

    public interface PDFFontDelegate {
        String GetExtFont(String str, String str2, int i, int[] iArr);
    }

    public interface PDFJSDelegate {
        int OnAlert(int i, String str, String str2);

        void OnConsole(int i, String str);

        boolean OnDocClose();

        String OnTmpFile();

        void OnUncaughtException(int i, String str);
    }

    public interface PDFStream {
        int get_size();

        int read(byte[] bArr);

        void seek(int i);

        int tell();

        int write(byte[] bArr);

        boolean writeable();
    }

    public Document() {
        this.hand_val = 0L;
    }

    public static Document BundleRestore(Bundle bundle) {
        try {
            long j = bundle.getLong("pdf_doc_handle");
            if (j != 0) {
                Document document = new Document();
                document.hand_val = j;
                return document;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static void BundleSave(Bundle bundle, Document document) {
        bundle.putLong("pdf_doc_handle", document.hand_val);
    }

    public static void SetOpenFlag(int i) {
        setOpenFlag(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long addFormResFont(long j, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long addFormResForm(long j, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long addFormResGState(long j, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long addFormResImage(long j, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean addOutlineChild(long j, long j2, String str, int i, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean addOutlineNext(long j, long j2, String str, int i, float f);

    private static native long advGetObj(long j, long j2);

    private static native long advGetRef(long j);

    private static native long advNewFlateStream(long j, byte[] bArr);

    private static native long advNewIndirectObj(long j);

    private static native long advNewIndirectObjWithData(long j, long j2);

    private static native long advNewRawStream(long j, byte[] bArr);

    private static native void advReload(long j);

    private static final Obj adv_create_obj(long j) {
        if (j == 0) {
            return null;
        }
        return new Obj(j);
    }

    private static Ref adv_create_ref(long j) {
        if (j == 0) {
            return null;
        }
        return new Ref(j);
    }

    private static native boolean canSave(long j);

    private static native boolean changePageRect(long j, int i, float f, float f2, float f3, float f4);

    private static native void close(long j);

    private static native long create(String str);

    private static native long createForStream(PDFStream pDFStream);

    private static native boolean encryptAs(long j, String str, String str2, String str3, int i, int i2, byte[] bArr);

    private static native String exportForm(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void freeForm(long j, long j2);

    private static native int getEFCount(long j);

    private static native boolean getEFData(long j, int i, String str);

    private static native String getEFDesc(long j, int i);

    private static native String getEFName(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native float getFontAscent(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native float getFontDescent(long j, long j2);

    private static native byte[] getID(long j, int i);

    private static native String getJS(long j, int i);

    private static native int getJSCount(long j);

    private static native String getJSName(long j, int i);

    private static native int getLinearizedStatus(long j);

    private static native String getMeta(long j, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long getOutlineChild(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int getOutlineDest(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getOutlineFileLink(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long getOutlineNext(long j, long j2);

    private long getOutlineRoot() {
        return getOutlineNext(this.hand_val, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getOutlineTitle(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native String getOutlineURI(long j, long j2);

    private static native long getPage(long j, int i);

    private static native long getPage0(long j);

    private static native int getPageCount(long j);

    private static native float getPageHeight(long j, int i);

    private static native String getPageLabel(long j, int i);

    private static native float getPageWidth(long j, int i);

    private static native float[] getPagesMaxSize(long j);

    private static native int getPerm(long j);

    private static native int getPermission(long j);

    private static native String getXMP(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void importEnd(long j, long j2);

    private static native boolean importPage(long j, long j2, int i, int i2);

    private static native long importStart(long j, long j2);

    private static native boolean isEncrypted(long j);

    private static native boolean movePage(long j, int i, int i2);

    private static native long newFontCID(long j, String str, int i);

    private static native long newForm(long j);

    private static native long newGState(long j);

    private static native long newImage(long j, Bitmap bitmap, boolean z);

    private static native long newImageJPEG(long j, String str);

    private static native long newImageJPEGByArray(long j, byte[] bArr, int i);

    private static native long newImageJPX(long j, String str);

    private static native long newPage(long j, int i, float f, float f2);

    private static native long open(String str, String str2);

    private static native long openMem(byte[] bArr, String str);

    private static native long openMemWithCert(byte[] bArr, String str, String str2);

    private static native long openStream(PDFStream pDFStream, String str);

    private static native long openStreamWithCert(PDFStream pDFStream, String str, String str2);

    private static native long openWithCert(String str, String str2, String str3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean removeOutline(long j, long j2);

    private static native boolean removePage(long j, int i);

    private static native boolean runJS(long j, String str, PDFJSDelegate pDFJSDelegate);

    private static native boolean save(long j);

    private static native boolean saveAs(long j, String str, boolean z);

    private static native boolean setCache(long j, String str);

    private static native void setFontDel(long j, PDFFontDelegate pDFFontDelegate);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void setFormContent(long j, long j2, float f, float f2, float f3, float f4, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void setFormTransparency(long j, long j2, boolean z, boolean z2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean setGStateBlendMode(long j, long j2, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean setGStateFillAlpha(long j, long j2, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean setGStateStrokeAlpha(long j, long j2, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean setGStateStrokeDash(long j, long j2, float[] fArr, float f);

    private static native boolean setMeta(long j, String str, String str2);

    private static native void setOpenFlag(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native boolean setOutlineTitle(long j, long j2, String str);

    private static native boolean setPageRotate(long j, int i, int i2);

    private static native boolean setXMP(long j, String str);

    private static native int verifySign(long j, long j2);

    public Obj Advance_GetObj(Ref ref) {
        return adv_create_obj(advGetObj(this.hand_val, ref.get_hand()));
    }

    public Ref Advance_GetRef() {
        return adv_create_ref(advGetRef(this.hand_val));
    }

    public Ref Advance_NewFlateStream(byte[] bArr) {
        return adv_create_ref(advNewFlateStream(this.hand_val, bArr));
    }

    public Ref Advance_NewIndirectAndCopyObj(Obj obj) {
        return adv_create_ref(advNewIndirectObjWithData(this.hand_val, obj.get_hand()));
    }

    public Ref Advance_NewIndirectObj() {
        return adv_create_ref(advNewIndirectObj(this.hand_val));
    }

    public Ref Advance_NewRawStream(byte[] bArr) {
        return adv_create_ref(advNewRawStream(this.hand_val, bArr));
    }

    public void Advance_Reload() {
        advReload(this.hand_val);
    }

    public boolean CanSave() {
        return canSave(this.hand_val);
    }

    public boolean ChangePageRect(int i, float f, float f2, float f3, float f4) {
        return changePageRect(this.hand_val, i, f, f2, f3, f4);
    }

    public void Close() {
        long j = this.hand_val;
        if (j != 0) {
            close(j);
        }
        this.hand_val = 0L;
    }

    public int Create(String str) {
        if (this.hand_val != 0) {
            return 0;
        }
        long jCreate = create(str);
        this.hand_val = jCreate;
        if (jCreate > 0 || jCreate < -10) {
            return 0;
        }
        int i = (int) jCreate;
        this.hand_val = 0L;
        return i;
    }

    public int CreateForStream(PDFStream pDFStream) {
        if (this.hand_val != 0) {
            return 0;
        }
        long jCreateForStream = createForStream(pDFStream);
        this.hand_val = jCreateForStream;
        if (jCreateForStream > 0 || jCreateForStream < -10) {
            return 0;
        }
        int i = (int) jCreateForStream;
        this.hand_val = 0L;
        return i;
    }

    public long CreateVNPage(int i, int i2, int i3, Bitmap.Config config) {
        return VNPage.create(this.hand_val, i, i2, i3, config);
    }

    public boolean EncryptAs(String str, String str2, String str3, int i, int i2, byte[] bArr) {
        try {
            return encryptAs(this.hand_val, str, str2, str3, i, i2, bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String ExportForm() {
        return exportForm(this.hand_val);
    }

    public boolean GetEmbedFileData(int i, String str) {
        return getEFData(this.hand_val, i, str);
    }

    public String GetEmbedFileDesc(int i) {
        return getEFDesc(this.hand_val, i);
    }

    public String GetEmbedFileName(int i) {
        return getEFName(this.hand_val, i);
    }

    public int GetEmbedFilesCount() {
        return getEFCount(this.hand_val);
    }

    public byte[] GetID(int i) {
        return getID(this.hand_val, i);
    }

    public String GetJS(int i) {
        return getJS(this.hand_val, i);
    }

    public int GetJSCount() {
        return getJSCount(this.hand_val);
    }

    public String GetJSName(int i) {
        return getJSName(this.hand_val, i);
    }

    public int GetLinearizedStatus() {
        return getLinearizedStatus(this.hand_val);
    }

    public String GetMeta(String str) {
        return getMeta(this.hand_val, str);
    }

    public Outline GetOutlines() {
        long outlineRoot = getOutlineRoot();
        if (outlineRoot == 0) {
            return null;
        }
        Outline outline = new Outline();
        outline.hand = outlineRoot;
        return outline;
    }

    public Page GetPage(int i) {
        long j = this.hand_val;
        if (j == 0) {
            return null;
        }
        long page = getPage(j, i);
        if (page == 0) {
            return null;
        }
        Page page2 = new Page();
        page2.hand = page;
        page2.m_doc = this;
        return page2;
    }

    public Page GetPage0() {
        long j = this.hand_val;
        if (j == 0) {
            return null;
        }
        long page0 = getPage0(j);
        if (page0 == 0) {
            return null;
        }
        Page page = new Page();
        page.hand = page0;
        page.m_doc = this;
        return page;
    }

    public int GetPageCount() {
        return getPageCount(this.hand_val);
    }

    public float GetPageHeight(int i) {
        if (i < 0 || i >= getPageCount(this.hand_val)) {
            return 1.0f;
        }
        float pageHeight = getPageHeight(this.hand_val, i);
        if (pageHeight <= 0.0f) {
            return 1.0f;
        }
        return pageHeight;
    }

    public String GetPageLabel(int i) {
        return getPageLabel(this.hand_val, i);
    }

    public float GetPageWidth(int i) {
        float pageWidth = getPageWidth(this.hand_val, i);
        if (pageWidth <= 0.0f) {
            return 1.0f;
        }
        return pageWidth;
    }

    public float[] GetPagesMaxSize() {
        return getPagesMaxSize(this.hand_val);
    }

    public int GetPerm() {
        return getPerm(this.hand_val);
    }

    public int GetPermission() {
        return getPermission(this.hand_val);
    }

    public String GetXMP() {
        return getXMP(this.hand_val);
    }

    public boolean ImportPage(ImportContext importContext, int i, int i2) {
        if (importContext == null) {
            return false;
        }
        try {
            return importPage(this.hand_val, importContext.hand, i, i2);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ImportContext ImportStart(Document document) {
        if (document == null) {
            return null;
        }
        long jImportStart = importStart(this.hand_val, document.hand_val);
        if (jImportStart != 0) {
            return new ImportContext(this, jImportStart);
        }
        return null;
    }

    public boolean IsEncrypted() {
        return isEncrypted(this.hand_val);
    }

    public boolean IsOpened() {
        return this.hand_val != 0;
    }

    public boolean MovePage(int i, int i2) {
        return movePage(this.hand_val, i, i2);
    }

    public DocFont NewFontCID(String str, int i) {
        long jNewFontCID = newFontCID(this.hand_val, str, i);
        if (jNewFontCID == 0) {
            return null;
        }
        DocFont docFont = new DocFont();
        docFont.hand = jNewFontCID;
        docFont.doc = this;
        return docFont;
    }

    public DocForm NewForm() {
        long jNewForm = newForm(this.hand_val);
        if (jNewForm == 0) {
            return null;
        }
        DocForm docForm = new DocForm();
        docForm.hand = jNewForm;
        docForm.m_doc = this;
        return docForm;
    }

    public DocGState NewGState() {
        long jNewGState = newGState(this.hand_val);
        if (jNewGState == 0) {
            return null;
        }
        DocGState docGState = new DocGState();
        docGState.hand = jNewGState;
        docGState.doc = this;
        return docGState;
    }

    public DocImage NewImage(Bitmap bitmap, boolean z) {
        long jNewImage = newImage(this.hand_val, bitmap, z);
        if (jNewImage == 0) {
            return null;
        }
        DocImage docImage = new DocImage();
        docImage.hand = jNewImage;
        return docImage;
    }

    public DocImage NewImageByMem(byte[] bArr, int i) {
        long jNewImageJPEGByArray = newImageJPEGByArray(this.hand_val, bArr, i);
        if (jNewImageJPEGByArray == 0) {
            return null;
        }
        DocImage docImage = new DocImage();
        docImage.hand = jNewImageJPEGByArray;
        return docImage;
    }

    public DocImage NewImageJPEG(String str) {
        long jNewImageJPEG = newImageJPEG(this.hand_val, str);
        if (jNewImageJPEG == 0) {
            return null;
        }
        DocImage docImage = new DocImage();
        docImage.hand = jNewImageJPEG;
        return docImage;
    }

    public DocImage NewImageJPX(String str) {
        long jNewImageJPX = newImageJPX(this.hand_val, str);
        if (jNewImageJPX == 0) {
            return null;
        }
        DocImage docImage = new DocImage();
        docImage.hand = jNewImageJPX;
        return docImage;
    }

    public Page NewPage(int i, float f, float f2) {
        long jNewPage = newPage(this.hand_val, i, f, f2);
        if (jNewPage == 0) {
            return null;
        }
        Page page = new Page();
        page.hand = jNewPage;
        return page;
    }

    public boolean NewRootOutline(String str, int i, float f) {
        return addOutlineChild(this.hand_val, 0L, str, i, f);
    }

    public int Open(String str, String str2) {
        if (this.hand_val != 0) {
            return 0;
        }
        try {
            this.hand_val = open(str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            this.hand_val = -10L;
        }
        long j = this.hand_val;
        if (j > 0 || j < -10) {
            return 0;
        }
        int i = (int) j;
        this.hand_val = 0L;
        return i;
    }

    public int OpenMem(byte[] bArr, String str) {
        if (this.hand_val != 0) {
            return 0;
        }
        try {
            this.hand_val = openMem(bArr, str);
        } catch (Exception e) {
            e.printStackTrace();
            this.hand_val = -10L;
        }
        long j = this.hand_val;
        if (j > 0 || j < -10) {
            return 0;
        }
        int i = (int) j;
        this.hand_val = 0L;
        return i;
    }

    public int OpenStream(PDFStream pDFStream, String str) {
        if (this.hand_val != 0) {
            return 0;
        }
        try {
            this.hand_val = openStream(pDFStream, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
        long j = this.hand_val;
        if (j > 0 || j < -10) {
            return 0;
        }
        int i = (int) j;
        this.hand_val = 0L;
        return i;
    }

    public boolean RemovePage(int i) {
        return removePage(this.hand_val, i);
    }

    public boolean RunJS(String str, PDFJSDelegate pDFJSDelegate) {
        return runJS(this.hand_val, str, pDFJSDelegate);
    }

    public boolean Save() {
        try {
            return save(this.hand_val);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean SaveAs(String str, boolean z) {
        try {
            return saveAs(this.hand_val, str, z);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean SetCache(String str) {
        return setCache(this.hand_val, str);
    }

    public void SetFontDel(PDFFontDelegate pDFFontDelegate) {
        setFontDel(this.hand_val, pDFFontDelegate);
    }

    public boolean SetMeta(String str, String str2) {
        return setMeta(this.hand_val, str, str2);
    }

    public boolean SetPageRotate(int i, int i2) {
        return setPageRotate(this.hand_val, i, i2);
    }

    public boolean SetXMP(String str) {
        return setXMP(this.hand_val, str);
    }

    public int VerifySign(Sign sign) {
        return verifySign(this.hand_val, sign.m_hand);
    }

    public void finalize() throws Throwable {
        Close();
        super.finalize();
    }

    public Document(long j) {
        this.hand_val = j;
    }

    public int OpenStream(PDFStream pDFStream, String str, String str2) {
        if (this.hand_val != 0) {
            return 0;
        }
        try {
            this.hand_val = openStreamWithCert(pDFStream, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
        }
        long j = this.hand_val;
        if (j > 0 || j < -10) {
            return 0;
        }
        int i = (int) j;
        this.hand_val = 0L;
        return i;
    }

    public int Open(String str, String str2, String str3) {
        if (this.hand_val != 0) {
            return 0;
        }
        try {
            this.hand_val = openWithCert(str, str2, str3);
        } catch (Exception e) {
            e.printStackTrace();
            this.hand_val = -10L;
        }
        long j = this.hand_val;
        if (j > 0 || j < -10) {
            return 0;
        }
        int i = (int) j;
        this.hand_val = 0L;
        return i;
    }

    public int OpenMem(byte[] bArr, String str, String str2) {
        if (this.hand_val != 0) {
            return 0;
        }
        try {
            this.hand_val = openMemWithCert(bArr, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            this.hand_val = -10L;
        }
        long j = this.hand_val;
        if (j > 0 || j < -10) {
            return 0;
        }
        int i = (int) j;
        this.hand_val = 0L;
        return i;
    }
}
