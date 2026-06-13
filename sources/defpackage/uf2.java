package defpackage;

import defpackage.gb0;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes3.dex */
public final class uf2 {
    public static gb0.e a(Path path) throws IOException {
        if (Files.isDirectory(path, new LinkOption[0])) {
            jj0 jj0Var = new jj0(new gb0.d(), new String[0]);
            Files.walkFileTree(path, jj0Var);
            return jj0Var.a;
        }
        if (Files.isDirectory(path, new LinkOption[0])) {
            throw new NotDirectoryException(path.toString());
        }
        gb0.d dVar = new gb0.d();
        long size = Files.exists(path, new LinkOption[0]) ? Files.size(path) : 0L;
        if (Files.deleteIfExists(path)) {
            dVar.c.a();
            dVar.a.add(size);
        }
        return dVar;
    }
}
