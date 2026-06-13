package defpackage;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class lf3 implements lq0<InputStream> {
    public final kd a;

    public lf3(kd kdVar) {
        this.a = kdVar;
    }

    @Override // defpackage.lq0
    public final boolean b(@NonNull InputStream inputStream, @NonNull File file, @NonNull sc2 sc2Var) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream2 = inputStream;
        byte[] bArr = (byte[]) this.a.f(65536, byte[].class);
        boolean z = false;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (IOException unused) {
            }
        } catch (IOException unused2) {
        } catch (Throwable th) {
            th = th;
        }
        while (true) {
            try {
                int i = inputStream2.read(bArr);
                if (i == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            } catch (IOException unused3) {
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                this.a.e(bArr);
                return z;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                this.a.e(bArr);
                throw th;
            }
            this.a.e(bArr);
            return z;
        }
        fileOutputStream.close();
        z = true;
        fileOutputStream.close();
        this.a.e(bArr);
        return z;
    }
}
