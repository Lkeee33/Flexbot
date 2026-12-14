package com.amazonaws.mobileconnectors.iot;

import com.amazonaws.regions.Region;

/* JADX INFO: loaded from: classes18.dex */
class AwsIotUtils {
    private static final String TOKENIZE_ENDPOINT_PATTERN = "[\\.:]";

    public static Region getRegionFromIotEndpoint(String str) {
        for (String str2 : str.toLowerCase().split(TOKENIZE_ENDPOINT_PATTERN)) {
            Region region = Region.getRegion(str2);
            if (region != null) {
                return region;
            }
        }
        throw new IllegalArgumentException("Cannot find AWS Region code within endpoint");
    }
}
