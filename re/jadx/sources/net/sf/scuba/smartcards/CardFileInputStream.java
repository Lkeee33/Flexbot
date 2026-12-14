package net.sf.scuba.smartcards;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes20.dex */
public class CardFileInputStream extends InputStream {
    private static final Logger LOGGER = Logger.getLogger("net.sf.scuba");
    private final byte[] buffer;
    private int bufferLength;
    private int fileLength;
    private FileSystemStructured fs;
    private int markedOffset;
    private int offsetBufferInFile;
    private int offsetInBuffer;
    private FileInfo[] path;

    public CardFileInputStream(int i2, FileSystemStructured fileSystemStructured) throws CardServiceException {
        this.fs = fileSystemStructured;
        synchronized (fileSystemStructured) {
            try {
                FileInfo[] selectedPath = fileSystemStructured.getSelectedPath();
                if (selectedPath == null || selectedPath.length < 1) {
                    throw new CardServiceException("No valid file selected, path = " + Arrays.toString(selectedPath));
                }
                FileInfo[] fileInfoArr = new FileInfo[selectedPath.length];
                this.path = fileInfoArr;
                System.arraycopy(selectedPath, 0, fileInfoArr, 0, selectedPath.length);
                this.fileLength = selectedPath[selectedPath.length - 1].getFileLength();
                this.buffer = new byte[i2];
                this.bufferLength = 0;
                this.offsetBufferInFile = 0;
                this.offsetInBuffer = 0;
                this.markedOffset = -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int fillBufferFromFile(FileInfo[] fileInfoArr, int i2, int i3) throws CardServiceException {
        synchronized (this.fs) {
            try {
                if (i3 > this.buffer.length) {
                    throw new IllegalArgumentException("length too big");
                }
                if (!Arrays.equals(this.fs.getSelectedPath(), fileInfoArr)) {
                    for (FileInfo fileInfo : fileInfoArr) {
                        this.fs.selectFile(fileInfo.getFID());
                    }
                }
                byte[] binary = this.fs.readBinary(i2, i3);
                if (binary == null) {
                    return 0;
                }
                System.arraycopy(binary, 0, this.buffer, 0, binary.length);
                return binary.length;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.bufferLength - this.offsetInBuffer;
    }

    public int getLength() {
        return this.fileLength;
    }

    public int getPostion() {
        return this.offsetBufferInFile + this.offsetInBuffer;
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        synchronized (this.fs) {
            this.markedOffset = this.offsetBufferInFile + this.offsetInBuffer;
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        synchronized (this.fs) {
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:19:0x0036 A[Catch: all -> 0x0026, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0018, B:14:0x002a, B:17:0x0034, B:19:0x0036, B:21:0x003a, B:22:0x0042, B:24:0x004a, B:29:0x0055, B:31:0x005c, B:32:0x0063, B:33:0x0064, B:34:0x006b, B:35:0x006c, B:36:0x0078, B:38:0x007a, B:39:0x0081), top: B:42:0x0003, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003a A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0012, B:8:0x0018, B:14:0x002a, B:17:0x0034, B:19:0x0036, B:21:0x003a, B:22:0x0042, B:24:0x004a, B:29:0x0055, B:31:0x005c, B:32:0x0063, B:33:0x0064, B:34:0x006b, B:35:0x006c, B:36:0x0078, B:38:0x007a, B:39:0x0081), top: B:42:0x0003, inners: #2, #4 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004a A[Catch: all -> 0x0026, Exception -> 0x0051, CardServiceException -> 0x0053, LOOP:1: B:23:0x0048->B:24:0x004a, LOOP_END, TryCatch #4 {CardServiceException -> 0x0053, Exception -> 0x0051, blocks: (B:22:0x0042, B:24:0x004a, B:29:0x0055), top: B:44:0x0042, outer: #1 }] */
    @Override // java.io.InputStream
    public int read() throws IOException {
        int i2;
        int i3;
        int i4;
        int iMin;
        int i5;
        int iFillBufferFromFile;
        synchronized (this.fs) {
            try {
                if (Arrays.equals(this.path, this.fs.getSelectedPath())) {
                    int i6 = this.offsetBufferInFile;
                    i2 = this.offsetInBuffer;
                    i3 = i6 + i2;
                    i4 = this.fileLength;
                    if (i3 >= i4) {
                        return -1;
                    }
                    if (i2 >= this.bufferLength) {
                        iMin = Math.min(this.buffer.length, i4 - i3);
                        i5 = this.offsetBufferInFile + this.bufferLength;
                        iFillBufferFromFile = 0;
                        while (iFillBufferFromFile == 0) {
                            iFillBufferFromFile = fillBufferFromFile(this.path, i5, iMin);
                        }
                        this.offsetBufferInFile = i5;
                        this.offsetInBuffer = 0;
                        this.bufferLength = iFillBufferFromFile;
                    }
                    byte[] bArr = this.buffer;
                    int i7 = this.offsetInBuffer;
                    int i8 = bArr[i7] & 255;
                    this.offsetInBuffer = i7 + 1;
                    return i8;
                }
                for (FileInfo fileInfo : this.path) {
                    this.fs.selectFile(fileInfo.getFID());
                }
                int i9 = this.offsetBufferInFile;
                i2 = this.offsetInBuffer;
                i3 = i9 + i2;
                i4 = this.fileLength;
                if (i3 >= i4) {
                    return -1;
                }
                if (i2 >= this.bufferLength) {
                    iMin = Math.min(this.buffer.length, i4 - i3);
                    try {
                        i5 = this.offsetBufferInFile + this.bufferLength;
                        iFillBufferFromFile = 0;
                        while (iFillBufferFromFile == 0) {
                            iFillBufferFromFile = fillBufferFromFile(this.path, i5, iMin);
                        }
                        this.offsetBufferInFile = i5;
                        this.offsetInBuffer = 0;
                        this.bufferLength = iFillBufferFromFile;
                    } catch (CardServiceException e2) {
                        throw new IOException("Unexpected exception", e2);
                    } catch (Exception e3) {
                        throw new IOException("Unexpected exception", e3);
                    }
                }
                byte[] bArr2 = this.buffer;
                int i10 = this.offsetInBuffer;
                int i11 = bArr2[i10] & 255;
                this.offsetInBuffer = i10 + 1;
                return i11;
            } catch (CardServiceException e4) {
                throw new IOException("Unexpected exception", e4);
            }
            throw th;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        synchronized (this.fs) {
            try {
                int i2 = this.markedOffset;
                if (i2 < 0) {
                    throw new IOException("Mark not set");
                }
                this.offsetBufferInFile = i2;
                this.offsetInBuffer = 0;
                this.bufferLength = 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.InputStream
    public long skip(long j2) {
        synchronized (this.fs) {
            try {
                int i2 = this.bufferLength;
                int i3 = this.offsetInBuffer;
                if (j2 < i2 - i3) {
                    this.offsetInBuffer = (int) (((long) i3) + j2);
                } else {
                    this.offsetBufferInFile = (int) (((long) (this.offsetBufferInFile + i3)) + j2);
                    this.offsetInBuffer = 0;
                    this.bufferLength = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return j2;
    }
}
