package com.amazon.weblab.mobile.service;

import com.amazon.weblab.mobile.settings.Interval;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes18.dex */
class ServiceResponse {
    private static final String CACHE_CONTROL_KEY = "Cache-Control";
    private static final String CONTENT_TYPE_KEY = "Content-Type";
    private static final String JSON_CONTENT_TYPE = "application/json";
    private static final String MAX_AGE_PREFIX = "max-age";
    private Interval mCacheControl;
    private final Map<String, ServiceAssignment> mTreatments;

    public ServiceResponse(Map<String, List<String>> map) {
        Interval interval;
        try {
            interval = getCacheControlValue(map);
        } catch (IOException unused) {
            interval = new Interval(60L, TimeUnit.SECONDS);
        }
        this.mCacheControl = interval;
        this.mTreatments = new HashMap();
    }

    public ServiceResponse(Map<String, List<String>> map, String str, String str2) throws IOException {
        if (str == null) {
            throw new IOException("Service payload should only be null if using createEmptyResponse");
        }
        if (map == null) {
            throw new IOException("Headers should not be null");
        }
        List<String> list = map.get("Content-Type");
        if (list == null || list.isEmpty() || map.get("Content-Type").get(0) == null) {
            throw new IOException("Service doesn't return a content type.");
        }
        if (!map.get("Content-Type").get(0).startsWith("application/json")) {
            throw new IOException(String.format("Service returns type %s, expecting %s", map.get("Content-Type").get(0), "application/json"));
        }
        this.mCacheControl = getCacheControlValue(map);
        this.mTreatments = ServiceAssignmentJSONParser.parse(str, str2);
    }

    private Interval getCacheControlValue(Map<String, List<String>> map) throws IOException {
        List<String> list = map.get("Cache-Control");
        if (list == null || list.isEmpty() || list.get(0) == null) {
            throw new IOException("Missing cache control key");
        }
        String str = map.get("Cache-Control").get(0);
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length != 2 || !MAX_AGE_PREFIX.equals(strArrSplit[0].trim())) {
            throw new IOException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Service returns cache control ", str, ", expecting max-age=<cache_control_value>."));
        }
        try {
            return new Interval(Long.parseLong(strArrSplit[1].trim()), TimeUnit.SECONDS);
        } catch (NumberFormatException unused) {
            return new Interval(0L, TimeUnit.SECONDS);
        }
    }

    public Map<String, ServiceAssignment> getAssignments() {
        return this.mTreatments;
    }

    public Interval getTtl() {
        return this.mCacheControl;
    }
}
