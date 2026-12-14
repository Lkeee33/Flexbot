package com.amazonaws.auth.policy.resources;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazonaws.auth.policy.Resource;

/* JADX INFO: loaded from: classes18.dex */
public class S3BucketResource extends Resource {
    public S3BucketResource(String str) {
        super(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("arn:aws:s3:::", str));
    }
}
