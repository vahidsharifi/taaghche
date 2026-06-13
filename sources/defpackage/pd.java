package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class pd {
    public static void a(Context context, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        FileOutputStream fileOutputStream4 = null;
        FileOutputStream fileOutputStream5 = null;
        InputStream inputStream2 = null;
        try {
            inputStreamOpen = context.getAssets().open("index_file");
            try {
                fileOutputStream3 = new FileOutputStream(new File(str, "index_file"));
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused2) {
            fileOutputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i != -1) {
                    fileOutputStream3.write(bArr, 0, i);
                } else {
                    try {
                        break;
                    } catch (IOException unused3) {
                    }
                }
            }
            inputStreamOpen.close();
        } catch (IOException unused4) {
            fileOutputStream4 = fileOutputStream3;
            FileOutputStream fileOutputStream6 = fileOutputStream4;
            inputStream2 = inputStreamOpen;
            fileOutputStream2 = fileOutputStream6;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (IOException unused5) {
                }
            }
            if (fileOutputStream2 == null) {
                return;
            } else {
                fileOutputStream3 = fileOutputStream2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream5 = fileOutputStream3;
            FileOutputStream fileOutputStream7 = fileOutputStream5;
            inputStream = inputStreamOpen;
            fileOutputStream = fileOutputStream7;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused6) {
                }
            }
            if (fileOutputStream == null) {
                throw th;
            }
            try {
                fileOutputStream.close();
                throw th;
            } catch (IOException unused7) {
                throw th;
            }
        }
        try {
            fileOutputStream3.close();
        } catch (IOException unused8) {
        }
    }
}
