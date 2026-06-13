package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import androidx.versionedparcelable.VersionedParcel;
import com.google.android.exoplayer2.C;
import defpackage.ad0;
import defpackage.p12;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class a extends VersionedParcel {
    public static final Charset j = Charset.forName(C.UTF16_NAME);
    public final DataInputStream a;
    public final DataOutputStream b;
    public DataInputStream c;
    public DataOutputStream d;
    public b e;
    public boolean f;
    public int g;
    public int h;
    public int i;

    public static class b {
        public final ByteArrayOutputStream a;
        public final DataOutputStream b;
        public final int c;
        public final DataOutputStream d;

        public b(int i, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.a = byteArrayOutputStream;
            this.b = new DataOutputStream(byteArrayOutputStream);
            this.c = i;
            this.d = dataOutputStream;
        }
    }

    public a(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    public final void a(Object obj) {
        if (obj == null) {
            writeInt(0);
            return;
        }
        if (obj instanceof Bundle) {
            writeInt(1);
            writeBundle((Bundle) obj);
            return;
        }
        if (obj instanceof String) {
            writeInt(3);
            writeString((String) obj);
            return;
        }
        if (obj instanceof String[]) {
            writeInt(4);
            writeArray((String[]) obj);
            return;
        }
        if (obj instanceof Boolean) {
            writeInt(5);
            writeBoolean(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof boolean[]) {
            writeInt(6);
            writeBooleanArray((boolean[]) obj);
            return;
        }
        if (obj instanceof Double) {
            writeInt(7);
            writeDouble(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof double[]) {
            writeInt(8);
            writeDoubleArray((double[]) obj);
            return;
        }
        if (obj instanceof Integer) {
            writeInt(9);
            writeInt(((Integer) obj).intValue());
            return;
        }
        if (obj instanceof int[]) {
            writeInt(10);
            writeIntArray((int[]) obj);
            return;
        }
        if (obj instanceof Long) {
            writeInt(11);
            writeLong(((Long) obj).longValue());
            return;
        }
        if (obj instanceof long[]) {
            writeInt(12);
            writeLongArray((long[]) obj);
        } else if (obj instanceof Float) {
            writeInt(13);
            writeFloat(((Float) obj).floatValue());
        } else if (obj instanceof float[]) {
            writeInt(14);
            writeFloatArray((float[]) obj);
        } else {
            StringBuilder sbA = p12.a("Unsupported type ");
            sbA.append(obj.getClass());
            throw new IllegalArgumentException(sbA.toString());
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void closeField() {
        b bVar = this.e;
        if (bVar != null) {
            try {
                if (bVar.a.size() != 0) {
                    b bVar2 = this.e;
                    bVar2.b.flush();
                    int size = bVar2.a.size();
                    bVar2.d.writeInt((bVar2.c << 16) | (size >= 65535 ? 65535 : size));
                    if (size >= 65535) {
                        bVar2.d.writeInt(size);
                    }
                    bVar2.a.writeTo(bVar2.d);
                }
                this.e = null;
            } catch (IOException e) {
                throw new VersionedParcel.ParcelException(e);
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final VersionedParcel createSubParcel() {
        return new a(this.c, this.d, this.mReadCache, this.mWriteCache, this.mParcelizerCache);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean isStream() {
        return true;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean readBoolean() {
        try {
            return this.c.readBoolean();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final Bundle readBundle() {
        int i = readInt();
        if (i < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i2 = 0; i2 < i; i2++) {
            String string = readString();
            int i3 = readInt();
            switch (i3) {
                case 0:
                    bundle.putParcelable(string, null);
                    break;
                case 1:
                    bundle.putBundle(string, readBundle());
                    break;
                case 2:
                    bundle.putBundle(string, readBundle());
                    break;
                case 3:
                    bundle.putString(string, readString());
                    break;
                case 4:
                    bundle.putStringArray(string, (String[]) readArray(new String[0]));
                    break;
                case 5:
                    bundle.putBoolean(string, readBoolean());
                    break;
                case 6:
                    bundle.putBooleanArray(string, readBooleanArray());
                    break;
                case 7:
                    bundle.putDouble(string, readDouble());
                    break;
                case 8:
                    bundle.putDoubleArray(string, readDoubleArray());
                    break;
                case 9:
                    bundle.putInt(string, readInt());
                    break;
                case 10:
                    bundle.putIntArray(string, readIntArray());
                    break;
                case 11:
                    bundle.putLong(string, readLong());
                    break;
                case 12:
                    bundle.putLongArray(string, readLongArray());
                    break;
                case 13:
                    bundle.putFloat(string, readFloat());
                    break;
                case 14:
                    bundle.putFloatArray(string, readFloatArray());
                    break;
                default:
                    throw new RuntimeException(ad0.d("Unknown type ", i3));
            }
        }
        return bundle;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final byte[] readByteArray() {
        try {
            int i = this.c.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.c.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final CharSequence readCharSequence() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final double readDouble() {
        try {
            return this.c.readDouble();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean readField(int i) {
        while (true) {
            try {
                int i2 = this.h;
                if (i2 == i) {
                    return true;
                }
                if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                if (this.g < this.i) {
                    this.a.skip(r2 - r1);
                }
                this.i = -1;
                int i3 = this.a.readInt();
                this.g = 0;
                int i4 = i3 & 65535;
                if (i4 == 65535) {
                    i4 = this.a.readInt();
                }
                this.h = (i3 >> 16) & 65535;
                this.i = i4;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final float readFloat() {
        try {
            return this.c.readFloat();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final int readInt() {
        try {
            return this.c.readInt();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final long readLong() {
        try {
            return this.c.readLong();
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final <T extends Parcelable> T readParcelable() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final String readString() {
        try {
            int i = this.c.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.c.readFully(bArr);
            return new String(bArr, j);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final IBinder readStrongBinder() {
        return null;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void setOutputField(int i) {
        closeField();
        b bVar = new b(i, this.b);
        this.e = bVar;
        this.d = bVar.b;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void setSerializationFlags(boolean z, boolean z2) {
        if (!z) {
            throw new RuntimeException("Serialization of this object is not allowed");
        }
        this.f = z2;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeBoolean(boolean z) {
        try {
            this.d.writeBoolean(z);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeBundle(Bundle bundle) {
        try {
            if (bundle == null) {
                this.d.writeInt(-1);
                return;
            }
            Set<String> setKeySet = bundle.keySet();
            this.d.writeInt(setKeySet.size());
            for (String str : setKeySet) {
                writeString(str);
                a(bundle.get(str));
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeByteArray(byte[] bArr) {
        try {
            if (bArr != null) {
                this.d.writeInt(bArr.length);
                this.d.write(bArr);
            } else {
                this.d.writeInt(-1);
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeCharSequence(CharSequence charSequence) {
        if (!this.f) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeDouble(double d) {
        try {
            this.d.writeDouble(d);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeFloat(float f) {
        try {
            this.d.writeFloat(f);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeInt(int i) {
        try {
            this.d.writeInt(i);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeLong(long j2) {
        try {
            this.d.writeLong(j2);
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeParcelable(Parcelable parcelable) {
        if (!this.f) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeString(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(j);
                this.d.writeInt(bytes.length);
                this.d.write(bytes);
            } else {
                this.d.writeInt(-1);
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeStrongBinder(IBinder iBinder) {
        if (!this.f) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeStrongInterface(IInterface iInterface) {
        if (!this.f) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    public a(InputStream inputStream, OutputStream outputStream, ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.g = 0;
        this.h = -1;
        this.i = -1;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new C0050a(inputStream)) : null;
        this.a = dataInputStream;
        DataOutputStream dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : null;
        this.b = dataOutputStream;
        this.c = dataInputStream;
        this.d = dataOutputStream;
    }

    /* JADX INFO: renamed from: androidx.versionedparcelable.a$a, reason: collision with other inner class name */
    public class C0050a extends FilterInputStream {
        public C0050a(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read() throws IOException {
            a aVar = a.this;
            int i = aVar.i;
            if (i != -1 && aVar.g >= i) {
                throw new IOException();
            }
            int i2 = super.read();
            a.this.g++;
            return i2;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final long skip(long j) throws IOException {
            a aVar = a.this;
            int i = aVar.i;
            if (i != -1 && aVar.g >= i) {
                throw new IOException();
            }
            long jSkip = super.skip(j);
            if (jSkip > 0) {
                a.this.g += (int) jSkip;
            }
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            a aVar = a.this;
            int i3 = aVar.i;
            if (i3 != -1 && aVar.g >= i3) {
                throw new IOException();
            }
            int i4 = super.read(bArr, i, i2);
            if (i4 > 0) {
                a.this.g += i4;
            }
            return i4;
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void writeByteArray(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.d.writeInt(i2);
                this.d.write(bArr, i, i2);
            } else {
                this.d.writeInt(-1);
            }
        } catch (IOException e) {
            throw new VersionedParcel.ParcelException(e);
        }
    }
}
