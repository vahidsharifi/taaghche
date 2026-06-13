package nene.downloadmanager.exceptions.downloadfail;

/* JADX INFO: loaded from: classes3.dex */
public class NeneNetworkBadResponseException extends NeneNetworkException {
    public NeneNetworkBadResponseException(String str) {
        super(str);
    }

    @Override // nene.downloadmanager.exceptions.downloadfail.NeneNetworkException, nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException
    public final int b() {
        return 1333;
    }

    public NeneNetworkBadResponseException(String str, Throwable th) {
        super(str, th);
    }
}
