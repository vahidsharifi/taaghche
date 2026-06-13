package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.images.ImageManager.ImageReceiver;
import com.google.android.gms.common.internal.Asserts;
import defpackage.d14;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public final zag a;
    public final /* synthetic */ ImageManager b;

    public a(ImageManager imageManager, zag zagVar) {
        this.b = imageManager;
        this.a = zagVar;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.HashMap, java.util.Map<android.net.Uri, com.google.android.gms.common.images.ImageManager$ImageReceiver>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.images.zag, com.google.android.gms.common.images.ImageManager$ImageReceiver>] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.HashMap, java.util.Map<android.net.Uri, java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.HashMap, java.util.Map<android.net.Uri, java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.images.zag, com.google.android.gms.common.images.ImageManager$ImageReceiver>] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.HashMap, java.util.Map<android.net.Uri, com.google.android.gms.common.images.ImageManager$ImageReceiver>] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.HashMap, java.util.Map<com.google.android.gms.common.images.zag, com.google.android.gms.common.images.ImageManager$ImageReceiver>] */
    @Override // java.lang.Runnable
    public final void run() {
        Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) this.b.e.get(this.a);
        if (imageReceiver != null) {
            this.b.e.remove(this.a);
            zag zagVar = this.a;
            Asserts.checkMainThread("ImageReceiver.removeImageRequest() must be called in the main thread");
            imageReceiver.b.remove(zagVar);
        }
        zag zagVar2 = this.a;
        d14 d14Var = zagVar2.a;
        Uri uri = d14Var.a;
        if (uri == null) {
            zagVar2.b(this.b.a, true);
            return;
        }
        Long l = (Long) this.b.g.get(uri);
        if (l != null) {
            if (SystemClock.elapsedRealtime() - l.longValue() < 3600000) {
                this.a.b(this.b.a, true);
                return;
            }
            this.b.g.remove(d14Var.a);
        }
        this.a.a(null, false, true, false);
        ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) this.b.f.get(d14Var.a);
        if (imageReceiver2 == null) {
            imageReceiver2 = this.b.new ImageReceiver(d14Var.a);
            this.b.f.put(d14Var.a, imageReceiver2);
        }
        zag zagVar3 = this.a;
        Asserts.checkMainThread("ImageReceiver.addImageRequest() must be called in the main thread");
        imageReceiver2.b.add(zagVar3);
        zag zagVar4 = this.a;
        if (!(zagVar4 instanceof zaf)) {
            this.b.e.put(zagVar4, imageReceiver2);
        }
        Object obj = ImageManager.h;
        synchronized (ImageManager.h) {
            if (!ImageManager.i.contains(d14Var.a)) {
                ImageManager.i.add(d14Var.a);
                imageReceiver2.a();
            }
        }
    }
}
