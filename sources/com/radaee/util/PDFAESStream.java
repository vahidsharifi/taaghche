package com.radaee.util;

import com.radaee.pdf.Document;
import java.io.File;
import java.io.RandomAccessFile;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public class PDFAESStream implements Document.PDFStream {
    private static int BLOCK_DEC_SIZE = 4096 - 16;
    private static int BLOCK_ENC_SIZE = 4096;
    private int m_dec_len;
    private int m_dec_pos;
    private int m_enc_len;
    private RandomAccessFile m_file = null;
    private boolean m_writeable = false;
    private byte[] m_dec_block = null;
    private int m_dec_block_len = 0;
    private boolean m_flush = true;
    private Cipher m_dec_cipher = null;
    private Cipher m_enc_cipher = null;

    private boolean dec_block() {
        int i = this.m_dec_pos;
        int i2 = BLOCK_DEC_SIZE;
        int i3 = i / i2;
        if (i3 >= 0) {
            int i4 = BLOCK_ENC_SIZE;
            if (i3 * i4 < this.m_enc_len - 4) {
                int i5 = (i3 + 1) * i2;
                try {
                    int i6 = this.m_dec_len;
                    int i7 = i5 > i6 ? ((i6 - (i2 * i3)) + 16) & (-16) : i4;
                    this.m_file.seek(i3 * i4);
                    byte[] bArr = new byte[i7];
                    if (this.m_file.read(bArr) <= 0) {
                        this.m_dec_block = null;
                        this.m_dec_block_len = 0;
                        return false;
                    }
                    byte[] bArrDoFinal = this.m_dec_cipher.doFinal(bArr);
                    this.m_dec_block_len = bArrDoFinal.length;
                    int length = bArrDoFinal.length;
                    int i8 = BLOCK_DEC_SIZE;
                    if (length == i8) {
                        this.m_dec_block = bArrDoFinal;
                        return true;
                    }
                    byte[] bArr2 = new byte[i8];
                    this.m_dec_block = bArr2;
                    System.arraycopy(bArrDoFinal, 0, bArr2, 0, bArrDoFinal.length);
                    return true;
                } catch (Exception e) {
                    e.getMessage();
                    this.m_dec_block = null;
                    this.m_dec_block_len = 0;
                    return false;
                }
            }
        }
        this.m_dec_block = null;
        this.m_dec_block_len = 0;
        return false;
    }

    private boolean enc_block() {
        int i = this.m_dec_pos / BLOCK_DEC_SIZE;
        try {
            byte[] bArrDoFinal = this.m_enc_cipher.doFinal(this.m_dec_block, 0, this.m_dec_block_len);
            this.m_file.seek(i * BLOCK_ENC_SIZE);
            int length = bArrDoFinal.length;
            int i2 = BLOCK_ENC_SIZE;
            if (length == i2) {
                this.m_file.write(bArrDoFinal);
                return true;
            }
            byte[] bArr = new byte[i2];
            System.arraycopy(bArrDoFinal, 0, bArr, 0, bArrDoFinal.length);
            this.m_file.write(bArr);
            return true;
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public boolean ExportToFile(String str) {
        seek(0);
        try {
            File file = new File(str);
            file.deleteOnExit();
            file.createNewFile();
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
            byte[] bArr = new byte[BLOCK_ENC_SIZE];
            while (true) {
                int i = read(bArr);
                if (i <= 0) {
                    randomAccessFile.close();
                    seek(0);
                    return true;
                }
                randomAccessFile.write(bArr, 0, i);
            }
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public boolean ImportFromBuf(byte[] bArr) {
        seek(0);
        try {
            this.m_file.setLength(0L);
        } catch (Exception unused) {
        }
        this.m_enc_len = 0;
        this.m_dec_len = 0;
        this.m_dec_block = null;
        this.m_dec_block_len = 0;
        this.m_dec_pos = 0;
        this.m_flush = true;
        write(bArr);
        seek(0);
        return true;
    }

    public boolean ImportFromFile(String str) {
        seek(0);
        try {
            this.m_file.setLength(0L);
            this.m_enc_len = 0;
            this.m_dec_len = 0;
            this.m_dec_block = null;
            this.m_dec_block_len = 0;
            this.m_dec_pos = 0;
            this.m_flush = true;
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            byte[] bArr = new byte[BLOCK_ENC_SIZE];
            while (true) {
                int i = randomAccessFile.read(bArr);
                if (i <= 0) {
                    randomAccessFile.close();
                    seek(0);
                    return true;
                }
                if (i != BLOCK_ENC_SIZE) {
                    byte[] bArr2 = new byte[i];
                    System.arraycopy(bArr, 0, bArr2, 0, i);
                    write(bArr2);
                } else {
                    write(bArr);
                }
            }
        } catch (Exception e) {
            e.getMessage();
            return false;
        }
    }

    public void close() {
        if (!this.m_flush) {
            enc_block();
            this.m_flush = true;
        }
        RandomAccessFile randomAccessFile = this.m_file;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception unused) {
            }
            this.m_file = null;
        }
        this.m_enc_len = 0;
        this.m_dec_len = 0;
        this.m_dec_block = null;
        this.m_dec_block_len = 0;
        this.m_dec_pos = 0;
    }

    public void finalize() throws Throwable {
        close();
        super.finalize();
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int get_size() {
        return this.m_dec_len;
    }

    public boolean open(String str, byte[] bArr) {
        File file = new File(str);
        try {
            if (file.exists() && !file.isFile()) {
                return false;
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "rw");
            this.m_file = randomAccessFile;
            int length = (int) randomAccessFile.length();
            this.m_enc_len = length;
            if (length > 0) {
                this.m_file.seek(length - 4);
                this.m_dec_len = this.m_file.readInt();
            }
            this.m_writeable = true;
        } catch (Exception e) {
            e.getMessage();
        }
        if (!this.m_writeable) {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
                this.m_file = randomAccessFile2;
                int length2 = (int) randomAccessFile2.length();
                this.m_enc_len = length2;
                if (length2 > 0) {
                    this.m_file.seek(length2 - 4);
                    this.m_dec_len = this.m_file.readInt();
                }
                this.m_writeable = false;
            } catch (Exception e2) {
                e2.getMessage();
                return false;
            }
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15});
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.m_dec_cipher = cipher;
            cipher.init(2, secretKeySpec, ivParameterSpec);
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
            this.m_enc_cipher = cipher2;
            cipher2.init(1, secretKeySpec, ivParameterSpec);
            int i = this.m_enc_len;
            if (i == 0) {
                this.m_dec_len = 0;
            } else {
                if (i % BLOCK_ENC_SIZE != 4) {
                    try {
                        this.m_file.close();
                    } catch (Exception unused) {
                    }
                    return false;
                }
                this.m_dec_pos = 0;
                dec_block();
            }
            return true;
        } catch (Exception e3) {
            e3.getMessage();
            return false;
        }
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int read(byte[] bArr) {
        if (this.m_dec_block == null) {
            return 0;
        }
        if (!this.m_flush) {
            enc_block();
            this.m_flush = true;
        }
        int i = this.m_dec_pos;
        int i2 = i % BLOCK_DEC_SIZE;
        int length = bArr.length;
        int i3 = i + length;
        int i4 = this.m_dec_len;
        if (i3 > i4) {
            length = i4 - i;
        }
        int i5 = 0;
        while (i5 < length) {
            int i6 = this.m_dec_block_len - i2;
            int i7 = length - i5;
            if (i6 > i7) {
                i6 = i7;
            }
            System.arraycopy(this.m_dec_block, i2, bArr, i5, i6);
            int i8 = this.m_dec_pos + i6;
            this.m_dec_pos = i8;
            i5 += i6;
            if (i8 % BLOCK_DEC_SIZE == 0) {
                dec_block();
            }
            i2 = 0;
        }
        return i5;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public void seek(int i) {
        if (i < 0) {
            i = 0;
        }
        int i2 = this.m_dec_len;
        if (i > i2) {
            i = i2;
        }
        if (!this.m_flush) {
            enc_block();
            this.m_flush = true;
        }
        int i3 = this.m_dec_pos;
        int i4 = BLOCK_DEC_SIZE;
        int i5 = i3 / i4;
        int i6 = i / i4;
        this.m_dec_pos = i;
        if (i6 == i5) {
            return;
        }
        dec_block();
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int tell() {
        return this.m_dec_pos;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public int write(byte[] bArr) {
        if (!this.m_writeable) {
            return 0;
        }
        int i = this.m_dec_pos % BLOCK_DEC_SIZE;
        int length = bArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (this.m_dec_block == null) {
                this.m_dec_block = new byte[BLOCK_DEC_SIZE];
            }
            int i3 = BLOCK_DEC_SIZE - i;
            int i4 = length - i2;
            if (i3 > i4) {
                i3 = i4;
            }
            int i5 = i + i3;
            if (this.m_dec_block_len < i5) {
                this.m_dec_block_len = i5;
            }
            System.arraycopy(bArr, i2, this.m_dec_block, i, i3);
            enc_block();
            int i6 = this.m_dec_pos + i3;
            this.m_dec_pos = i6;
            i2 += i3;
            if (i6 % BLOCK_DEC_SIZE == 0) {
                dec_block();
            }
            i = 0;
        }
        int i7 = this.m_dec_pos;
        if (i7 > this.m_dec_len) {
            this.m_dec_len = i7;
            try {
                int length2 = (int) this.m_file.length();
                this.m_enc_len = length2;
                if (length2 % BLOCK_ENC_SIZE == 4) {
                    this.m_file.seek(length2 - 4);
                } else {
                    this.m_file.seek(length2);
                }
                this.m_file.writeInt(this.m_dec_len);
                this.m_enc_len = (int) this.m_file.length();
            } catch (Exception unused) {
            }
        }
        this.m_flush = this.m_dec_pos % BLOCK_DEC_SIZE != 0;
        return i2;
    }

    @Override // com.radaee.pdf.Document.PDFStream
    public boolean writeable() {
        return this.m_writeable;
    }
}
