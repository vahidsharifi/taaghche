package nene.downloadmanager.exceptions.downloadfail;

/* JADX INFO: loaded from: classes3.dex */
public class NeneNoCategoryException extends NeneDownloadFailException {
    public NeneNoCategoryException(String str) {
        super(str);
    }

    @Override // nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException
    public final int b() {
        return 1311;
    }

    public NeneNoCategoryException(String str, Throwable th) {
        super(str, th);
    }
}
