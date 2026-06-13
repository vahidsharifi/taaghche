package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s91 {
    public int bookId;
    public f91 data;
    public String localId;
    public String serverId;

    public s91(Cdo cdo) {
        this.bookId = cdo.getBookId();
        this.localId = cdo.getLocalId();
        this.serverId = cdo.getServerId();
        this.data = new f91(cdo);
    }
}
