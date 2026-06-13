package androidx.paging;

/* JADX INFO: loaded from: classes.dex */
public interface UiReceiver {
    void accessHint(ViewportHint viewportHint);

    void refresh();

    void retry();
}
