package com.amazon.minerva.identifiers.schemaid;

import com.amazon.minerva.identifiers.schemaid.attribute.attributes.VersionedAttributes;
import com.amazon.minerva.identifiers.schemaid.attribute.parser.Version2AttributesParser;
import java.util.Objects;

/* JADX INFO: loaded from: classes26.dex */
public class SchemaId {
    private static final int FORMAT_VERSION_2 = 2;
    private static final String METRIC_SCHEMA_ID_DELIMITER = "/";
    private Integer formatVersion;
    private String identifier;
    private VersionedAttributes versionedAttributes;

    public SchemaId(String str) {
        Objects.requireNonNull(str, "Metric Schema ID cannot be empty.");
        String[] strArrSplitMetricSchemaId = splitMetricSchemaId(str);
        String str2 = strArrSplitMetricSchemaId[0];
        int i2 = Integer.parseInt(strArrSplitMetricSchemaId[1]);
        initialize(str2, i2, parseControlBits(i2, strArrSplitMetricSchemaId[2]));
    }

    public SchemaId(String str, int i2, VersionedAttributes versionedAttributes) {
        initialize(str, i2, versionedAttributes);
    }

    public static String getControlBits(int i2, VersionedAttributes versionedAttributes) {
        if (i2 == 2) {
            return Version2AttributesParser.getAttributesHexString(versionedAttributes);
        }
        throw new UnsupportedOperationException("Format version is not supported.");
    }

    private static String getMetricSchemaId(String str, int i2, VersionedAttributes versionedAttributes) {
        return str + "/" + i2 + "/" + getControlBits(i2, versionedAttributes);
    }

    private void initialize(String str, int i2, VersionedAttributes versionedAttributes) {
        this.identifier = str;
        this.formatVersion = Integer.valueOf(i2);
        this.versionedAttributes = versionedAttributes;
    }

    public static VersionedAttributes parseControlBits(int i2, String str) {
        Objects.requireNonNull(str, "ControlBits can not be null");
        if (i2 == 2) {
            return Version2AttributesParser.parseAttributes(str);
        }
        throw new UnsupportedOperationException("Format version is not supported.");
    }

    private static String[] splitMetricSchemaId(String str) {
        Objects.requireNonNull(str, "Metric Schema ID cannot be empty.");
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length == 3) {
            return strArrSplit;
        }
        throw new IllegalArgumentException("SchemaId string should have a format of luid/version/controlBits.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SchemaId schemaId = (SchemaId) obj;
            if (Objects.equals(this.identifier, schemaId.identifier) && Objects.equals(this.formatVersion, schemaId.formatVersion) && Objects.equals(getControlBits(), schemaId.getControlBits())) {
                return true;
            }
        }
        return false;
    }

    public String getControlBits() {
        return getControlBits(this.formatVersion.intValue(), this.versionedAttributes);
    }

    public Integer getFormatVersion() {
        return this.formatVersion;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public VersionedAttributes getVersionedAttributes() {
        return this.versionedAttributes;
    }

    public int hashCode() {
        return Objects.hash(this.identifier, this.formatVersion, getControlBits());
    }

    public String toString() {
        return getMetricSchemaId(this.identifier, this.formatVersion.intValue(), this.versionedAttributes);
    }
}
