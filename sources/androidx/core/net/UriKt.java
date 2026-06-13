package androidx.core.net;

import android.net.Uri;
import defpackage.kb;
import defpackage.np;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class UriKt {
    public static final File toFile(Uri uri) {
        kb.f(uri, "<this>");
        if (!kb.a(uri.getScheme(), np.COL_BOOK_FILE)) {
            throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
    }

    public static final Uri toUri(String str) {
        kb.f(str, "<this>");
        Uri uri = Uri.parse(str);
        kb.e(uri, "parse(this)");
        return uri;
    }

    public static final Uri toUri(File file) {
        kb.f(file, "<this>");
        Uri uriFromFile = Uri.fromFile(file);
        kb.e(uriFromFile, "fromFile(this)");
        return uriFromFile;
    }
}
