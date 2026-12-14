package com.amplifyframework.core.model;

import androidx.core.util.ObjectsCompat;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.asn1.GMSSPrivateKey$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes18.dex */
public final class ModelIndex {
    private final List<String> indexFieldNames;
    private final String indexName;

    public static final class Builder {
        private List<String> indexFieldNames;
        private String indexName;

        public ModelIndex build() {
            return new ModelIndex(this.indexName, this.indexFieldNames, 0);
        }

        public Builder indexFieldNames(List<String> list) {
            this.indexFieldNames = list;
            return this;
        }

        public Builder indexName(String str) {
            this.indexName = str;
            return this;
        }
    }

    private ModelIndex(String str, List<String> list) {
        this.indexName = str;
        this.indexFieldNames = list;
    }

    public /* synthetic */ ModelIndex(String str, List list, int i2) {
        this(str, list);
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ModelIndex.class != obj.getClass()) {
            return false;
        }
        ModelIndex modelIndex = (ModelIndex) obj;
        if (ObjectsCompat.equals(this.indexName, modelIndex.indexName)) {
            return ObjectsCompat.equals(this.indexFieldNames, modelIndex.indexFieldNames);
        }
        return false;
    }

    public List<String> getIndexFieldNames() {
        return this.indexFieldNames;
    }

    public String getIndexName() {
        return this.indexName;
    }

    public int hashCode() {
        String str = this.indexName;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.indexFieldNames;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ModelIndex{indexName='");
        sb.append(this.indexName);
        sb.append("', indexFieldNames=");
        return GMSSPrivateKey$$ExternalSyntheticOutline0.m(sb, this.indexFieldNames, AbstractJsonLexerKt.END_OBJ);
    }
}
