package com.amazonaws.services.s3.model;

import a.C0742g$$ExternalSyntheticOutline0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes18.dex */
public class BucketLoggingConfiguration implements Serializable {
    private String destinationBucketName = null;
    private String logFilePrefix = null;

    public BucketLoggingConfiguration() {
    }

    public BucketLoggingConfiguration(String str, String str2) {
        setLogFilePrefix(str2);
        setDestinationBucketName(str);
    }

    public String getDestinationBucketName() {
        return this.destinationBucketName;
    }

    public String getLogFilePrefix() {
        return this.logFilePrefix;
    }

    public boolean isLoggingEnabled() {
        return (this.destinationBucketName == null || this.logFilePrefix == null) ? false : true;
    }

    public void setDestinationBucketName(String str) {
        this.destinationBucketName = str;
    }

    public void setLogFilePrefix(String str) {
        if (str == null) {
            str = "";
        }
        this.logFilePrefix = str;
    }

    public String toString() {
        String str = "LoggingConfiguration enabled=" + isLoggingEnabled();
        if (!isLoggingEnabled()) {
            return str;
        }
        StringBuilder sbM = C0742g$$ExternalSyntheticOutline0.m(str, ", destinationBucketName=");
        sbM.append(getDestinationBucketName());
        sbM.append(", logFilePrefix=");
        sbM.append(getLogFilePrefix());
        return sbM.toString();
    }
}
