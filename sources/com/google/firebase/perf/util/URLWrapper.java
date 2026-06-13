package com.google.firebase.perf.util;

import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes2.dex */
public class URLWrapper {
    private final URL mURL;

    public URLWrapper(URL url) {
        this.mURL = url;
    }

    public URLConnection openConnection() {
        return this.mURL.openConnection();
    }

    public String toString() {
        return this.mURL.toString();
    }
}
