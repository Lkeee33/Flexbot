package com.amazonaws.services.iot.model;

import java.io.Serializable;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class PutItemInput implements Serializable {
    private String tableName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PutItemInput)) {
            return false;
        }
        PutItemInput putItemInput = (PutItemInput) obj;
        if ((putItemInput.getTableName() == null) ^ (getTableName() == null)) {
            return false;
        }
        return putItemInput.getTableName() == null || putItemInput.getTableName().equals(getTableName());
    }

    public String getTableName() {
        return this.tableName;
    }

    public int hashCode() {
        return 31 + (getTableName() == null ? 0 : getTableName().hashCode());
    }

    public void setTableName(String str) {
        this.tableName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getTableName() != null) {
            sb.append("tableName: " + getTableName());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public PutItemInput withTableName(String str) {
        this.tableName = str;
        return this;
    }
}
