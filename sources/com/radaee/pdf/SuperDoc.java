package com.radaee.pdf;

import android.graphics.Bitmap;
import com.radaee.pdf.Document;

/* JADX INFO: loaded from: classes2.dex */
public class SuperDoc extends Document {
    private a[] m_docs;

    public class a {
        public String a;
        public String b;
        public Document c;
        public int d;
        public int e;

        public a() {
        }
    }

    public SuperDoc(String[] strArr, String[] strArr2) {
        this.m_docs = null;
        this.hand_val = create(strArr, strArr2);
    }

    private static native long create(String[] strArr, String[] strArr2);

    private static native void destroy(long j);

    private static native long getPage(long j, int i);

    private static native int getPageCount(long j);

    private static native float getPageHeight(long j, int i);

    private static native float getPageWidth(long j, int i);

    private static native float[] getPagesMaxSize(long j);

    private final int lookup_doc(int i) {
        a[] aVarArr;
        int length = this.m_docs.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >> 1;
            a[] aVarArr2 = this.m_docs;
            if (i >= aVarArr2[i3].d && i < aVarArr2[i3].d + aVarArr2[i3].e) {
                while (true) {
                    aVarArr = this.m_docs;
                    if (aVarArr[i3].e != 0 || i3 >= aVarArr.length) {
                        break;
                    }
                    i3++;
                }
                if (i3 >= aVarArr.length) {
                    return -1;
                }
                return i3;
            }
            if (i < aVarArr2[i3].d) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    @Override // com.radaee.pdf.Document
    public boolean CanSave() {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public boolean ChangePageRect(int i, float f, float f2, float f3, float f4) {
        return false;
    }

    public int CheckSignByteRange() {
        return -1;
    }

    @Override // com.radaee.pdf.Document
    public void Close() {
        a[] aVarArr = this.m_docs;
        if (aVarArr != null) {
            int length = aVarArr.length;
            for (int i = 0; i < length; i++) {
                this.m_docs[i].c.Close();
            }
            this.m_docs = null;
        }
        long j = this.hand_val;
        if (j != 0) {
            destroy(j);
            this.hand_val = 0L;
        }
    }

    @Override // com.radaee.pdf.Document
    public int Create(String str) {
        return -3;
    }

    @Override // com.radaee.pdf.Document
    public int CreateForStream(Document.PDFStream pDFStream) {
        return -3;
    }

    @Override // com.radaee.pdf.Document
    public long CreateVNPage(int i, int i2, int i3, Bitmap.Config config) {
        int iLookup_doc;
        long j = this.hand_val;
        if (j != 0) {
            return VNPage.createFromSuperDoc(j, i, i2, i3, config);
        }
        if (this.m_docs == null || (iLookup_doc = lookup_doc(i)) < 0) {
            return 0L;
        }
        a[] aVarArr = this.m_docs;
        return aVarArr[iLookup_doc].c.CreateVNPage(i - aVarArr[iLookup_doc].d, i2, i3, config);
    }

    @Override // com.radaee.pdf.Document
    public boolean EncryptAs(String str, String str2, String str3, int i, int i2, byte[] bArr) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public String ExportForm() {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public byte[] GetID(int i) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public String GetMeta(String str) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Document.Outline GetOutlines() {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Page GetPage(int i) {
        int iLookup_doc;
        long j = this.hand_val;
        if (j == 0) {
            if (this.m_docs == null || (iLookup_doc = lookup_doc(i)) < 0) {
                return null;
            }
            a[] aVarArr = this.m_docs;
            return aVarArr[iLookup_doc].c.GetPage(i - aVarArr[iLookup_doc].d);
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

    @Override // com.radaee.pdf.Document
    public Page GetPage0() {
        return GetPage(0);
    }

    @Override // com.radaee.pdf.Document
    public int GetPageCount() {
        long j = this.hand_val;
        if (j != 0) {
            return getPageCount(j);
        }
        a[] aVarArr = this.m_docs;
        if (aVarArr == null) {
            return 0;
        }
        int length = aVarArr.length - 1;
        return aVarArr[length].d + aVarArr[length].e;
    }

    @Override // com.radaee.pdf.Document
    public float GetPageHeight(int i) {
        int iLookup_doc;
        long j = this.hand_val;
        if (j != 0) {
            return getPageHeight(j, i);
        }
        if (this.m_docs == null || (iLookup_doc = lookup_doc(i)) < 0) {
            return 0.0f;
        }
        a[] aVarArr = this.m_docs;
        return aVarArr[iLookup_doc].c.GetPageHeight(i - aVarArr[iLookup_doc].d);
    }

    @Override // com.radaee.pdf.Document
    public float GetPageWidth(int i) {
        int iLookup_doc;
        long j = this.hand_val;
        if (j != 0) {
            return getPageWidth(j, i);
        }
        if (this.m_docs == null || (iLookup_doc = lookup_doc(i)) < 0) {
            return 0.0f;
        }
        a[] aVarArr = this.m_docs;
        return aVarArr[iLookup_doc].c.GetPageWidth(i - aVarArr[iLookup_doc].d);
    }

    @Override // com.radaee.pdf.Document
    public float[] GetPagesMaxSize() {
        long j = this.hand_val;
        if (j != 0) {
            return getPagesMaxSize(j);
        }
        a[] aVarArr = this.m_docs;
        if (aVarArr == null) {
            return null;
        }
        float[] fArrGetPagesMaxSize = aVarArr[0].c.GetPagesMaxSize();
        int length = this.m_docs.length;
        for (int i = 1; i < length; i++) {
            float[] fArrGetPagesMaxSize2 = this.m_docs[i].c.GetPagesMaxSize();
            if (fArrGetPagesMaxSize[0] < fArrGetPagesMaxSize2[0]) {
                fArrGetPagesMaxSize[0] = fArrGetPagesMaxSize2[0];
            }
            if (fArrGetPagesMaxSize[1] < fArrGetPagesMaxSize2[1]) {
                fArrGetPagesMaxSize[1] = fArrGetPagesMaxSize2[1];
            }
        }
        return fArrGetPagesMaxSize;
    }

    @Override // com.radaee.pdf.Document
    public int GetPerm() {
        return 0;
    }

    @Override // com.radaee.pdf.Document
    public int GetPermission() {
        return 0;
    }

    public int[] GetSignByteRange() {
        return null;
    }

    public byte[] GetSignContents() {
        return null;
    }

    public String GetSignFilter() {
        return null;
    }

    public String GetSignSubFilter() {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public boolean ImportPage(Document.ImportContext importContext, int i, int i2) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public Document.ImportContext ImportStart(Document document) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public boolean IsEncrypted() {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public boolean IsOpened() {
        return (this.hand_val == 0 && this.m_docs == null) ? false : true;
    }

    @Override // com.radaee.pdf.Document
    public boolean MovePage(int i, int i2) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public Document.DocFont NewFontCID(String str, int i) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Document.DocGState NewGState() {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Document.DocImage NewImage(Bitmap bitmap, boolean z) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Document.DocImage NewImageJPEG(String str) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Document.DocImage NewImageJPX(String str) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public Page NewPage(int i, float f, float f2) {
        return null;
    }

    @Override // com.radaee.pdf.Document
    public boolean NewRootOutline(String str, int i, float f) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public int Open(String str, String str2) {
        return -3;
    }

    @Override // com.radaee.pdf.Document
    public int OpenMem(byte[] bArr, String str) {
        return -3;
    }

    @Override // com.radaee.pdf.Document
    public int OpenStream(Document.PDFStream pDFStream, String str) {
        return -3;
    }

    @Override // com.radaee.pdf.Document
    public boolean RemovePage(int i) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public boolean Save() {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public boolean SaveAs(String str, boolean z) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public boolean SetCache(String str) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public void SetFontDel(Document.PDFFontDelegate pDFFontDelegate) {
    }

    @Override // com.radaee.pdf.Document
    public boolean SetMeta(String str, String str2) {
        return false;
    }

    @Override // com.radaee.pdf.Document
    public boolean SetPageRotate(int i, int i2) {
        return false;
    }

    public void SuperDocInfo(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            int length = strArr.length;
            this.m_docs = new a[length];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                a aVar = new a();
                aVar.a = strArr[i2];
                if (strArr2 != null && strArr2.length > i2) {
                    aVar.b = strArr2[i2];
                }
                Document document = new Document();
                aVar.c = document;
                aVar.d = i;
                document.Open(aVar.a, aVar.b);
                int iGetPageCount = aVar.c.GetPageCount();
                aVar.e = iGetPageCount;
                this.m_docs[i2] = aVar;
                i += iGetPageCount;
            }
        }
    }

    @Override // com.radaee.pdf.Document
    public void finalize() throws Throwable {
        Close();
        super.finalize();
    }

    public SuperDoc(Document[] documentArr) {
        this.m_docs = null;
        if (documentArr != null) {
            int length = documentArr.length;
            this.m_docs = new a[length];
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                a aVar = new a();
                if (documentArr[i2] != null) {
                    Document document = documentArr[i2];
                    aVar.c = document;
                    aVar.d = i;
                    int iGetPageCount = document.GetPageCount();
                    aVar.e = iGetPageCount;
                    this.m_docs[i2] = aVar;
                    i += iGetPageCount;
                }
            }
        }
    }
}
