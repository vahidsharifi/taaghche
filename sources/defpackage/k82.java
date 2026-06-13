package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k82 {
    public final Context a;

    public k82(Context context) {
        this.a = context.getApplicationContext();
    }

    public static String a(String str, hy0 hy0Var, boolean z) {
        String str2;
        StringBuilder sbA = p12.a("lottie_cache_");
        sbA.append(str.replaceAll("\\W+", ""));
        if (z) {
            hy0Var.getClass();
            str2 = ".temp" + hy0Var.a;
        } else {
            str2 = hy0Var.a;
        }
        sbA.append(str2);
        return sbA.toString();
    }

    public final File b() {
        File file = new File(this.a.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public final File c(String str, InputStream inputStream, hy0 hy0Var) throws IOException {
        File file = new File(b(), a(str, hy0Var, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        fileOutputStream.flush();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } finally {
                fileOutputStream.close();
            }
        } finally {
            inputStream.close();
        }
    }
}
