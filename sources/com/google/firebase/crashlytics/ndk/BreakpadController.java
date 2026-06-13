package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.ndk.SessionFiles;
import defpackage.p12;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
class BreakpadController implements NativeComponentController {
    private static final String APP_METADATA_FILE = "app.json";
    private static final String DEVICE_METADATA_FILE = "device.json";
    private static final String OS_METADATA_FILE = "os.json";
    private static final String SESSION_METADATA_FILE = "session.json";
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final Context context;
    private final CrashFilesManager filesManager;
    private final NativeApi nativeApi;

    public BreakpadController(Context context, NativeApi nativeApi, CrashFilesManager crashFilesManager) {
        this.context = context;
        this.nativeApi = nativeApi;
        this.filesManager = crashFilesManager;
    }

    @Nullable
    private static File getSingleFileWithExtension(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    private void writeSessionJsonFile(String str, String str2, String str3) throws Throwable {
        writeTextFile(new File(this.filesManager.getSessionFileDirectory(str), str3), str2);
    }

    private static void writeTextFile(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), UTF_8));
        } catch (IOException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(str);
            CommonUtils.closeOrLog(bufferedWriter, "Failed to close " + file);
        } catch (IOException unused2) {
            bufferedWriter2 = bufferedWriter;
            CommonUtils.closeOrLog(bufferedWriter2, "Failed to close " + file);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.closeOrLog(bufferedWriter2, "Failed to close " + file);
            throw th;
        }
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public boolean finalizeSession(String str) {
        this.filesManager.deleteSessionFilesDirectory(str);
        return true;
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    @NonNull
    public SessionFiles getFilesForSession(String str) {
        File sessionFileDirectory = this.filesManager.getSessionFileDirectory(str);
        File file = new File(sessionFileDirectory, "pending");
        Logger logger = Logger.getLogger();
        StringBuilder sbA = p12.a("Minidump directory: ");
        sbA.append(file.getAbsolutePath());
        logger.d(sbA.toString());
        File singleFileWithExtension = getSingleFileWithExtension(file, ".dmp");
        Logger logger2 = Logger.getLogger();
        StringBuilder sbA2 = p12.a("Minidump ");
        sbA2.append((singleFileWithExtension == null || !singleFileWithExtension.exists()) ? "does not exist" : "exists");
        logger2.d(sbA2.toString());
        SessionFiles.Builder builder = new SessionFiles.Builder();
        if (sessionFileDirectory != null && sessionFileDirectory.exists() && file.exists()) {
            builder.minidumpFile(getSingleFileWithExtension(file, ".dmp")).metadataFile(getSingleFileWithExtension(sessionFileDirectory, ".device_info")).sessionFile(new File(sessionFileDirectory, SESSION_METADATA_FILE)).appFile(new File(sessionFileDirectory, APP_METADATA_FILE)).deviceFile(new File(sessionFileDirectory, DEVICE_METADATA_FILE)).osFile(new File(sessionFileDirectory, OS_METADATA_FILE));
        }
        return builder.build();
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public boolean hasCrashDataForSession(String str) {
        File file;
        return this.filesManager.hasSessionFileDirectory(str) && (file = getFilesForSession(str).minidump) != null && file.exists();
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public boolean initialize(String str) {
        File sessionFileDirectory = this.filesManager.getSessionFileDirectory(str);
        if (sessionFileDirectory == null) {
            return false;
        }
        try {
            return this.nativeApi.initialize(sessionFileDirectory.getCanonicalPath(), this.context.getAssets());
        } catch (IOException e) {
            Logger.getLogger().e("Error initializing CrashlyticsNdk", e);
            return false;
        }
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeBeginSession(String str, String str2, long j) throws Throwable {
        writeSessionJsonFile(str, SessionMetadataJsonSerializer.serializeBeginSession(str, str2, j), SESSION_METADATA_FILE);
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeSessionApp(String str, String str2, String str3, String str4, String str5, int i, String str6) throws Throwable {
        if (TextUtils.isEmpty(str6)) {
            str6 = "";
        }
        writeSessionJsonFile(str, SessionMetadataJsonSerializer.serializeSessionApp(str2, str3, str4, str5, i, str6), APP_METADATA_FILE);
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeSessionDevice(String str, int i, String str2, int i2, long j, long j2, boolean z, int i3, String str3, String str4) throws Throwable {
        writeSessionJsonFile(str, SessionMetadataJsonSerializer.serializeSessionDevice(i, str2, i2, j, j2, z, i3, str3, str4), DEVICE_METADATA_FILE);
    }

    @Override // com.google.firebase.crashlytics.ndk.NativeComponentController
    public void writeSessionOs(String str, String str2, String str3, boolean z) throws Throwable {
        writeSessionJsonFile(str, SessionMetadataJsonSerializer.serializeSessionOs(str2, str3, z), OS_METADATA_FILE);
    }
}
