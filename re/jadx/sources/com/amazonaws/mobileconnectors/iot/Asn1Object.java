package com.amazonaws.mobileconnectors.iot;

import java.io.IOException;
import java.math.BigInteger;
import org.apache.commons.codec.CharEncoding;

/* JADX INFO: loaded from: classes18.dex */
class Asn1Object {
    private static final byte LOWER_5_BITS = 31;
    private final int length;
    private final int tag;
    private final int type;
    private final byte[] value;

    public Asn1Object(int i2, int i3, byte[] bArr) {
        this.tag = i2;
        this.type = i2 & 31;
        this.length = i3;
        this.value = bArr;
    }

    public BigInteger getInteger() throws IOException {
        if (this.type == 2) {
            return new BigInteger(this.value);
        }
        throw new IOException("Invalid DER: object is not integer");
    }

    public int getLength() {
        return this.length;
    }

    public DerParser getParser() throws IOException {
        if (isConstructed()) {
            return new DerParser(this.value);
        }
        throw new IOException("Invalid DER: can't parse primitive entity");
    }

    public String getString() throws IOException {
        String str;
        int i2 = this.type;
        if (i2 == 12) {
            str = "UTF-8";
        } else if (i2 != 30) {
            if (i2 != 18 && i2 != 19 && i2 != 21 && i2 != 22) {
                switch (i2) {
                    case 25:
                    case 26:
                    case 27:
                        break;
                    case 28:
                        throw new IOException("Invalid DER: can't handle UCS-4 string");
                    default:
                        throw new IOException("Invalid DER: object is not a string");
                }
            }
            str = "ISO-8859-1";
        } else {
            str = CharEncoding.UTF_16BE;
        }
        return new String(this.value, str);
    }

    public int getType() {
        return this.type;
    }

    public byte[] getValue() {
        return this.value;
    }

    public boolean isConstructed() {
        return (this.tag & 32) == 32;
    }
}
