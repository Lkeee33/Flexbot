package org.jmrtd.lds.iso39794;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.bouncycastle.asn1.ASN1Encodable;
import org.jmrtd.ASN1Util;

/* JADX INFO: loaded from: classes21.dex */
public class FingerImageSpatialSamplingRateBlock extends Block {
    private static final long serialVersionUID = 3134105261906116624L;
    private int samplesPerUnit;
    private UnitDimensionCode unitDimension;

    public enum UnitDimensionCode implements EncodableEnum<UnitDimensionCode> {
        INCH(0),
        CM(1);

        private int code;

        UnitDimensionCode(int i2) {
            this.code = i2;
        }

        public static UnitDimensionCode fromCode(int i2) {
            return (UnitDimensionCode) EncodableEnum.fromCode(i2, UnitDimensionCode.class);
        }

        @Override // org.jmrtd.lds.iso39794.EncodableEnum
        public int getCode() {
            return this.code;
        }
    }

    public FingerImageSpatialSamplingRateBlock(int i2, UnitDimensionCode unitDimensionCode) {
        this.samplesPerUnit = i2;
        this.unitDimension = unitDimensionCode;
    }

    public FingerImageSpatialSamplingRateBlock(ASN1Encodable aSN1Encodable) {
        Map<Integer, ASN1Encodable> mapDecodeTaggedObjects = ASN1Util.decodeTaggedObjects(aSN1Encodable);
        this.samplesPerUnit = ASN1Util.decodeInt(mapDecodeTaggedObjects.get(0));
        this.unitDimension = UnitDimensionCode.fromCode(ASN1Util.decodeInt(mapDecodeTaggedObjects.get(1)));
    }

    @Override // org.jmrtd.lds.iso39794.Block, org.jmrtd.lds.iso39794.FaceImageLandmarkCoordinates
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FingerImageSpatialSamplingRateBlock fingerImageSpatialSamplingRateBlock = (FingerImageSpatialSamplingRateBlock) obj;
        return this.samplesPerUnit == fingerImageSpatialSamplingRateBlock.samplesPerUnit && this.unitDimension == fingerImageSpatialSamplingRateBlock.unitDimension;
    }

    @Override // org.jmrtd.lds.iso39794.Block
    public ASN1Encodable getASN1Object() {
        HashMap map = new HashMap();
        map.put(0, ASN1Util.encodeInt(this.samplesPerUnit));
        map.put(1, ASN1Util.encodeInt(this.unitDimension.getCode()));
        return ASN1Util.encodeTaggedObjects(map);
    }

    @Override // org.jmrtd.lds.iso39794.Block
    public /* bridge */ /* synthetic */ byte[] getEncoded() {
        return super.getEncoded();
    }

    public int getSamplesPerUnit() {
        return this.samplesPerUnit;
    }

    public UnitDimensionCode getUnitDimension() {
        return this.unitDimension;
    }

    @Override // org.jmrtd.lds.iso39794.Block, org.jmrtd.lds.iso39794.FaceImageLandmarkCoordinates
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.samplesPerUnit), this.unitDimension);
    }

    public String toString() {
        return "FingerImageSpatialSamplingRateBlock [samplesPerUnit: " + this.samplesPerUnit + ", unitDimension: " + this.unitDimension + "]";
    }
}
