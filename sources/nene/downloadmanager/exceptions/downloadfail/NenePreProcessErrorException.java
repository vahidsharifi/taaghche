package nene.downloadmanager.exceptions.downloadfail;

/* JADX INFO: loaded from: classes3.dex */
public class NenePreProcessErrorException extends NeneDownloadFailException {
    public NenePreProcessErrorException(String str) {
        super(str);
    }

    @Override // nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException
    public final int b() {
        return 1341;
    }

    public NenePreProcessErrorException(String str, Throwable th) {
        super(str, th);
    }
}
