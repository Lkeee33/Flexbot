package com.amazonaws.services.logs.model;

import androidx.core.os.Profiling$$ExternalSyntheticApiModelOutline1;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListTagsLogGroupResult implements Serializable {
    private Map<String, String> tags;

    public ListTagsLogGroupResult addtagsEntry(String str, String str2) {
        if (this.tags == null) {
            this.tags = new HashMap();
        }
        if (this.tags.containsKey(str)) {
            throw new IllegalArgumentException(Profiling$$ExternalSyntheticApiModelOutline1.m(new StringBuilder("Duplicated keys ("), str, ") are provided."));
        }
        this.tags.put(str, str2);
        return this;
    }

    public ListTagsLogGroupResult cleartagsEntries() {
        this.tags = null;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListTagsLogGroupResult)) {
            return false;
        }
        ListTagsLogGroupResult listTagsLogGroupResult = (ListTagsLogGroupResult) obj;
        if ((listTagsLogGroupResult.getTags() == null) ^ (getTags() == null)) {
            return false;
        }
        return listTagsLogGroupResult.getTags() == null || listTagsLogGroupResult.getTags().equals(getTags());
    }

    public Map<String, String> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return 31 + (getTags() == null ? 0 : getTags().hashCode());
    }

    public void setTags(Map<String, String> map) {
        this.tags = map;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTags() != null) {
            sb.append("tags: " + getTags());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListTagsLogGroupResult withTags(Map<String, String> map) {
        this.tags = map;
        return this;
    }
}
