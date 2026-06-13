package com.radaee.pdf;

/* JADX INFO: loaded from: classes2.dex */
public class BMDatabase {
    private long m_hand = 0;

    private static native void close(long j);

    private static native long openAndCreate(String str);

    private static native void recClose(long j);

    private static native int recGetCount(long j);

    private static native String recItemGetName(long j, int i);

    private static native int recItemGetPage(long j, int i);

    private static native boolean recItemInsert(long j, String str, int i);

    private static native boolean recItemRemove(long j, int i);

    private static native long recOpen(long j, String str);

    public void Close() {
        close(this.m_hand);
        this.m_hand = 0L;
    }

    public boolean OpenOrCreate(String str) {
        long jOpenAndCreate = openAndCreate(str);
        this.m_hand = jOpenAndCreate;
        return jOpenAndCreate != 0;
    }

    public void RecClose(long j) {
        recClose(j);
    }

    public int RecGetCount(long j) {
        return recGetCount(j);
    }

    public String RecItemGetName(long j, int i) {
        return recItemGetName(j, i);
    }

    public int RecItemGetPage(long j, int i) {
        return recItemGetPage(j, i);
    }

    public boolean RecItemInsert(long j, String str, int i) {
        return recItemInsert(j, str, i);
    }

    public boolean RecItemRemove(long j, int i) {
        return recItemRemove(j, i);
    }

    public long RecOpen(String str) {
        return recOpen(this.m_hand, str);
    }

    public void finalize() throws Throwable {
        Close();
        super.finalize();
    }
}
