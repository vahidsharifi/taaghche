package defpackage;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import ir.mservices.mybook.R;
import ir.taaghche.core.utils.StorageNotFoundException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public final class my0 {
    public static boolean a(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        boolean z = true;
        for (String str : file.list()) {
            if (!str.equalsIgnoreCase("lib") && !str.equalsIgnoreCase("dumps")) {
                z = b(new File(file, str)) && z;
            }
        }
        return z;
    }

    public static boolean b(File file) {
        if (!file.isDirectory()) {
            return (file.getName().endsWith(".stacktrace") || file.getName().endsWith(".description") || file.getName().endsWith(".user") || file.getName().endsWith(".contact") || file.getName().contains("HockeySDK") || file.getName().contains(RemoteConfigComponent.DEFAULT_NAMESPACE) || !file.delete()) ? false : true;
        }
        boolean z = true;
        for (String str : file.list()) {
            z = b(new File(file, str)) && z;
        }
        return z;
    }

    public static String c(Context context) throws StorageNotFoundException {
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            return externalFilesDir.toString();
        }
        throw new StorageNotFoundException(context.getResources().getString(R.string.storage_not_found_message));
    }

    public static String d(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(c(context));
        return h0.a(sb, File.separator, "dumps");
    }

    public static File e(Context context) {
        return new File(c(context), context.getResources().getString(R.string.taaghche) + "_highlight10.jpg");
    }

    public static String f(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(c(context));
        return h0.a(sb, File.separator, "index_file2");
    }

    public static String g(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        return h0.a(sb, File.separator, "index_file2");
    }

    public static String h(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(c(context));
        return h0.a(sb, File.separator, "index_file3");
    }

    public static String i(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        return h0.a(sb, File.separator, "index_file3");
    }

    public static String j(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(c(context));
        return h0.a(sb, File.separator, "index_file");
    }

    public static String k(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        return h0.a(sb, File.separator, "index_file");
    }

    public static File l(Context context, jp jpVar) {
        return new File(c(context), context.getResources().getString(R.string.taaghche) + "_" + jpVar.getId() + ".jpg");
    }

    public static void m(String str, String str2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(str);
        FileOutputStream fileOutputStream = new FileOutputStream(str2);
        byte[] bArr = new byte[1024];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i <= 0) {
                break;
            } else {
                fileOutputStream.write(bArr, 0, i);
            }
        }
        fileInputStream.close();
        fileOutputStream.close();
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static String n(String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(str));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
        }
    }

    public static String o(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(line);
        }
    }
}
