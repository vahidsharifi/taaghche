package com.yandex.metrica.impl.ob;

import android.app.WallpaperManager;

/* JADX INFO: loaded from: classes2.dex */
final class V2<T, R> implements Zm<WallpaperManager, Integer> {
    public final /* synthetic */ int a;

    public V2(int i) {
        this.a = i;
    }

    @Override // com.yandex.metrica.impl.ob.Zm
    public Integer a(WallpaperManager wallpaperManager) {
        return Integer.valueOf(wallpaperManager.getWallpaperId(this.a));
    }
}
