package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.room.DatabaseConfiguration;
import androidx.room.util.CopyLock;
import androidx.room.util.DBUtil;
import androidx.room.util.FileUtil;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public final class m03 implements SupportSQLiteOpenHelper {

    @NonNull
    public final Context a;

    @Nullable
    public final String b;

    @Nullable
    public final File c;
    public final int d;

    @NonNull
    public final SupportSQLiteOpenHelper e;

    @Nullable
    public DatabaseConfiguration f;
    public boolean g;

    public m03(@NonNull Context context, @Nullable String str, @Nullable File file, int i, @NonNull SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        this.a = context;
        this.b = str;
        this.c = file;
        this.d = i;
        this.e = supportSQLiteOpenHelper;
    }

    public final void a(File file) throws IOException {
        ReadableByteChannel channel;
        if (this.b != null) {
            channel = Channels.newChannel(this.a.getAssets().open(this.b));
        } else {
            if (this.c == null) {
                throw new IllegalStateException("copyFromAssetPath and copyFromFile == null!");
            }
            channel = new FileInputStream(this.c).getChannel();
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        FileUtil.copy(channel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            StringBuilder sbA = p12.a("Failed to create directories for ");
            sbA.append(file.getAbsolutePath());
            throw new IOException(sbA.toString());
        }
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        StringBuilder sbA2 = p12.a("Failed to move intermediate file (");
        sbA2.append(fileCreateTempFile.getAbsolutePath());
        sbA2.append(") to destination (");
        sbA2.append(file.getAbsolutePath());
        sbA2.append(").");
        throw new IOException(sbA2.toString());
    }

    public final void b() {
        String databaseName = getDatabaseName();
        File databasePath = this.a.getDatabasePath(databaseName);
        DatabaseConfiguration databaseConfiguration = this.f;
        CopyLock copyLock = new CopyLock(databaseName, this.a.getFilesDir(), databaseConfiguration == null || databaseConfiguration.multiInstanceInvalidation);
        try {
            copyLock.lock();
            if (!databasePath.exists()) {
                try {
                    a(databasePath);
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            } else {
                if (this.f == null) {
                    return;
                }
                try {
                    int version = DBUtil.readVersion(databasePath);
                    int i = this.d;
                    if (version == i) {
                        return;
                    }
                    if (this.f.isMigrationRequired(version, i)) {
                        return;
                    }
                    if (this.a.deleteDatabase(databaseName)) {
                        try {
                            a(databasePath);
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException unused2) {
                }
            }
        } finally {
            copyLock.unlock();
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e.close();
        this.g = false;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final String getDatabaseName() {
        return this.e.getDatabaseName();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final synchronized SupportSQLiteDatabase getReadableDatabase() {
        if (!this.g) {
            b();
            this.g = true;
        }
        return this.e.getReadableDatabase();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public final synchronized SupportSQLiteDatabase getWritableDatabase() {
        if (!this.g) {
            b();
            this.g = true;
        }
        return this.e.getWritableDatabase();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    @RequiresApi(api = 16)
    public final void setWriteAheadLoggingEnabled(boolean z) {
        this.e.setWriteAheadLoggingEnabled(z);
    }
}
