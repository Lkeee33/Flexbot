package org.jmrtd.lds;

import a.F$$ExternalSyntheticOutline3;
import a.Z$$ExternalSyntheticOutline0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jmrtd.io.SplittableInputStream;

/* JADX INFO: loaded from: classes21.dex */
public abstract class AbstractImageInfo implements ImageInfo {
    private static final Logger LOGGER = Logger.getLogger("org.jmrtd");
    private static final long serialVersionUID = 2870092217269116309L;
    private int height;
    private byte[] imageBytes;
    private int imageLength;
    private int imagePositionInInputStream;
    private String mimeType;
    private transient SplittableInputStream splittableInputStream;
    private int type;
    private int width;

    public AbstractImageInfo() {
        this(-1, 0, 0, null);
    }

    public AbstractImageInfo(int i2) {
        this(i2, 0, 0, null);
    }

    public AbstractImageInfo(int i2, int i3, int i4, InputStream inputStream, long j2, String str) throws IOException {
        this(i2, i3, i4, str);
        readImage(inputStream, j2);
    }

    private AbstractImageInfo(int i2, int i3, int i4, String str) {
        this.type = i2;
        this.mimeType = str;
        this.width = i3;
        this.height = i4;
    }

    public AbstractImageInfo(int i2, String str) {
        this(i2, 0, 0, str);
    }

    private byte[] getImageBytes() throws IOException {
        byte[] bArr = new byte[getImageLength()];
        new DataInputStream(getImageInputStream()).readFully(bArr);
        return bArr;
    }

    private static String typeToString(int i2) {
        if (i2 == -1) {
            return "Unknown";
        }
        if (i2 == 0) {
            return "Portrait";
        }
        if (i2 == 1) {
            return "Signature or usual mark";
        }
        if (i2 == 2) {
            return "Finger";
        }
        if (i2 == 3) {
            return "Iris";
        }
        throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Unknown type: ")));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c A[Catch: Exception -> 0x0030, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:8:0x0008, B:11:0x0017, B:13:0x0027, B:15:0x002b, B:23:0x003c, B:21:0x0034), top: B:29:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[RETURN] */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        try {
            if (!obj.getClass().equals(getClass())) {
                return false;
            }
            AbstractImageInfo abstractImageInfo = (AbstractImageInfo) obj;
            if (Arrays.equals(getImageBytes(), abstractImageInfo.getImageBytes())) {
                String str = this.mimeType;
                if (str == null && abstractImageInfo.mimeType == null) {
                    if (this.type == abstractImageInfo.type) {
                        return true;
                    }
                } else if (str != null && str.equals(abstractImageInfo.mimeType)) {
                    if (this.type == abstractImageInfo.type) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e2) {
            LOGGER.log(Level.WARNING, "Exception" + e2);
            return false;
        }
    }

    @Override // org.jmrtd.lds.LDSElement
    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            writeObject(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
            return null;
        }
    }

    @Override // org.jmrtd.lds.ImageInfo
    public int getHeight() {
        return this.height;
    }

    @Override // org.jmrtd.lds.ImageInfo
    public InputStream getImageInputStream() {
        SplittableInputStream splittableInputStream = this.splittableInputStream;
        if (splittableInputStream != null) {
            return splittableInputStream.getInputStream(this.imagePositionInInputStream);
        }
        if (this.imageBytes != null) {
            return new ByteArrayInputStream(this.imageBytes);
        }
        throw new IllegalStateException("Both the byte buffer and the stream are null");
    }

    @Override // org.jmrtd.lds.ImageInfo
    public int getImageLength() {
        if (this.splittableInputStream != null) {
            return this.imageLength;
        }
        byte[] bArr = this.imageBytes;
        if (bArr != null) {
            return bArr.length;
        }
        throw new IllegalStateException("Cannot get length of null");
    }

    @Override // org.jmrtd.lds.ImageInfo
    public String getMimeType() {
        return this.mimeType;
    }

    @Override // org.jmrtd.lds.ImageInfo
    public int getType() {
        return this.type;
    }

    @Override // org.jmrtd.lds.ImageInfo
    public int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i2 = (this.type * 5) - 591263623;
        String str = this.mimeType;
        return (getImageLength() * 7) + 11 + Z$$ExternalSyntheticOutline0.m$1(str == null ? 1337 : str.hashCode(), 5, 7, i2);
    }

    public void readImage(InputStream inputStream, long j2) throws IOException {
        this.splittableInputStream = null;
        this.imageBytes = new byte[(int) j2];
        new DataInputStream(inputStream).readFully(this.imageBytes);
    }

    public abstract void readObject(InputStream inputStream) throws IOException;

    public final void setHeight(int i2) {
        this.height = i2;
    }

    public final void setImageBytes(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Cannot set null image bytes");
        }
        try {
            readImage(new ByteArrayInputStream(bArr), bArr.length);
        } catch (IOException e2) {
            LOGGER.log(Level.WARNING, "Exception", (Throwable) e2);
        }
    }

    public final void setMimeType(String str) {
        this.mimeType = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setWidth(int i2) {
        this.width = i2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [type: ");
        sb.append(typeToString(this.type) + ", ");
        sb.append("size: ");
        sb.append(getImageLength());
        sb.append("]");
        return sb.toString();
    }

    public void writeImage(OutputStream outputStream) throws IOException {
        outputStream.write(getImageBytes());
    }

    public abstract void writeObject(OutputStream outputStream) throws IOException;
}
