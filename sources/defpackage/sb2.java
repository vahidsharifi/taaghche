package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class sb2 {
    public static final Logger a = Logger.getLogger(sb2.class.getName());

    public class a implements dc3 {
        public final /* synthetic */ ll3 a;
        public final /* synthetic */ OutputStream b;

        public a(ll3 ll3Var, OutputStream outputStream) {
            this.a = ll3Var;
            this.b = outputStream;
        }

        @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.b.close();
        }

        @Override // defpackage.dc3, java.io.Flushable
        public final void flush() throws IOException {
            this.b.flush();
        }

        @Override // defpackage.dc3
        public final ll3 timeout() {
            return this.a;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("sink(");
            sbA.append(this.b);
            sbA.append(")");
            return sbA.toString();
        }

        @Override // defpackage.dc3
        public final void write(fs fsVar, long j) throws IOException {
            qs3.a(fsVar.b, 0L, j);
            while (j > 0) {
                this.a.f();
                t53 t53Var = fsVar.a;
                int iMin = (int) Math.min(j, t53Var.c - t53Var.b);
                this.b.write(t53Var.a, t53Var.b, iMin);
                int i = t53Var.b + iMin;
                t53Var.b = i;
                long j2 = iMin;
                j -= j2;
                fsVar.b -= j2;
                if (i == t53Var.c) {
                    fsVar.a = t53Var.a();
                    y53.k(t53Var);
                }
            }
        }
    }

    public class b implements hd3 {
        public final /* synthetic */ ll3 a;
        public final /* synthetic */ InputStream b;

        public b(ll3 ll3Var, InputStream inputStream) {
            this.a = ll3Var;
            this.b = inputStream;
        }

        @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.b.close();
        }

        @Override // defpackage.hd3
        public final long f(fs fsVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.a.f();
                t53 t53VarK0 = fsVar.k0(1);
                int i = this.b.read(t53VarK0.a, t53VarK0.c, (int) Math.min(j, 8192 - t53VarK0.c));
                if (i == -1) {
                    return -1L;
                }
                t53VarK0.c += i;
                long j2 = i;
                fsVar.b += j2;
                return j2;
            } catch (AssertionError e) {
                if (sb2.b(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // defpackage.hd3
        public final ll3 timeout() {
            return this.a;
        }

        public final String toString() {
            StringBuilder sbA = p12.a("source(");
            sbA.append(this.b);
            sbA.append(")");
            return sbA.toString();
        }
    }

    public static dc3 a(File file) {
        if (file != null) {
            return d(new FileOutputStream(file, true), new ll3());
        }
        throw new IllegalArgumentException("file == null");
    }

    public static boolean b(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static dc3 c(File file) {
        if (file != null) {
            return d(new FileOutputStream(file), new ll3());
        }
        throw new IllegalArgumentException("file == null");
    }

    public static dc3 d(OutputStream outputStream, ll3 ll3Var) {
        if (outputStream != null) {
            return new a(ll3Var, outputStream);
        }
        throw new IllegalArgumentException("out == null");
    }

    public static dc3 e(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        tb2 tb2Var = new tb2(socket);
        return new sd(tb2Var, d(socket.getOutputStream(), tb2Var));
    }

    public static hd3 f(File file) {
        if (file != null) {
            return g(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static hd3 g(InputStream inputStream) {
        return h(inputStream, new ll3());
    }

    public static hd3 h(InputStream inputStream, ll3 ll3Var) {
        if (inputStream != null) {
            return new b(ll3Var, inputStream);
        }
        throw new IllegalArgumentException("in == null");
    }

    public static hd3 i(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        tb2 tb2Var = new tb2(socket);
        return new td(tb2Var, h(socket.getInputStream(), tb2Var));
    }
}
