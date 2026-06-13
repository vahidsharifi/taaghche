package com.radaee.pdf;

/* JADX INFO: loaded from: classes2.dex */
public class Sign {
    public long m_hand;

    private static native String getContact(long j);

    private static native String getIssue(long j);

    private static native String getLocation(long j);

    private static native String getModDT(long j);

    private static native String getName(long j);

    private static native String getReason(long j);

    private static native String getSubject(long j);

    private static native long getVersion(long j);

    public String GetContact() {
        return getContact(this.m_hand);
    }

    public String GetIssue() {
        return getIssue(this.m_hand);
    }

    public String GetLocation() {
        return getLocation(this.m_hand);
    }

    public String GetModDateTime() {
        return getModDT(this.m_hand);
    }

    public String GetName() {
        return getName(this.m_hand);
    }

    public String GetReason() {
        return getReason(this.m_hand);
    }

    public String GetSubject() {
        return getSubject(this.m_hand);
    }

    public long GetVersion() {
        return getVersion(this.m_hand);
    }
}
