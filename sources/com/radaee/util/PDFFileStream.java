package com.radaee.util;

import com.radaee.pdf.Document;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class PDFFileStream implements Document.PDFStream {
    private RandomAccessFile m_impl;

    public void close() {
        try {
            RandomAccessFile randomAccessFile = this.m_impl;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
        this.m_impl = null;
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int get_size() {
        try {
            int length = (int) this.m_impl.length();
            if (length < 0) {
                return 0;
            }
            return length;
        } catch (Exception e) {
            e.getMessage();
            return 0;
        }
    }

    public boolean open(String str) {
        try {
            this.m_impl = new RandomAccessFile(str, "rw");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int read(byte[] bArr) {
        try {
            int i = this.m_impl.read(bArr);
            if (i < 0) {
                return 0;
            }
            return i;
        } catch (Exception e) {
            e.getMessage();
            return 0;
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public void seek(int i) {
        try {
            this.m_impl.seek(i);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int tell() {
        try {
            int filePointer = (int) this.m_impl.getFilePointer();
            if (filePointer < 0) {
                return 0;
            }
            return filePointer;
        } catch (Exception e) {
            e.getMessage();
            return 0;
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int write(byte[] bArr) {
        try {
            this.m_impl.write(bArr);
            return bArr.length;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public boolean writeable() {
        return true;
    }
}
