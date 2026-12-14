package com.google.crypto.tink.monitoring;

import a.C0742g$$ExternalSyntheticOutline0;
import com.google.crypto.tink.KeyStatus;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class MonitoringKeysetInfo {
    public final MonitoringAnnotations annotations;
    public final List<Entry> entries;
    public final Integer primaryKeyId;

    public static final class Builder {
        public ArrayList<Entry> builderEntries = new ArrayList<>();
        public MonitoringAnnotations builderAnnotations = MonitoringAnnotations.EMPTY;
        public Integer builderPrimaryKeyId = null;

        public final MonitoringKeysetInfo build() throws GeneralSecurityException {
            if (this.builderEntries == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.builderPrimaryKeyId;
            if (num != null) {
                int iIntValue = num.intValue();
                Iterator<Entry> it = this.builderEntries.iterator();
                while (it.hasNext()) {
                    if (it.next().keyId == iIntValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            MonitoringKeysetInfo monitoringKeysetInfo = new MonitoringKeysetInfo(this.builderAnnotations, Collections.unmodifiableList(this.builderEntries), this.builderPrimaryKeyId);
            this.builderEntries = null;
            return monitoringKeysetInfo;
        }
    }

    public static final class Entry {
        public final int keyId;
        public final String keyPrefix;
        public final String keyType;
        public final KeyStatus status;

        public Entry(KeyStatus keyStatus, int i2, String str, String str2) {
            this.status = keyStatus;
            this.keyId = i2;
            this.keyType = str;
            this.keyPrefix = str2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.status == entry.status && this.keyId == entry.keyId && this.keyType.equals(entry.keyType) && this.keyPrefix.equals(entry.keyPrefix);
        }

        public final int hashCode() {
            return Objects.hash(this.status, Integer.valueOf(this.keyId), this.keyType, this.keyPrefix);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(status=");
            sb.append(this.status);
            sb.append(", keyId=");
            sb.append(this.keyId);
            sb.append(", keyType='");
            return C0742g$$ExternalSyntheticOutline0.m(sb, this.keyType, "', keyPrefix='", this.keyPrefix, "')");
        }
    }

    public MonitoringKeysetInfo(MonitoringAnnotations monitoringAnnotations, List list, Integer num) {
        this.annotations = monitoringAnnotations;
        this.entries = list;
        this.primaryKeyId = num;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MonitoringKeysetInfo)) {
            return false;
        }
        MonitoringKeysetInfo monitoringKeysetInfo = (MonitoringKeysetInfo) obj;
        return this.annotations.equals(monitoringKeysetInfo.annotations) && this.entries.equals(monitoringKeysetInfo.entries) && Objects.equals(this.primaryKeyId, monitoringKeysetInfo.primaryKeyId);
    }

    public final int hashCode() {
        return Objects.hash(this.annotations, this.entries);
    }

    public final String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.annotations, this.entries, this.primaryKeyId);
    }
}
