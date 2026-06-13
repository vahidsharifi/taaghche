package defpackage;

import com.radaee.pdf.Document;

/* JADX INFO: loaded from: classes2.dex */
public final class a72 implements Document.PDFStream {
    public p53 a;
    public int b;
    public int c;

    public a72(String str, String str2) {
        this.a = new p53(str, str2);
        seek(Integer.MAX_VALUE);
        this.b = this.c;
        this.c = 0;
        seek(0);
    }

    public final void finalize() throws Throwable {
        try {
            this.a.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.finalize();
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public final int get_size() {
        return this.b;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public final int read(byte[] bArr) {
        int i;
        try {
            i = this.a.read(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            i = 0;
        }
        if (i < 0) {
            return 0;
        }
        this.c += i;
        return i;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public final void seek(int i) {
        try {
            this.a.reset();
            this.c = (int) this.a.skip(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public final int tell() {
        return this.c;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public final int write(byte[] bArr) {
        return 0;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public final boolean writeable() {
        return false;
    }
}
