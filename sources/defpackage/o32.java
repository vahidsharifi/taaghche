package defpackage;

import android.os.AsyncTask;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class o32 {
    public static final List<String> v = Arrays.asList("fb_mobile_add_to_cart", "fb_mobile_complete_registration", "other", "fb_mobile_purchase");
    public static final Map<String, String> w = new b();
    public String a;
    public File b;
    public File c;
    public File d;
    public int e;
    public float[] f;

    @Nullable
    public String g;

    @Nullable
    public String h;

    @Nullable
    public d i;

    @Nullable
    public d j;

    @Nullable
    public d k;

    @Nullable
    public d l;

    @Nullable
    public d m;

    @Nullable
    public d n;

    @Nullable
    public d o;

    @Nullable
    public d p;

    @Nullable
    public d q;

    @Nullable
    public d r;

    @Nullable
    public d s;

    @Nullable
    public d t;

    @Nullable
    public d u;

    public class a implements Runnable {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x01b1  */
        /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r2v54, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 470
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: o32.a.run():void");
        }
    }

    public static class b extends HashMap<String, String> {
        public b() {
            put("embedding.weight", "embed.weight");
            put("dense1.weight", "fc1.weight");
            put("dense2.weight", "fc2.weight");
            put("dense3.weight", "fc3.weight");
            put("dense1.bias", "fc1.bias");
            put("dense2.bias", "fc2.bias");
            put("dense3.bias", "fc3.bias");
        }
    }

    public static class c extends AsyncTask<String, Void, Boolean> {
        public Runnable a;
        public File b;
        public String c;

        public c(String str, File file, Runnable runnable) {
            this.c = str;
            this.b = file;
            this.a = runnable;
        }

        @Override // android.os.AsyncTask
        public final Boolean doInBackground(String[] strArr) {
            try {
                URL url = new URL(this.c);
                int contentLength = url.openConnection().getContentLength();
                DataInputStream dataInputStream = new DataInputStream(url.openStream());
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Boolean bool) {
            if (bool.booleanValue()) {
                this.a.run();
            }
        }
    }

    public static class d {
        public int[] a;
        public float[] b;

        public d(int[] iArr, float[] fArr) {
            this.a = iArr;
            this.b = fArr;
        }
    }

    public o32(String str, int i, String str2, @Nullable String str3, float[] fArr) {
        this.a = str;
        this.e = i;
        this.f = fArr;
        this.g = str2;
        this.h = str3;
        HashSet<uv1> hashSet = com.facebook.c.a;
        at3.d();
        File file = new File(com.facebook.c.i.getFilesDir(), "facebook_ml/");
        this.d = file;
        if (!file.exists()) {
            this.d.mkdirs();
        }
        this.b = new File(this.d, str + "_" + i);
        this.c = new File(this.d, str + "_" + i + "_rule");
    }

    public final void a(Runnable runnable) {
        a aVar = new a(runnable);
        if (this.b.exists()) {
            aVar.run();
        } else if (this.g != null) {
            new c(this.g, this.b, aVar).execute(new String[0]);
        }
        File[] fileArrListFiles = this.d.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        String str = this.a + "_" + this.e;
        for (File file : fileArrListFiles) {
            String name = file.getName();
            if (name.startsWith(this.a) && !name.startsWith(str)) {
                file.delete();
            }
        }
    }
}
