package org.bouncycastle.pqc.crypto.xmss;

import androidx.media3.common.util.CodecSpecificDataUtil$$ExternalSyntheticOutline0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.util.Integers;

/* JADX INFO: loaded from: classes21.dex */
public final class XMSSMTParameters {
    private static final Map<Integer, XMSSMTParameters> paramsLookupTable;
    private final int height;
    private final int layers;
    private final XMSSOid oid;
    private final XMSSParameters xmssParams;

    static {
        HashMap map = new HashMap();
        Integer numValueOf = Integers.valueOf(1);
        ASN1ObjectIdentifier aSN1ObjectIdentifier = NISTObjectIdentifiers.id_sha256;
        map.put(numValueOf, new XMSSMTParameters(20, 2, aSN1ObjectIdentifier));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(20, 4, aSN1ObjectIdentifier, map, Integers.valueOf(2));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 2, aSN1ObjectIdentifier, map, Integers.valueOf(3));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 4, aSN1ObjectIdentifier, map, Integers.valueOf(4));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 8, aSN1ObjectIdentifier, map, Integers.valueOf(5));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 3, aSN1ObjectIdentifier, map, Integers.valueOf(6));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 6, aSN1ObjectIdentifier, map, Integers.valueOf(7));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 12, aSN1ObjectIdentifier, map, Integers.valueOf(8));
        Integer numValueOf2 = Integers.valueOf(9);
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = NISTObjectIdentifiers.id_sha512;
        map.put(numValueOf2, new XMSSMTParameters(20, 2, aSN1ObjectIdentifier2));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(20, 4, aSN1ObjectIdentifier2, map, Integers.valueOf(10));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 2, aSN1ObjectIdentifier2, map, Integers.valueOf(11));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 4, aSN1ObjectIdentifier2, map, Integers.valueOf(12));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 8, aSN1ObjectIdentifier2, map, Integers.valueOf(13));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 3, aSN1ObjectIdentifier2, map, Integers.valueOf(14));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 6, aSN1ObjectIdentifier2, map, Integers.valueOf(15));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 12, aSN1ObjectIdentifier2, map, Integers.valueOf(16));
        Integer numValueOf3 = Integers.valueOf(17);
        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = NISTObjectIdentifiers.id_shake128;
        map.put(numValueOf3, new XMSSMTParameters(20, 2, aSN1ObjectIdentifier3));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(20, 4, aSN1ObjectIdentifier3, map, Integers.valueOf(18));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 2, aSN1ObjectIdentifier3, map, Integers.valueOf(19));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 4, aSN1ObjectIdentifier3, map, Integers.valueOf(20));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 8, aSN1ObjectIdentifier3, map, Integers.valueOf(21));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 3, aSN1ObjectIdentifier3, map, Integers.valueOf(22));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 6, aSN1ObjectIdentifier3, map, Integers.valueOf(23));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 12, aSN1ObjectIdentifier3, map, Integers.valueOf(24));
        Integer numValueOf4 = Integers.valueOf(25);
        ASN1ObjectIdentifier aSN1ObjectIdentifier4 = NISTObjectIdentifiers.id_shake256;
        map.put(numValueOf4, new XMSSMTParameters(20, 2, aSN1ObjectIdentifier4));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(20, 4, aSN1ObjectIdentifier4, map, Integers.valueOf(26));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 2, aSN1ObjectIdentifier4, map, Integers.valueOf(27));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 4, aSN1ObjectIdentifier4, map, Integers.valueOf(28));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(40, 8, aSN1ObjectIdentifier4, map, Integers.valueOf(29));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 3, aSN1ObjectIdentifier4, map, Integers.valueOf(30));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 6, aSN1ObjectIdentifier4, map, Integers.valueOf(31));
        CodecSpecificDataUtil$$ExternalSyntheticOutline0.m(60, 12, aSN1ObjectIdentifier4, map, Integers.valueOf(32));
        paramsLookupTable = Collections.unmodifiableMap(map);
    }

    public XMSSMTParameters(int i2, int i3, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        this.height = i2;
        this.layers = i3;
        this.xmssParams = new XMSSParameters(xmssTreeHeight(i2, i3), aSN1ObjectIdentifier);
        this.oid = DefaultXMSSMTOid.lookup(getTreeDigest(), getTreeDigestSize(), getWinternitzParameter(), getLen(), getHeight(), i3);
    }

    public XMSSMTParameters(int i2, int i3, Digest digest) {
        this(i2, i3, DigestUtil.getDigestOID(digest.getAlgorithmName()));
    }

    public static XMSSMTParameters lookupByOID(int i2) {
        return paramsLookupTable.get(Integers.valueOf(i2));
    }

    private static int xmssTreeHeight(int i2, int i3) throws IllegalArgumentException {
        if (i2 < 2) {
            throw new IllegalArgumentException("totalHeight must be > 1");
        }
        if (i2 % i3 != 0) {
            throw new IllegalArgumentException("layers must divide totalHeight without remainder");
        }
        int i4 = i2 / i3;
        if (i4 != 1) {
            return i4;
        }
        throw new IllegalArgumentException("height / layers must be greater than 1");
    }

    public int getHeight() {
        return this.height;
    }

    public int getLayers() {
        return this.layers;
    }

    public int getLen() {
        return this.xmssParams.getLen();
    }

    public XMSSOid getOid() {
        return this.oid;
    }

    public String getTreeDigest() {
        return this.xmssParams.getTreeDigest();
    }

    public ASN1ObjectIdentifier getTreeDigestOID() {
        return this.xmssParams.getTreeDigestOID();
    }

    public int getTreeDigestSize() {
        return this.xmssParams.getTreeDigestSize();
    }

    public WOTSPlus getWOTSPlus() {
        return this.xmssParams.getWOTSPlus();
    }

    public int getWinternitzParameter() {
        return this.xmssParams.getWinternitzParameter();
    }

    public XMSSParameters getXMSSParameters() {
        return this.xmssParams;
    }
}
