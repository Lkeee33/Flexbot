package com.amazon.switchyard.logging;

import com.amazonaws.regions.Regions;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes18.dex */
public class LogDeviceInfo {
    private final String buildNumber;
    private final String deviceId;
    private final String firehoseStreamName;
    private final String identityPool;
    private final Regions region;
    private final String s3BucketName;

    public static class Builder {
        private String buildNumber;
        private String deviceId;
        private String firehoseStreamName;
        private String identityPool;
        private Regions region;
        private String s3BucketName;

        public LogDeviceInfo build() {
            return new LogDeviceInfo(this, 0);
        }

        public Builder withBuildNumber(String str) {
            this.buildNumber = (String) Preconditions.checkNotNull(str, "buildNumber");
            return this;
        }

        public Builder withDeviceId(String str) {
            this.deviceId = (String) Preconditions.checkNotNull(str, "deviceId");
            return this;
        }

        public Builder withFirehoseStreamName(String str) {
            this.firehoseStreamName = (String) Preconditions.checkNotNull(str, "firehoseStreamName");
            return this;
        }

        public Builder withIdentityPoolId(String str) {
            this.identityPool = (String) Preconditions.checkNotNull(str, "identityPool");
            return this;
        }

        public Builder withRegion(Regions regions) {
            this.region = (Regions) Preconditions.checkNotNull(regions, "region");
            return this;
        }

        public Builder withS3BucketName(String str) {
            this.s3BucketName = (String) Preconditions.checkNotNull(str, "s3BucketName");
            return this;
        }
    }

    private LogDeviceInfo(Builder builder) {
        this.buildNumber = builder.buildNumber;
        this.deviceId = builder.deviceId;
        this.identityPool = builder.identityPool;
        this.s3BucketName = builder.s3BucketName;
        this.firehoseStreamName = builder.firehoseStreamName;
        this.region = builder.region;
    }

    public /* synthetic */ LogDeviceInfo(Builder builder, int i2) {
        this(builder);
    }

    public String getBuildNumber() {
        return this.buildNumber;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getFirehoseStreamName() {
        return this.firehoseStreamName;
    }

    public String getIdentityPool() {
        return this.identityPool;
    }

    public Regions getRegion() {
        return this.region;
    }

    public String getS3BucketName() {
        return this.s3BucketName;
    }
}
