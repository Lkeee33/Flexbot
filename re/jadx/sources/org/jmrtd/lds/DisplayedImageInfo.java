package org.jmrtd.lds;

import a.F$$ExternalSyntheticOutline3;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import net.sf.scuba.tlv.TLVInputStream;
import net.sf.scuba.tlv.TLVOutputStream;
import net.sf.scuba.tlv.TLVUtil;

/* JADX INFO: loaded from: classes21.dex */
public class DisplayedImageInfo extends AbstractImageInfo {
    public static final int DISPLAYED_PORTRAIT_TAG = 24384;
    public static final int DISPLAYED_SIGNATURE_OR_MARK_TAG = 24387;
    private static final long serialVersionUID = 3801320585294302721L;
    private int displayedImageTag;

    public DisplayedImageInfo(int i2, byte[] bArr) {
        super(i2, getMimeTypeFromType(i2));
        this.displayedImageTag = getDisplayedImageTagFromType(i2);
        setImageBytes(bArr);
    }

    public DisplayedImageInfo(InputStream inputStream) throws IOException {
        readObject(inputStream);
    }

    private static int getDisplayedImageTagFromType(int i2) {
        if (i2 == 0) {
            return DISPLAYED_PORTRAIT_TAG;
        }
        if (i2 == 1) {
            return DISPLAYED_SIGNATURE_OR_MARK_TAG;
        }
        throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Unknown type: ")));
    }

    private static String getMimeTypeFromType(int i2) {
        if (i2 == 0 || i2 == 1) {
            return "image/jpeg";
        }
        if (i2 == 2) {
            return ImageInfo.WSQ_MIME_TYPE;
        }
        throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Unknown type: ")));
    }

    private static int getTypeFromDisplayedImageTag(int i2) {
        if (i2 == 24384) {
            return 0;
        }
        if (i2 == 24387) {
            return 1;
        }
        throw new NumberFormatException(F$$ExternalSyntheticOutline3.m(i2, new StringBuilder("Unknown tag: ")));
    }

    @Override // org.jmrtd.lds.AbstractImageInfo
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return super.equals(obj) && getClass() == obj.getClass() && this.displayedImageTag == ((DisplayedImageInfo) obj).displayedImageTag;
    }

    public int getDisplayedImageTag() {
        return this.displayedImageTag;
    }

    @Override // org.jmrtd.lds.ImageInfo
    public long getRecordLength() {
        int imageLength = getImageLength();
        return ((long) TLVUtil.getTagLength(getDisplayedImageTagFromType(getType()))) + ((long) TLVUtil.getLengthLength(imageLength)) + ((long) imageLength);
    }

    @Override // org.jmrtd.lds.AbstractImageInfo
    public int hashCode() {
        return (super.hashCode() * 31) + this.displayedImageTag;
    }

    @Override // org.jmrtd.lds.AbstractImageInfo
    public void readObject(InputStream inputStream) throws IOException {
        TLVInputStream tLVInputStream = inputStream instanceof TLVInputStream ? (TLVInputStream) inputStream : new TLVInputStream(inputStream);
        int tag = tLVInputStream.readTag();
        this.displayedImageTag = tag;
        if (tag != 24384 && tag != 24387) {
            throw new IllegalArgumentException(F$$ExternalSyntheticOutline3.m(this.displayedImageTag, new StringBuilder("Expected tag 0x5F40 or 0x5F43, found ")));
        }
        int typeFromDisplayedImageTag = getTypeFromDisplayedImageTag(tag);
        setType(typeFromDisplayedImageTag);
        setMimeType(getMimeTypeFromType(typeFromDisplayedImageTag));
        readImage(tLVInputStream, tLVInputStream.readLength());
    }

    @Override // org.jmrtd.lds.AbstractImageInfo
    public void writeObject(OutputStream outputStream) throws IOException {
        TLVOutputStream tLVOutputStream = outputStream instanceof TLVOutputStream ? (TLVOutputStream) outputStream : new TLVOutputStream(outputStream);
        tLVOutputStream.writeTag(getDisplayedImageTagFromType(getType()));
        writeImage(tLVOutputStream);
        tLVOutputStream.writeValueEnd();
    }
}
