package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: android.support.v4.media.session.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0004a extends Binder implements a {
        public static final /* synthetic */ int a = 0;

        /* JADX INFO: renamed from: android.support.v4.media.session.a$a$a, reason: collision with other inner class name */
        public static class C0005a implements a {
            public IBinder a;

            public C0005a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // android.support.v4.media.session.a
            public final void M() {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.a");
                    if (!this.a.transact(2, parcelObtain, null, 1)) {
                        int i = AbstractBinderC0004a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.a
            public final void O(MediaMetadataCompat mediaMetadataCompat) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.a");
                    if (mediaMetadataCompat != null) {
                        parcelObtain.writeInt(1);
                        parcelObtain.writeBundle(mediaMetadataCompat.a);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(4, parcelObtain, null, 1)) {
                        int i = AbstractBinderC0004a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }

            @Override // android.support.v4.media.session.a
            public final void n0(PlaybackStateCompat playbackStateCompat) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.a");
                    if (playbackStateCompat != null) {
                        parcelObtain.writeInt(1);
                        playbackStateCompat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.a.transact(3, parcelObtain, null, 1)) {
                        int i = AbstractBinderC0004a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.a
            public final void p0(ParcelableVolumeInfo parcelableVolumeInfo) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.a");
                    parcelObtain.writeInt(1);
                    parcelableVolumeInfo.writeToParcel(parcelObtain, 0);
                    if (!this.a.transact(8, parcelObtain, null, 1)) {
                        int i = AbstractBinderC0004a.a;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public AbstractBinderC0004a() {
            attachInterface(this, "android.support.v4.media.session.a");
        }

        public static a q0(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.a");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0005a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.a");
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                    }
                    ((MediaControllerCompat.a.b) this).b.get();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    M();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    ((MediaControllerCompat.a.b) this).n0(parcel.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    O(parcel.readInt() != 0 ? MediaMetadataCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR);
                    d0();
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    if (parcel.readInt() != 0) {
                    }
                    o();
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    if (parcel.readInt() != 0) {
                    }
                    E();
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    p0(parcel.readInt() != 0 ? ParcelableVolumeInfo.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    parcel.readInt();
                    ((MediaControllerCompat.a.b) this).b.get();
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    parcel.readInt();
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    parcel.readInt();
                    ((MediaControllerCompat.a.b) this).b.get();
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    parcel.readInt();
                    ((MediaControllerCompat.a.b) this).b.get();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.a");
                    ((MediaControllerCompat.a.b) this).b.get();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void E();

    void M();

    void O(MediaMetadataCompat mediaMetadataCompat);

    void d0();

    void n0(PlaybackStateCompat playbackStateCompat);

    void o();

    void p0(ParcelableVolumeInfo parcelableVolumeInfo);
}
