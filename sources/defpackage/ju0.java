package defpackage;

import java.io.IOException;
import java.io.InputStream;
import retrofit.mime.TypedInput;

/* JADX INFO: loaded from: classes3.dex */
public final class ju0 implements TypedInput {
    public final TypedInput a;
    public final a b;

    public ju0(TypedInput typedInput) {
        this.a = typedInput;
        this.b = new a(typedInput.in());
    }

    @Override // retrofit.mime.TypedInput
    public final InputStream in() {
        return this.b;
    }

    @Override // retrofit.mime.TypedInput
    public final long length() {
        return this.a.length();
    }

    @Override // retrofit.mime.TypedInput
    public final String mimeType() {
        return this.a.mimeType();
    }

    public static class a extends InputStream {
        public final InputStream a;
        public IOException b;

        public a(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            try {
                return this.a.available();
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            try {
                this.a.close();
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }

        @Override // java.io.InputStream
        public final synchronized void mark(int i) {
            this.a.mark(i);
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return this.a.markSupported();
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            try {
                return this.a.read();
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }

        @Override // java.io.InputStream
        public final synchronized void reset() {
            try {
                this.a.reset();
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }

        @Override // java.io.InputStream
        public final long skip(long j) throws IOException {
            try {
                return this.a.skip(j);
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr) throws IOException {
            try {
                return this.a.read(bArr);
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            try {
                return this.a.read(bArr, i, i2);
            } catch (IOException e) {
                this.b = e;
                throw e;
            }
        }
    }
}
