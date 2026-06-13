package com.squareup.okhttp.internal.io;

import defpackage.dc3;
import defpackage.hd3;
import defpackage.sb2;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface FileSystem {
    public static final FileSystem SYSTEM = new a();

    public static class a implements FileSystem {
        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final dc3 appendingSink(File file) {
            try {
                return sb2.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return sb2.a(file);
            }
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final void delete(File file) throws IOException {
            if (file.delete() || !file.exists()) {
                return;
            }
            throw new IOException("failed to delete " + file);
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final void deleteContents(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("not a readable directory: " + file);
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteContents(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete " + file2);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final boolean exists(File file) {
            return file.exists();
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final void rename(File file, File file2) throws IOException {
            delete(file2);
            if (file.renameTo(file2)) {
                return;
            }
            throw new IOException("failed to rename " + file + " to " + file2);
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final dc3 sink(File file) {
            try {
                return sb2.c(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return sb2.c(file);
            }
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final long size(File file) {
            return file.length();
        }

        @Override // com.squareup.okhttp.internal.io.FileSystem
        public final hd3 source(File file) {
            return sb2.f(file);
        }
    }

    dc3 appendingSink(File file);

    void delete(File file);

    void deleteContents(File file);

    boolean exists(File file);

    void rename(File file, File file2);

    dc3 sink(File file);

    long size(File file);

    hd3 source(File file);
}
