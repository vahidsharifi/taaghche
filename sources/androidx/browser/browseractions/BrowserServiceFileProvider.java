package androidx.browser.browseractions;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.content.FileProvider;
import androidx.core.util.AtomicFile;
import defpackage.l2;
import defpackage.v1;
import defpackage.xt1;
import defpackage.ze;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Deprecated
public final class BrowserServiceFileProvider extends FileProvider {
    private static final String AUTHORITY_SUFFIX = ".image_provider";
    private static final String CLIP_DATA_LABEL = "image_provider_uris";
    private static final String CONTENT_SCHEME = "content";
    private static final String FILE_EXTENSION = ".png";
    private static final String FILE_SUB_DIR = "image_provider";
    private static final String FILE_SUB_DIR_NAME = "image_provider_images/";
    private static final String LAST_CLEANUP_TIME_KEY = "last_cleanup_time";
    private static final String TAG = "BrowserServiceFP";
    public static Object sFileCleanupLock = new Object();

    public static class a implements Runnable {
        public final /* synthetic */ ContentResolver a;
        public final /* synthetic */ Uri b;
        public final /* synthetic */ ResolvableFuture c;

        public a(ContentResolver contentResolver, Uri uri, ResolvableFuture resolvableFuture) {
            this.a = contentResolver;
            this.b = uri;
            this.c = resolvableFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.a.openFileDescriptor(this.b, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    this.c.setException(new FileNotFoundException());
                    return;
                }
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                parcelFileDescriptorOpenFileDescriptor.close();
                if (bitmapDecodeFileDescriptor == null) {
                    this.c.setException(new IOException("File could not be decoded."));
                } else {
                    this.c.set(bitmapDecodeFileDescriptor);
                }
            } catch (IOException e) {
                this.c.setException(e);
            }
        }
    }

    public static class b extends AsyncTask<Void, Void, Void> {
        public static final long b;
        public static final long c;
        public static final long d;
        public final Context a;

        static {
            TimeUnit timeUnit = TimeUnit.DAYS;
            b = timeUnit.toMillis(7L);
            c = timeUnit.toMillis(7L);
            d = timeUnit.toMillis(1L);
        }

        public b(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(Void[] voidArr) {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(this.a.getPackageName() + BrowserServiceFileProvider.AUTHORITY_SUFFIX, 0);
            boolean z = true;
            if (!(System.currentTimeMillis() > sharedPreferences.getLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, System.currentTimeMillis()) + c)) {
                return null;
            }
            synchronized (BrowserServiceFileProvider.sFileCleanupLock) {
                File file = new File(this.a.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);
                if (!file.exists()) {
                    return null;
                }
                File[] fileArrListFiles = file.listFiles();
                long jCurrentTimeMillis = System.currentTimeMillis() - b;
                for (File file2 : fileArrListFiles) {
                    if (file2.getName().endsWith("..png") && file2.lastModified() < jCurrentTimeMillis && !file2.delete()) {
                        l2.c(file2.getAbsoluteFile());
                        z = false;
                    }
                }
                long jCurrentTimeMillis2 = z ? System.currentTimeMillis() : (System.currentTimeMillis() - c) + d;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(BrowserServiceFileProvider.LAST_CLEANUP_TIME_KEY, jCurrentTimeMillis2);
                editorEdit.apply();
                return null;
            }
        }
    }

    public static class c extends AsyncTask<String, Void, Void> {
        public final Context a;
        public final String b;
        public final Bitmap c;
        public final Uri d;
        public final ResolvableFuture<Uri> e;

        public c(Context context, String str, Bitmap bitmap, Uri uri, ResolvableFuture<Uri> resolvableFuture) {
            this.a = context.getApplicationContext();
            this.b = str;
            this.c = bitmap;
            this.d = uri;
            this.e = resolvableFuture;
        }

        public final void a(File file) {
            FileOutputStream fileOutputStreamStartWrite;
            if (Build.VERSION.SDK_INT < 22) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    this.c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                    this.e.set(this.d);
                    return;
                } catch (IOException e) {
                    this.e.setException(e);
                    return;
                }
            }
            AtomicFile atomicFile = new AtomicFile(file);
            try {
                fileOutputStreamStartWrite = atomicFile.startWrite();
            } catch (IOException e2) {
                e = e2;
                fileOutputStreamStartWrite = null;
            }
            try {
                this.c.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamStartWrite);
                fileOutputStreamStartWrite.close();
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                this.e.set(this.d);
            } catch (IOException e3) {
                e = e3;
                atomicFile.failWrite(fileOutputStreamStartWrite);
                this.e.setException(e);
            }
        }

        @Override // android.os.AsyncTask
        public final Void doInBackground(String[] strArr) {
            File file = new File(this.a.getFilesDir(), BrowserServiceFileProvider.FILE_SUB_DIR);
            synchronized (BrowserServiceFileProvider.sFileCleanupLock) {
                if (!file.exists() && !file.mkdir()) {
                    this.e.setException(new IOException("Could not create file directory."));
                    return null;
                }
                File file2 = new File(file, this.b + BrowserServiceFileProvider.FILE_EXTENSION);
                if (file2.exists()) {
                    this.e.set(this.d);
                } else {
                    a(file2);
                }
                file2.setLastModified(System.currentTimeMillis());
                return null;
            }
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r3) {
            new b(this.a).executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    private static Uri generateUri(Context context, String str) {
        return new Uri.Builder().scheme("content").authority(context.getPackageName() + AUTHORITY_SUFFIX).path(ze.d(FILE_SUB_DIR_NAME, str, FILE_EXTENSION)).build();
    }

    public static void grantReadPermission(@NonNull Intent intent, @Nullable List<Uri> list, @NonNull Context context) {
        if (list == null || list.size() == 0) {
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        intent.addFlags(1);
        ClipData clipDataNewUri = ClipData.newUri(contentResolver, CLIP_DATA_LABEL, list.get(0));
        for (int i = 1; i < list.size(); i++) {
            clipDataNewUri.addItem(new ClipData.Item(list.get(i)));
        }
        intent.setClipData(clipDataNewUri);
    }

    @NonNull
    public static xt1<Bitmap> loadBitmap(@NonNull ContentResolver contentResolver, @NonNull Uri uri) {
        ResolvableFuture resolvableFutureCreate = ResolvableFuture.create();
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new a(contentResolver, uri, resolvableFutureCreate));
        return resolvableFutureCreate;
    }

    @NonNull
    @UiThread
    public static ResolvableFuture<Uri> saveBitmap(@NonNull Context context, @NonNull Bitmap bitmap, @NonNull String str, int i) {
        StringBuilder sbE = v1.e(str, "_");
        sbE.append(Integer.toString(i));
        String string = sbE.toString();
        Uri uriGenerateUri = generateUri(context, string);
        ResolvableFuture<Uri> resolvableFutureCreate = ResolvableFuture.create();
        new c(context, string, bitmap, uriGenerateUri, resolvableFutureCreate).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
        return resolvableFutureCreate;
    }
}
