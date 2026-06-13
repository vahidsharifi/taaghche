package com.google.android.exoplayer2.offline;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public interface WritableDownloadIndex extends DownloadIndex {
    void putDownload(Download download);

    void removeDownload(String str);

    void setDownloadingStatesToQueued();

    void setStatesToRemoving();

    void setStopReason(int i);

    void setStopReason(String str, int i);
}
