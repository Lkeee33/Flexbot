package com.scandit.datacapture.barcode.internal.module.data;

import a.G$$ExternalSyntheticOutline0;
import com.scandit.datacapture.barcode.data.CompositeFlag;
import com.scandit.datacapture.barcode.data.Symbology;
import com.scandit.datacapture.core.common.buffer.EncodingRange;
import com.scandit.datacapture.core.common.geometry.Quadrilateral;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeBarcodeRecord {
    final String addOnData;
    final boolean colorInverted;
    final String compositeData;
    final CompositeFlag compositeFlag;
    final byte[] compositeRawData;
    final byte[] data;
    final ArrayList<EncodingRange> dataEncoding;
    final int frameId;
    final Integer globalId;
    final boolean gs1DataCarrier;
    final Quadrilateral location;
    final float pixelsPerComponent;
    final boolean structuredAppend;
    final int symbolCount;
    final Symbology symbology;
    final String uniqueHash;
    final String utf8String;

    public NativeBarcodeRecord(Symbology symbology, ArrayList<EncodingRange> arrayList, String str, boolean z2, CompositeFlag compositeFlag, int i2, int i3, boolean z3, byte[] bArr, String str2, String str3, byte[] bArr2, boolean z4, Quadrilateral quadrilateral, float f2, Integer num, String str4) {
        this.symbology = symbology;
        this.dataEncoding = arrayList;
        this.utf8String = str;
        this.gs1DataCarrier = z2;
        this.compositeFlag = compositeFlag;
        this.frameId = i2;
        this.symbolCount = i3;
        this.colorInverted = z3;
        this.data = bArr;
        this.addOnData = str2;
        this.compositeData = str3;
        this.compositeRawData = bArr2;
        this.structuredAppend = z4;
        this.location = quadrilateral;
        this.pixelsPerComponent = f2;
        this.globalId = num;
        this.uniqueHash = str4;
    }

    public String getAddOnData() {
        return this.addOnData;
    }

    public boolean getColorInverted() {
        return this.colorInverted;
    }

    public String getCompositeData() {
        return this.compositeData;
    }

    public CompositeFlag getCompositeFlag() {
        return this.compositeFlag;
    }

    public byte[] getCompositeRawData() {
        return this.compositeRawData;
    }

    public byte[] getData() {
        return this.data;
    }

    public ArrayList<EncodingRange> getDataEncoding() {
        return this.dataEncoding;
    }

    public int getFrameId() {
        return this.frameId;
    }

    public Integer getGlobalId() {
        return this.globalId;
    }

    public boolean getGs1DataCarrier() {
        return this.gs1DataCarrier;
    }

    public Quadrilateral getLocation() {
        return this.location;
    }

    public float getPixelsPerComponent() {
        return this.pixelsPerComponent;
    }

    public boolean getStructuredAppend() {
        return this.structuredAppend;
    }

    public int getSymbolCount() {
        return this.symbolCount;
    }

    public Symbology getSymbology() {
        return this.symbology;
    }

    public String getUniqueHash() {
        return this.uniqueHash;
    }

    public String getUtf8String() {
        return this.utf8String;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeBarcodeRecord{symbology=");
        sb.append(this.symbology);
        sb.append(",dataEncoding=");
        sb.append(this.dataEncoding);
        sb.append(",utf8String=");
        sb.append(this.utf8String);
        sb.append(",gs1DataCarrier=");
        sb.append(this.gs1DataCarrier);
        sb.append(",compositeFlag=");
        sb.append(this.compositeFlag);
        sb.append(",frameId=");
        sb.append(this.frameId);
        sb.append(",symbolCount=");
        sb.append(this.symbolCount);
        sb.append(",colorInverted=");
        sb.append(this.colorInverted);
        sb.append(",data=");
        sb.append(this.data);
        sb.append(",addOnData=");
        sb.append(this.addOnData);
        sb.append(",compositeData=");
        sb.append(this.compositeData);
        sb.append(",compositeRawData=");
        sb.append(this.compositeRawData);
        sb.append(",structuredAppend=");
        sb.append(this.structuredAppend);
        sb.append(",location=");
        sb.append(this.location);
        sb.append(",pixelsPerComponent=");
        sb.append(this.pixelsPerComponent);
        sb.append(",globalId=");
        sb.append(this.globalId);
        sb.append(",uniqueHash=");
        return G$$ExternalSyntheticOutline0.m(sb, this.uniqueHash, VectorFormat.DEFAULT_SUFFIX);
    }
}
