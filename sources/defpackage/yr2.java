package defpackage;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class yr2 implements FileFilter {
    public final /* synthetic */ Pattern a;

    public yr2(Pattern pattern) {
        this.a = pattern;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return this.a.matcher(file.getName()).matches();
    }
}
