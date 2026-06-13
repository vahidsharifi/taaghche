package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.facebook.c;
import com.facebook.h;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class ge {
    public static ge f;
    public String a;
    public String b;
    public String c;
    public boolean d;
    public long e;

    public static final class a implements IInterface {
        public IBinder a;

        public a(IBinder iBinder) {
            this.a = iBinder;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.a;
        }

        public final String q0() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public final boolean r0() {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    public static final class b implements ServiceConnection {
        public AtomicBoolean a = new AtomicBoolean(false);
        public final BlockingQueue<IBinder> b = new LinkedBlockingDeque();

        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.concurrent.BlockingQueue<android.os.IBinder>, java.util.concurrent.LinkedBlockingDeque] */
        public final IBinder a() {
            if (this.a.compareAndSet(true, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            return (IBinder) this.b.take();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.BlockingQueue<android.os.IBinder>, java.util.concurrent.LinkedBlockingDeque] */
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.b.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static ge a(ge geVar) {
        geVar.e = System.currentTimeMillis();
        f = geVar;
        return geVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b A[Catch: Exception -> 0x0094, TRY_LEAVE, TryCatch #5 {Exception -> 0x0094, blocks: (B:3:0x000b, B:4:0x0013, B:9:0x0020, B:11:0x002c, B:18:0x003b, B:19:0x0043, B:24:0x004e, B:27:0x0059, B:31:0x0076), top: B:114:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed A[Catch: all -> 0x01b9, Exception -> 0x01bb, TryCatch #9 {Exception -> 0x01bb, all -> 0x01b9, blocks: (B:49:0x00e3, B:51:0x00ed, B:53:0x00f1, B:56:0x0102, B:58:0x0122, B:60:0x012a, B:67:0x0144, B:69:0x014a, B:72:0x0156, B:74:0x015a, B:76:0x015e, B:62:0x0133, B:64:0x013b, B:95:0x01b1, B:96:0x01b8), top: B:111:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014a A[Catch: all -> 0x01b9, Exception -> 0x01bb, TryCatch #9 {Exception -> 0x01bb, all -> 0x01b9, blocks: (B:49:0x00e3, B:51:0x00ed, B:53:0x00f1, B:56:0x0102, B:58:0x0122, B:60:0x012a, B:67:0x0144, B:69:0x014a, B:72:0x0156, B:74:0x015a, B:76:0x015e, B:62:0x0133, B:64:0x013b, B:95:0x01b1, B:96:0x01b8), top: B:111:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0156 A[Catch: all -> 0x01b9, Exception -> 0x01bb, TryCatch #9 {Exception -> 0x01bb, all -> 0x01b9, blocks: (B:49:0x00e3, B:51:0x00ed, B:53:0x00f1, B:56:0x0102, B:58:0x0122, B:60:0x012a, B:67:0x0144, B:69:0x014a, B:72:0x0156, B:74:0x015a, B:76:0x015e, B:62:0x0133, B:64:0x013b, B:95:0x01b1, B:96:0x01b8), top: B:111:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015a A[Catch: all -> 0x01b9, Exception -> 0x01bb, TryCatch #9 {Exception -> 0x01bb, all -> 0x01b9, blocks: (B:49:0x00e3, B:51:0x00ed, B:53:0x00f1, B:56:0x0102, B:58:0x0122, B:60:0x012a, B:67:0x0144, B:69:0x014a, B:72:0x0156, B:74:0x015a, B:76:0x015e, B:62:0x0133, B:64:0x013b, B:95:0x01b1, B:96:0x01b8), top: B:111:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015e A[Catch: all -> 0x01b9, Exception -> 0x01bb, TRY_LEAVE, TryCatch #9 {Exception -> 0x01bb, all -> 0x01b9, blocks: (B:49:0x00e3, B:51:0x00ed, B:53:0x00f1, B:56:0x0102, B:58:0x0122, B:60:0x012a, B:67:0x0144, B:69:0x014a, B:72:0x0156, B:74:0x015a, B:76:0x015e, B:62:0x0133, B:64:0x013b, B:95:0x01b1, B:96:0x01b8), top: B:111:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b1 A[Catch: all -> 0x01b9, Exception -> 0x01bb, TRY_ENTER, TryCatch #9 {Exception -> 0x01bb, all -> 0x01b9, blocks: (B:49:0x00e3, B:51:0x00ed, B:53:0x00f1, B:56:0x0102, B:58:0x0122, B:60:0x012a, B:67:0x0144, B:69:0x014a, B:72:0x0156, B:74:0x015a, B:76:0x015e, B:62:0x0133, B:64:0x013b, B:95:0x01b1, B:96:0x01b8), top: B:111:0x00e3 }] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v2 */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ge c(android.content.Context r17) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge.c(android.content.Context):ge");
    }

    public final String b() {
        if (!c.f()) {
            return null;
        }
        h.b();
        if (h.e.a()) {
            return this.b;
        }
        return null;
    }
}
