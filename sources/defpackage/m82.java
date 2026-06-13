package defpackage;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class m82 {
    public final String a;

    @Nullable
    public final k82 b;

    public m82(Context context, String str, @Nullable String str2) {
        Context applicationContext = context.getApplicationContext();
        this.a = str;
        if (str2 == null) {
            this.b = null;
        } else {
            this.b = new k82(applicationContext);
        }
    }

    @WorkerThread
    public final qx1<cx1> a() throws ProtocolException {
        tv1.a();
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.a).openConnection();
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                qx1<cx1> qx1VarC = c(httpURLConnection);
                cx1 cx1Var = qx1VarC.a;
                tv1.a();
                return qx1VarC;
            }
            return new qx1<>((Throwable) new IllegalArgumentException("Unable to fetch " + this.a + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + b(httpURLConnection)));
        } catch (Exception e) {
            return new qx1<>((Throwable) e);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public final String b(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Nullable
    public final qx1<cx1> c(HttpURLConnection httpURLConnection) {
        hy0 hy0Var;
        qx1<cx1> qx1VarB;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = AbstractSpiCall.ACCEPT_JSON_VALUE;
        }
        if (contentType.contains("application/zip")) {
            tv1.a();
            hy0Var = hy0.ZIP;
            k82 k82Var = this.b;
            qx1VarB = k82Var == null ? ex1.d(new ZipInputStream(httpURLConnection.getInputStream()), null) : ex1.d(new ZipInputStream(new FileInputStream(k82Var.c(this.a, httpURLConnection.getInputStream(), hy0Var))), this.a);
        } else {
            tv1.a();
            hy0Var = hy0.JSON;
            k82 k82Var2 = this.b;
            qx1VarB = k82Var2 == null ? ex1.b(httpURLConnection.getInputStream(), null) : ex1.b(new FileInputStream(new File(k82Var2.c(this.a, httpURLConnection.getInputStream(), hy0Var).getAbsolutePath())), this.a);
        }
        k82 k82Var3 = this.b;
        if (k82Var3 != null && qx1VarB.a != null) {
            File file = new File(k82Var3.b(), k82.a(this.a, hy0Var, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            tv1.a();
            if (!zRenameTo) {
                StringBuilder sbA = p12.a("Unable to rename cache file ");
                sbA.append(file.getAbsolutePath());
                sbA.append(" to ");
                sbA.append(file2.getAbsolutePath());
                sbA.append(".");
                tv1.b(sbA.toString());
            }
        }
        return qx1VarB;
    }
}
