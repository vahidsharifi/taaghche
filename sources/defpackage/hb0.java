package defpackage;

import defpackage.gb0;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class hb0 extends kb3 {
    public static final String[] b = new String[0];
    public final gb0.e a;

    public hb0(gb0.e eVar) {
        this.a = eVar;
    }

    public FileVisitResult a(Path path) {
        this.a.b().a();
        return FileVisitResult.CONTINUE;
    }

    public final void b(BasicFileAttributes basicFileAttributes) {
        this.a.c().a();
        this.a.a().add(basicFileAttributes.size());
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        if (Files.exists(path, new LinkOption[0])) {
            b(basicFileAttributes);
        }
        return FileVisitResult.CONTINUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hb0)) {
            return false;
        }
        gb0.e eVar = this.a;
        gb0.e eVar2 = ((hb0) obj).a;
        if (eVar != eVar2) {
            return eVar != null && eVar.equals(eVar2);
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        return a((Path) obj);
    }

    public final String toString() {
        return this.a.toString();
    }
}
