package nene.downloadmanager.exceptions.downloadfail;

import androidx.renderscript.ScriptIntrinsicBLAS;

/* JADX INFO: loaded from: classes3.dex */
public class NeneStorageException extends NeneDownloadFailException {
    public NeneStorageException(String str) {
        super(str);
    }

    @Override // nene.downloadmanager.exceptions.downloadfail.NeneDownloadFailException
    public final int b() {
        return ScriptIntrinsicBLAS.UNIT;
    }

    public NeneStorageException(String str, Throwable th) {
        super(str, th);
    }
}
