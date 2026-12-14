package org.bouncycastle.asn1.x509;

import com.google.crypto.tink.mac.HmacProtoSerialization$$ExternalSyntheticLambda2;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.internal.asn1.misc.MiscObjectIdentifiers;
import org.jmrtd.lds.SignedDataUtil;

/* JADX INFO: loaded from: classes20.dex */
public interface X509ObjectIdentifiers {
    public static final ASN1ObjectIdentifier attributeType;
    public static final ASN1ObjectIdentifier commonName;
    public static final ASN1ObjectIdentifier countryName;
    public static final ASN1ObjectIdentifier crlAccessMethod;
    public static final ASN1ObjectIdentifier id_PasswordBasedMac;
    public static final ASN1ObjectIdentifier id_SHA1;
    public static final ASN1ObjectIdentifier id_ad;
    public static final ASN1ObjectIdentifier id_ad_caIssuers;
    public static final ASN1ObjectIdentifier id_ad_ocsp;
    public static final ASN1ObjectIdentifier id_alg_noSignature;
    public static final ASN1ObjectIdentifier id_at_name;
    public static final ASN1ObjectIdentifier id_at_organizationIdentifier;
    public static final ASN1ObjectIdentifier id_at_telephoneNumber;
    public static final ASN1ObjectIdentifier id_ce;
    public static final ASN1ObjectIdentifier id_ea_rsa;
    public static final ASN1ObjectIdentifier id_ecdsa_with_shake128;
    public static final ASN1ObjectIdentifier id_ecdsa_with_shake256;
    public static final ASN1ObjectIdentifier id_pda;
    public static final ASN1ObjectIdentifier id_pe;
    public static final ASN1ObjectIdentifier id_pkix;
    public static final ASN1ObjectIdentifier id_rsassa_pss_shake128;
    public static final ASN1ObjectIdentifier id_rsassa_pss_shake256;
    public static final ASN1ObjectIdentifier localityName;
    public static final ASN1ObjectIdentifier ocspAccessMethod;
    public static final ASN1ObjectIdentifier organization;
    public static final ASN1ObjectIdentifier organizationalUnitName;
    public static final ASN1ObjectIdentifier pkix_algorithms;
    public static final ASN1ObjectIdentifier ripemd160;
    public static final ASN1ObjectIdentifier ripemd160WithRSAEncryption;
    public static final ASN1ObjectIdentifier stateOrProvinceName;

    static {
        ASN1ObjectIdentifier aSN1ObjectIdentifierM = HmacProtoSerialization$$ExternalSyntheticLambda2.m("2.5.4");
        attributeType = aSN1ObjectIdentifierM;
        commonName = aSN1ObjectIdentifierM.branch("3").intern();
        countryName = aSN1ObjectIdentifierM.branch("6").intern();
        localityName = aSN1ObjectIdentifierM.branch("7").intern();
        stateOrProvinceName = aSN1ObjectIdentifierM.branch("8").intern();
        organization = aSN1ObjectIdentifierM.branch("10").intern();
        organizationalUnitName = aSN1ObjectIdentifierM.branch("11").intern();
        id_at_telephoneNumber = aSN1ObjectIdentifierM.branch("20").intern();
        id_at_name = aSN1ObjectIdentifierM.branch("41").intern();
        id_at_organizationIdentifier = aSN1ObjectIdentifierM.branch("97").intern();
        id_SHA1 = HmacProtoSerialization$$ExternalSyntheticLambda2.m(SignedDataUtil.IEEE_P1363_SHA1_OID);
        ripemd160 = HmacProtoSerialization$$ExternalSyntheticLambda2.m("1.3.36.3.2.1");
        ripemd160WithRSAEncryption = HmacProtoSerialization$$ExternalSyntheticLambda2.m("1.3.36.3.3.1.2");
        id_ea_rsa = HmacProtoSerialization$$ExternalSyntheticLambda2.m("2.5.8.1.1");
        ASN1ObjectIdentifier aSN1ObjectIdentifier = new ASN1ObjectIdentifier("1.3.6.1.5.5.7");
        id_pkix = aSN1ObjectIdentifier;
        id_pe = aSN1ObjectIdentifier.branch("1");
        ASN1ObjectIdentifier aSN1ObjectIdentifierBranch = aSN1ObjectIdentifier.branch("6");
        pkix_algorithms = aSN1ObjectIdentifierBranch;
        id_rsassa_pss_shake128 = aSN1ObjectIdentifierBranch.branch("30");
        id_rsassa_pss_shake256 = aSN1ObjectIdentifierBranch.branch("31");
        id_ecdsa_with_shake128 = aSN1ObjectIdentifierBranch.branch("32");
        id_ecdsa_with_shake256 = aSN1ObjectIdentifierBranch.branch("33");
        id_alg_noSignature = aSN1ObjectIdentifierBranch.branch("2");
        id_pda = aSN1ObjectIdentifier.branch("9");
        ASN1ObjectIdentifier aSN1ObjectIdentifierBranch2 = aSN1ObjectIdentifier.branch("48");
        id_ad = aSN1ObjectIdentifierBranch2;
        ASN1ObjectIdentifier aSN1ObjectIdentifierIntern = aSN1ObjectIdentifierBranch2.branch("2").intern();
        id_ad_caIssuers = aSN1ObjectIdentifierIntern;
        ASN1ObjectIdentifier aSN1ObjectIdentifierIntern2 = aSN1ObjectIdentifierBranch2.branch("1").intern();
        id_ad_ocsp = aSN1ObjectIdentifierIntern2;
        ocspAccessMethod = aSN1ObjectIdentifierIntern2;
        crlAccessMethod = aSN1ObjectIdentifierIntern;
        id_ce = new ASN1ObjectIdentifier("2.5.29");
        id_PasswordBasedMac = MiscObjectIdentifiers.entrust.branch("66.13");
    }
}
