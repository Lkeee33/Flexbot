package org.jmrtd.lds.iso39794;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.bouncycastle.asn1.ASN1Encodable;
import org.jmrtd.ASN1Util;

/* JADX INFO: loaded from: classes21.dex */
public class DateTimeBlock extends Block {
    private static final long serialVersionUID = 2053705457048769663L;
    private int day;
    private int hour;
    private int millisecond;
    private int minute;
    private int month;
    private int second;
    private int year;

    public DateTimeBlock(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.year = i2;
        this.month = i3;
        this.day = i4;
        this.hour = i5;
        this.minute = i6;
        this.second = i7;
        this.millisecond = i8;
    }

    public DateTimeBlock(ASN1Encodable aSN1Encodable) {
        Map<Integer, ASN1Encodable> mapDecodeTaggedObjects = ASN1Util.decodeTaggedObjects(aSN1Encodable);
        this.year = ASN1Util.decodeInt(mapDecodeTaggedObjects.get(0));
        this.month = mapDecodeTaggedObjects.containsKey(1) ? ASN1Util.decodeInt(mapDecodeTaggedObjects.get(1)) : -1;
        this.day = mapDecodeTaggedObjects.containsKey(2) ? ASN1Util.decodeInt(mapDecodeTaggedObjects.get(2)) : -1;
        this.hour = mapDecodeTaggedObjects.containsKey(3) ? ASN1Util.decodeInt(mapDecodeTaggedObjects.get(3)) : -1;
        this.minute = mapDecodeTaggedObjects.containsKey(4) ? ASN1Util.decodeInt(mapDecodeTaggedObjects.get(4)) : -1;
        this.second = mapDecodeTaggedObjects.containsKey(5) ? ASN1Util.decodeInt(mapDecodeTaggedObjects.get(5)) : -1;
        this.millisecond = mapDecodeTaggedObjects.containsKey(6) ? ASN1Util.decodeInt(mapDecodeTaggedObjects.get(6)) : -1;
    }

    @Override // org.jmrtd.lds.iso39794.Block, org.jmrtd.lds.iso39794.FaceImageLandmarkCoordinates
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DateTimeBlock dateTimeBlock = (DateTimeBlock) obj;
        return this.year == dateTimeBlock.year && this.month == dateTimeBlock.month && this.day == dateTimeBlock.day && this.hour == dateTimeBlock.hour && this.minute == dateTimeBlock.minute && this.second == dateTimeBlock.second && this.millisecond == dateTimeBlock.millisecond;
    }

    @Override // org.jmrtd.lds.iso39794.Block
    public ASN1Encodable getASN1Object() {
        HashMap map = new HashMap();
        map.put(0, ASN1Util.encodeInt(this.year));
        if (this.month >= 0) {
            map.put(1, ASN1Util.encodeInt(this.month));
        }
        if (this.day >= 0) {
            map.put(2, ASN1Util.encodeInt(this.day));
        }
        if (this.hour >= 0) {
            map.put(3, ASN1Util.encodeInt(this.hour));
        }
        if (this.minute >= 0) {
            map.put(4, ASN1Util.encodeInt(this.minute));
        }
        if (this.second >= 0) {
            map.put(5, ASN1Util.encodeInt(this.second));
        }
        if (this.millisecond >= 0) {
            map.put(6, ASN1Util.encodeInt(this.millisecond));
        }
        return ASN1Util.encodeTaggedObjects(map);
    }

    public int getDay() {
        return this.day;
    }

    @Override // org.jmrtd.lds.iso39794.Block
    public /* bridge */ /* synthetic */ byte[] getEncoded() {
        return super.getEncoded();
    }

    public int getHour() {
        return this.hour;
    }

    public int getMillisecond() {
        return this.millisecond;
    }

    public int getMinute() {
        return this.minute;
    }

    public int getMonth() {
        return this.month;
    }

    public int getSecond() {
        return this.second;
    }

    public int getYear() {
        return this.year;
    }

    @Override // org.jmrtd.lds.iso39794.Block, org.jmrtd.lds.iso39794.FaceImageLandmarkCoordinates
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.day), Integer.valueOf(this.hour), Integer.valueOf(this.millisecond), Integer.valueOf(this.minute), Integer.valueOf(this.month), Integer.valueOf(this.second), Integer.valueOf(this.year));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DateTimeBlock [year: ");
        sb.append(this.year);
        sb.append(", month: ");
        sb.append(this.month);
        sb.append(", day: ");
        sb.append(this.day);
        sb.append(", hour: ");
        sb.append(this.hour);
        sb.append(", minute: ");
        sb.append(this.minute);
        sb.append(", second: ");
        sb.append(this.second);
        sb.append(", millisecond: ");
        return ExifInterface$$ExternalSyntheticOutline0.m("]", this.millisecond, sb);
    }
}
