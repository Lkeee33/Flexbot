package com.amazonaws.mobileconnectors.remoteconfiguration.internal;

import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;

/* JADX INFO: loaded from: classes18.dex */
public class Arn {
    private final String account;
    private final String id;
    private final String region;
    private final String type;
    private final String vendor;

    public Arn(String str, String str2, String str3, String str4, String str5) {
        this.vendor = str;
        this.region = str2;
        this.account = str3;
        this.type = str4;
        this.id = str5;
    }

    public static Arn fromArn(String str) {
        String[] strArrSplit = str.split(":", 6);
        if (strArrSplit.length != 6) {
            throw new IllegalArgumentException("Invalid ARN");
        }
        String[] strArrSplit2 = strArrSplit[5].split("[:/]", 2);
        return new Arn(strArrSplit[2], strArrSplit[3], strArrSplit[4], strArrSplit2[0], strArrSplit2[1]);
    }

    public String getAccount() {
        return this.account;
    }

    public String getId() {
        return this.id;
    }

    public String getRegion() {
        return this.region;
    }

    public String getType() {
        return this.type;
    }

    public String getVendor() {
        return this.vendor;
    }

    public String toArn() {
        String str = this.vendor;
        String str2 = this.region;
        String str3 = this.account;
        String str4 = this.type;
        String str5 = this.id;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("arn:aws:", str, ":", str2, ":");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ":", str4, ":");
        sbM.append(str5);
        return sbM.toString();
    }
}
