package nene.downloadmanager.exceptions.downloadfail;

/* JADX INFO: loaded from: classes3.dex */
public class NeneNetworkException extends NeneDownloadFailException {
    public static final /* synthetic */ int c = 0;

    public NeneNetworkException(String str) {
        super(str);
    }

    @Override // nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException
    public int b() {
        return 133;
    }

    public NeneNetworkException(String str, Throwable th) {
        super(str, th);
    }
}
