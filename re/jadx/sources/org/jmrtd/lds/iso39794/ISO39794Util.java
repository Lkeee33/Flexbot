package org.jmrtd.lds.iso39794;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;
import org.jmrtd.ASN1Util;

/* JADX INFO: loaded from: classes21.dex */
class ISO39794Util {
    private ISO39794Util() {
    }

    public static Integer decodeCodeFromChoiceExtensionBlockFallback(ASN1Encodable aSN1Encodable) {
        Map<Integer, ASN1Encodable> mapDecodeTaggedObjects = ASN1Util.decodeTaggedObjects(aSN1Encodable);
        if (mapDecodeTaggedObjects.containsKey(0)) {
            return Integer.valueOf(ASN1Util.decodeInt(mapDecodeTaggedObjects.get(0)));
        }
        if (mapDecodeTaggedObjects.containsKey(1)) {
            return Integer.valueOf(ASN1Util.decodeInt(ASN1Util.decodeTaggedObjects(mapDecodeTaggedObjects.get(1)).get(0)));
        }
        return null;
    }

    public static int decodeScoreOrError(ASN1Encodable aSN1Encodable) {
        Map<Integer, ASN1Encodable> mapDecodeTaggedObjects = ASN1Util.decodeTaggedObjects(aSN1Encodable);
        if (mapDecodeTaggedObjects.containsKey(0)) {
            return ASN1Util.decodeInt(mapDecodeTaggedObjects.get(0));
        }
        return -1;
    }

    public static ASN1Encodable encodeBlocks(List<? extends Block> list) {
        ASN1Encodable[] aSN1EncodableArr = new ASN1Encodable[list.size()];
        Iterator<? extends Block> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            aSN1EncodableArr[i2] = it.next().getASN1Object();
            i2++;
        }
        return new DERSequence(aSN1EncodableArr);
    }

    public static ASN1Encodable encodeCodeAsChoiceExtensionBlockFallback(int i2) {
        return new DERTaggedObject(0, ASN1Util.encodeInt(i2));
    }

    public static ASN1Encodable encodeScoreOrError(int i2) {
        HashMap map = new HashMap();
        if (i2 >= 0) {
            map.put(0, ASN1Util.encodeInt(i2));
        }
        return ASN1Util.encodeTaggedObjects(map);
    }
}
