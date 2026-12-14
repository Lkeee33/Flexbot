package com.amazonaws.auth.policy.resources;

import com.amazon.coral.annotation.generator.ModelValidation;
import com.amazonaws.auth.policy.Resource;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;

/* JADX INFO: loaded from: classes18.dex */
public class S3ObjectResource extends Resource {
    public S3ObjectResource(String str, String str2) {
        this(ModelValidation.AwsCompliance, str, str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public S3ObjectResource(String str, String str2, String str3) {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("arn:", str, ":s3:::", str2, "/");
        sbM.append(str3);
        super(sbM.toString());
    }
}
