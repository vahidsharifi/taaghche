package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import nene.downloadmanager.exceptions.downloadfail.NeneStorageException;

/* JADX INFO: loaded from: classes3.dex */
public final class g82 {
    public static final /* synthetic */ int a = 0;

    static {
        f72.b("NeneIOUtils");
    }

    public static void a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static void b(File file) throws NeneStorageException {
        if (file.exists()) {
            if (file.isDirectory()) {
                try {
                    ny0.a(file);
                } catch (IOException e) {
                    throw new NeneStorageException("Could not delete directory: " + file, e);
                }
            } else if (!file.delete()) {
                throw new NeneStorageException("Could not delete file: " + file);
            }
            file.getName();
        }
    }
}
