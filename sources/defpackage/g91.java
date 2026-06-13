package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g91 {
    public static final String TYPE_DELETE = "delete";
    public static final String TYPE_UPDATE = "update";
    public f91 data;
    public String serverId;
    public String type;

    public boolean isDeleteType() {
        String str = this.type;
        return str != null && str.equals(TYPE_DELETE);
    }

    public boolean isUpdateType() {
        String str = this.type;
        return str != null && str.equals(TYPE_UPDATE);
    }
}
