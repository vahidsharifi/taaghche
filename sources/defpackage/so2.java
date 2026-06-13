package defpackage;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import androidx.documentfile.provider.DocumentFile;
import com.google.firebase.crashlytics.internal.report.network.DefaultCreateReportSpiCall;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class so2 extends DocumentFile {
    public File a;

    public so2(@Nullable DocumentFile documentFile, File file) {
        super(documentFile);
        this.a = file;
    }

    public static boolean a(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zA = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    zA &= a(file2);
                }
                if (!file2.delete()) {
                    file2.toString();
                    zA = false;
                }
            }
        }
        return zA;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean canRead() {
        return this.a.canRead();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean canWrite() {
        return this.a.canWrite();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public final DocumentFile createDirectory(String str) {
        File file = new File(this.a, str);
        if (file.isDirectory() || file.mkdir()) {
            return new so2(this, file);
        }
        return null;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public final DocumentFile createFile(String str, String str2) {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        if (extensionFromMimeType != null) {
            str2 = ze.d(str2, ".", extensionFromMimeType);
        }
        File file = new File(this.a, str2);
        try {
            file.createNewFile();
            return new so2(this, file);
        } catch (IOException e) {
            e.toString();
            return null;
        }
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean delete() {
        a(this.a);
        return this.a.delete();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean exists() {
        return this.a.exists();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final String getName() {
        return this.a.getName();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    @Nullable
    public final String getType() {
        if (this.a.isDirectory()) {
            return null;
        }
        String name = this.a.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(iLastIndexOf + 1).toLowerCase());
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        return DefaultCreateReportSpiCall.FILE_CONTENT_TYPE;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final Uri getUri() {
        return Uri.fromFile(this.a);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean isDirectory() {
        return this.a.isDirectory();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean isFile() {
        return this.a.isFile();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean isVirtual() {
        return false;
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final long lastModified() {
        return this.a.lastModified();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final long length() {
        return this.a.length();
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final DocumentFile[] listFiles() {
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = this.a.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                arrayList.add(new so2(this, file));
            }
        }
        return (DocumentFile[]) arrayList.toArray(new DocumentFile[arrayList.size()]);
    }

    @Override // androidx.documentfile.provider.DocumentFile
    public final boolean renameTo(String str) {
        File file = new File(this.a.getParentFile(), str);
        if (!this.a.renameTo(file)) {
            return false;
        }
        this.a = file;
        return true;
    }
}
