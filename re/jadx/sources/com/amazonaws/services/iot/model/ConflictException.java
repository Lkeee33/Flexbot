package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonServiceException;

/* JADX INFO: loaded from: classes18.dex */
public class ConflictException extends AmazonServiceException {
    private static final long serialVersionUID = 1;
    private String resourceId;

    public ConflictException(String str) {
        super(str);
    }

    public String getResourceId() {
        return this.resourceId;
    }

    public void setResourceId(String str) {
        this.resourceId = str;
    }
}
