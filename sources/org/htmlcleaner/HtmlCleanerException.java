package org.htmlcleaner;

/* JADX INFO: loaded from: classes3.dex */
public class HtmlCleanerException extends RuntimeException {
    public HtmlCleanerException(Throwable th) {
        super(th);
    }

    public HtmlCleanerException() {
        super("HtmlCleaner expression occureed!");
    }

    public HtmlCleanerException(String str) {
        super(str);
    }
}
