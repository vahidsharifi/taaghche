package com.google.firebase.perf.network;

import com.google.firebase.perf.impl.NetworkRequestMetricBuilder;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class InstrHttpInputStream extends InputStream {
    private final NetworkRequestMetricBuilder mBuilder;
    private final InputStream mInputStream;
    private long mTimeToResponseInitiated;
    private final Timer mTimer;
    private long mBytesRead = -1;
    private long mTimeToResponseLastRead = -1;

    public InstrHttpInputStream(InputStream inputStream, NetworkRequestMetricBuilder networkRequestMetricBuilder, Timer timer) {
        this.mTimer = timer;
        this.mInputStream = inputStream;
        this.mBuilder = networkRequestMetricBuilder;
        this.mTimeToResponseInitiated = networkRequestMetricBuilder.getTimeToResponseInitiatedMicros();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.mInputStream.available();
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long durationMicros = this.mTimer.getDurationMicros();
        if (this.mTimeToResponseLastRead == -1) {
            this.mTimeToResponseLastRead = durationMicros;
        }
        try {
            this.mInputStream.close();
            long j = this.mBytesRead;
            if (j != -1) {
                this.mBuilder.setResponsePayloadBytes(j);
            }
            long j2 = this.mTimeToResponseInitiated;
            if (j2 != -1) {
                this.mBuilder.setTimeToResponseInitiatedMicros(j2);
            }
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimeToResponseLastRead);
            this.mBuilder.build();
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.mInputStream.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.mInputStream.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i = this.mInputStream.read();
            long durationMicros = this.mTimer.getDurationMicros();
            if (this.mTimeToResponseInitiated == -1) {
                this.mTimeToResponseInitiated = durationMicros;
            }
            if (i == -1 && this.mTimeToResponseLastRead == -1) {
                this.mTimeToResponseLastRead = durationMicros;
                this.mBuilder.setTimeToResponseCompletedMicros(durationMicros);
                this.mBuilder.build();
            } else {
                long j = this.mBytesRead + 1;
                this.mBytesRead = j;
                this.mBuilder.setResponsePayloadBytes(j);
            }
            return i;
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.mInputStream.reset();
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            long jSkip = this.mInputStream.skip(j);
            long durationMicros = this.mTimer.getDurationMicros();
            if (this.mTimeToResponseInitiated == -1) {
                this.mTimeToResponseInitiated = durationMicros;
            }
            if (jSkip == -1 && this.mTimeToResponseLastRead == -1) {
                this.mTimeToResponseLastRead = durationMicros;
                this.mBuilder.setTimeToResponseCompletedMicros(durationMicros);
            } else {
                long j2 = this.mBytesRead + jSkip;
                this.mBytesRead = j2;
                this.mBuilder.setResponsePayloadBytes(j2);
            }
            return jSkip;
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int i3 = this.mInputStream.read(bArr, i, i2);
            long durationMicros = this.mTimer.getDurationMicros();
            if (this.mTimeToResponseInitiated == -1) {
                this.mTimeToResponseInitiated = durationMicros;
            }
            if (i3 == -1 && this.mTimeToResponseLastRead == -1) {
                this.mTimeToResponseLastRead = durationMicros;
                this.mBuilder.setTimeToResponseCompletedMicros(durationMicros);
                this.mBuilder.build();
            } else {
                long j = this.mBytesRead + ((long) i3);
                this.mBytesRead = j;
                this.mBuilder.setResponsePayloadBytes(j);
            }
            return i3;
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i = this.mInputStream.read(bArr);
            long durationMicros = this.mTimer.getDurationMicros();
            if (this.mTimeToResponseInitiated == -1) {
                this.mTimeToResponseInitiated = durationMicros;
            }
            if (i == -1 && this.mTimeToResponseLastRead == -1) {
                this.mTimeToResponseLastRead = durationMicros;
                this.mBuilder.setTimeToResponseCompletedMicros(durationMicros);
                this.mBuilder.build();
            } else {
                long j = this.mBytesRead + ((long) i);
                this.mBytesRead = j;
                this.mBuilder.setResponsePayloadBytes(j);
            }
            return i;
        } catch (IOException e) {
            this.mBuilder.setTimeToResponseCompletedMicros(this.mTimer.getDurationMicros());
            NetworkRequestMetricBuilderUtil.logError(this.mBuilder);
            throw e;
        }
    }
}
