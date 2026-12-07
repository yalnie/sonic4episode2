package com.loopj.android.http;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class Base64OutputStream extends FilterOutputStream {
    private static final byte[] EMPTY = new byte[0];
    private int bpos;
    private byte[] buffer;
    private final Base64.Coder coder;
    private final int flags;

    public Base64OutputStream(OutputStream outputStream, int r3) {
        this(outputStream, r3, true);
    }

    public Base64OutputStream(OutputStream outputStream, int r3, boolean z) {
        super(outputStream);
        this.buffer = null;
        this.bpos = 0;
        this.flags = r3;
        if (z) {
            this.coder = new Base64.Encoder(r3, null);
        } else {
            this.coder = new Base64.Decoder(r3, null);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int r4) throws IOException {
        if (this.buffer == null) {
            this.buffer = new byte[1024];
        }
        int r0 = this.bpos;
        byte[] bArr = this.buffer;
        if (r0 >= bArr.length) {
            internalWrite(bArr, 0, r0, false);
            this.bpos = 0;
        }
        byte[] bArr2 = this.buffer;
        int r1 = this.bpos;
        this.bpos = r1 + 1;
        bArr2[r1] = (byte) r4;
    }

    private void flushBuffer() throws IOException {
        int r0 = this.bpos;
        if (r0 > 0) {
            internalWrite(this.buffer, 0, r0, false);
            this.bpos = 0;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int r3, int r4) throws IOException {
        if (r4 <= 0) {
            return;
        }
        flushBuffer();
        internalWrite(bArr, r3, r4, false);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flushBuffer();
            internalWrite(EMPTY, 0, 0, true);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        try {
            if ((this.flags & 16) == 0) {
                this.out.close();
            } else {
                this.out.flush();
            }
        } catch (IOException e2) {
            if (e != null) {
                e = e2;
            }
        }
        if (e != null) {
            throw e;
        }
    }

    private void internalWrite(byte[] bArr, int r5, int r6, boolean z) throws IOException {
        Base64.Coder coder = this.coder;
        coder.output = embiggen(coder.output, this.coder.maxOutputSize(r6));
        if (!this.coder.process(bArr, r5, r6, z)) {
            throw new Base64DataException("bad base-64");
        }
        this.out.write(this.coder.output, 0, this.coder.op);
    }

    private byte[] embiggen(byte[] bArr, int r3) {
        return (bArr == null || bArr.length < r3) ? new byte[r3] : bArr;
    }
}
