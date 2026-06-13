package com.microsoft.appcenter.crashes.model;

/* JADX INFO: loaded from: classes2.dex */
public class NativeException extends RuntimeException {
    public NativeException() {
        super("Native exception read from a minidump file");
    }
}
