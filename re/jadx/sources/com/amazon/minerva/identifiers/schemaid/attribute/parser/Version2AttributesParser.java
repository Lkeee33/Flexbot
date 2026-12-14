package com.amazon.minerva.identifiers.schemaid.attribute.parser;

import com.amazon.minerva.identifiers.schemaid.attribute.attributes.AttributeEnumV2;
import com.amazon.minerva.identifiers.schemaid.attribute.attributes.VersionedAttributes;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes26.dex */
public final class Version2AttributesParser extends BaseAttributesParser {
    public static String getAttributesHexString(VersionedAttributes versionedAttributes) {
        BitSet bitSetCreateEmptyBitSet = BaseAttributesParser.createEmptyBitSet();
        AttributeEnumV2 attributeEnumV2 = AttributeEnumV2.ALLOW_DSN_INFO;
        boolean zBooleanValue = versionedAttributes.getBooleanValue(attributeEnumV2).booleanValue();
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, zBooleanValue ? 1 : 0, attributeEnumV2.getStartIndex(), attributeEnumV2.getEndIndex());
        AttributeEnumV2 attributeEnumV3 = AttributeEnumV2.ALLOW_CUSTOMER_INFO;
        boolean zBooleanValue2 = versionedAttributes.getBooleanValue(attributeEnumV3).booleanValue();
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, zBooleanValue2 ? 1 : 0, attributeEnumV3.getStartIndex(), attributeEnumV3.getEndIndex());
        AttributeEnumV2 attributeEnumV4 = AttributeEnumV2.ALLOW_CHILD_PROFILE;
        boolean zBooleanValue3 = versionedAttributes.getBooleanValue(attributeEnumV4).booleanValue();
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, zBooleanValue3 ? 1 : 0, attributeEnumV4.getStartIndex(), attributeEnumV4.getEndIndex());
        AttributeEnumV2 attributeEnumV5 = AttributeEnumV2.DEPRECATED_EXEMPT_FROM_3P_OPT_OUT;
        boolean zBooleanValue4 = versionedAttributes.getBooleanValue(attributeEnumV5).booleanValue();
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, zBooleanValue4 ? 1 : 0, attributeEnumV5.getStartIndex(), attributeEnumV5.getEndIndex());
        AttributeEnumV2 attributeEnumV6 = AttributeEnumV2.USE_SUBJECT_TO_3P_OPT_OUT;
        boolean zBooleanValue5 = versionedAttributes.getBooleanValue(attributeEnumV6).booleanValue();
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, zBooleanValue5 ? 1 : 0, attributeEnumV6.getStartIndex(), attributeEnumV6.getEndIndex());
        AttributeEnumV2 attributeEnumV7 = AttributeEnumV2.SUBJECT_TO_3P_OPT_OUT;
        boolean zBooleanValue6 = versionedAttributes.getBooleanValue(attributeEnumV7).booleanValue();
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, zBooleanValue6 ? 1 : 0, attributeEnumV7.getStartIndex(), attributeEnumV7.getEndIndex());
        AttributeEnumV2 attributeEnumV8 = AttributeEnumV2.METRIC_BUSINESS_TYPE;
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, versionedAttributes.getIntegerValue(attributeEnumV8).intValue(), attributeEnumV8.getStartIndex(), attributeEnumV8.getEndIndex());
        AttributeEnumV2 attributeEnumV9 = AttributeEnumV2.UPLOAD_PRIORITY;
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, versionedAttributes.getIntegerValue(attributeEnumV9).intValue(), attributeEnumV9.getStartIndex(), attributeEnumV9.getEndIndex());
        AttributeEnumV2 attributeEnumV10 = AttributeEnumV2.STORAGE_PRIORITY;
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, versionedAttributes.getIntegerValue(attributeEnumV10).intValue(), attributeEnumV10.getStartIndex(), attributeEnumV10.getEndIndex());
        AttributeEnumV2 attributeEnumV11 = AttributeEnumV2.SCHEMA_REVISION;
        BaseAttributesParser.setBitPositionsForValue(bitSetCreateEmptyBitSet, versionedAttributes.getIntegerValue(attributeEnumV11).intValue(), attributeEnumV11.getStartIndex(), attributeEnumV11.getEndIndex());
        return BaseAttributesParser.getAttributesHexString(bitSetCreateEmptyBitSet);
    }

    public static VersionedAttributes parseAttributes(String str) {
        VersionedAttributes versionedAttributes = new VersionedAttributes();
        BitSet bitSetCreateBitSet = BaseAttributesParser.createBitSet(str);
        Objects.requireNonNull(bitSetCreateBitSet, "attrBitSet can not be null");
        AttributeEnumV2 attributeEnumV2 = AttributeEnumV2.ALLOW_DSN_INFO;
        versionedAttributes.setBooleanValue(attributeEnumV2, Boolean.valueOf(BaseAttributesParser.getBoolean(bitSetCreateBitSet, attributeEnumV2.getStartIndex())));
        AttributeEnumV2 attributeEnumV3 = AttributeEnumV2.ALLOW_CUSTOMER_INFO;
        versionedAttributes.setBooleanValue(attributeEnumV3, Boolean.valueOf(BaseAttributesParser.getBoolean(bitSetCreateBitSet, attributeEnumV3.getStartIndex())));
        AttributeEnumV2 attributeEnumV4 = AttributeEnumV2.ALLOW_CHILD_PROFILE;
        versionedAttributes.setBooleanValue(attributeEnumV4, Boolean.valueOf(BaseAttributesParser.getBoolean(bitSetCreateBitSet, attributeEnumV4.getStartIndex())));
        AttributeEnumV2 attributeEnumV5 = AttributeEnumV2.DEPRECATED_EXEMPT_FROM_3P_OPT_OUT;
        versionedAttributes.setBooleanValue(attributeEnumV5, Boolean.valueOf(BaseAttributesParser.getBoolean(bitSetCreateBitSet, attributeEnumV5.getStartIndex())));
        AttributeEnumV2 attributeEnumV6 = AttributeEnumV2.USE_SUBJECT_TO_3P_OPT_OUT;
        versionedAttributes.setBooleanValue(attributeEnumV6, Boolean.valueOf(BaseAttributesParser.getBoolean(bitSetCreateBitSet, attributeEnumV6.getStartIndex())));
        AttributeEnumV2 attributeEnumV7 = AttributeEnumV2.SUBJECT_TO_3P_OPT_OUT;
        versionedAttributes.setBooleanValue(attributeEnumV7, Boolean.valueOf(BaseAttributesParser.getBoolean(bitSetCreateBitSet, attributeEnumV7.getStartIndex())));
        AttributeEnumV2 attributeEnumV8 = AttributeEnumV2.METRIC_BUSINESS_TYPE;
        versionedAttributes.setIntegerValue(attributeEnumV8, Integer.valueOf(BaseAttributesParser.getInteger(bitSetCreateBitSet, attributeEnumV8.getStartIndex(), attributeEnumV8.getEndIndex())));
        AttributeEnumV2 attributeEnumV9 = AttributeEnumV2.UPLOAD_PRIORITY;
        versionedAttributes.setIntegerValue(attributeEnumV9, Integer.valueOf(BaseAttributesParser.getInteger(bitSetCreateBitSet, attributeEnumV9.getStartIndex(), attributeEnumV9.getEndIndex())));
        AttributeEnumV2 attributeEnumV10 = AttributeEnumV2.STORAGE_PRIORITY;
        versionedAttributes.setIntegerValue(attributeEnumV10, Integer.valueOf(BaseAttributesParser.getInteger(bitSetCreateBitSet, attributeEnumV10.getStartIndex(), attributeEnumV10.getEndIndex())));
        AttributeEnumV2 attributeEnumV11 = AttributeEnumV2.SCHEMA_REVISION;
        versionedAttributes.setIntegerValue(attributeEnumV11, Integer.valueOf(BaseAttributesParser.getInteger(bitSetCreateBitSet, attributeEnumV11.getStartIndex(), attributeEnumV11.getEndIndex())));
        return versionedAttributes;
    }
}
