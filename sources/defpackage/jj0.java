package defpackage;

import defpackage.gb0;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class jj0 extends hb0 {
    public final String[] c;

    public jj0(gb0.e eVar, String... strArr) {
        super(eVar);
        String[] strArr2 = (String[]) strArr.clone();
        Arrays.sort(strArr2);
        this.c = strArr2;
    }

    @Override // defpackage.hb0
    public final FileVisitResult a(Path path) throws IOException {
        boolean z;
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
        try {
            if (directoryStreamNewDirectoryStream.iterator().hasNext()) {
                z = false;
                directoryStreamNewDirectoryStream.close();
            } else {
                directoryStreamNewDirectoryStream.close();
                z = true;
            }
            if (z) {
                Files.deleteIfExists(path);
            }
            this.a.b().a();
            return FileVisitResult.CONTINUE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (directoryStreamNewDirectoryStream != null) {
                    try {
                        directoryStreamNewDirectoryStream.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th2;
            }
        }
    }

    @Override // defpackage.hb0, java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    /* JADX INFO: renamed from: c */
    public final FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) throws IOException {
        if (d(path) && Files.exists(path, new LinkOption[0])) {
            Files.deleteIfExists(path);
        }
        b(basicFileAttributes);
        return FileVisitResult.CONTINUE;
    }

    public final boolean d(Path path) {
        String[] strArr = this.c;
        Path fileName = path.getFileName();
        return Arrays.binarySearch(strArr, fileName == null ? null : fileName.toString()) < 0;
    }

    @Override // defpackage.hb0, java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        return a((Path) obj);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public final FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) throws IOException {
        Path path = (Path) obj;
        super.preVisitDirectory(path, basicFileAttributes);
        return d(path) ? FileVisitResult.CONTINUE : FileVisitResult.SKIP_SUBTREE;
    }
}
