package com.amazon.minerva.identifiers.schemaid.attribute.attributes;

/* JADX INFO: loaded from: classes26.dex */
public enum AttributeEnumV2 implements IAttributeEnum {
    ALLOW_DSN_INFO(0, 0),
    ALLOW_CUSTOMER_INFO(1, 1),
    ALLOW_CHILD_PROFILE(4, 4),
    DEPRECATED_EXEMPT_FROM_3P_OPT_OUT(5, 5),
    USE_SUBJECT_TO_3P_OPT_OUT(6, 6),
    SUBJECT_TO_3P_OPT_OUT(7, 7),
    METRIC_BUSINESS_TYPE(8, 10),
    UPLOAD_PRIORITY(16, 19),
    STORAGE_PRIORITY(20, 23),
    SCHEMA_REVISION(24, 31);

    private int endIndex;
    private int startIndex;

    AttributeEnumV2(int i2, int i3) {
        this.startIndex = i2;
        this.endIndex = i3;
    }

    public int getEndIndex() {
        return this.endIndex;
    }

    public int getStartIndex() {
        return this.startIndex;
    }
}
