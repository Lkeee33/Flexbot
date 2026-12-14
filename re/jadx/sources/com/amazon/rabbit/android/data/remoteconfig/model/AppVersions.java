package com.amazon.rabbit.android.data.remoteconfig.model;

import com.amazon.rabbit.android.util.CollectionUtils;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AppVersions implements Comparable<AppVersions> {
    private AppVersionComparator comparator;
    private String is;
    private List<String> within;

    public AppVersions() {
        this(null, null);
    }

    public AppVersions(List<String> list, String str) {
        this.within = list;
        this.is = str;
        this.comparator = new AppVersionComparator();
    }

    private int compareIsBlocks(String str, String str2) {
        if (str == null) {
            return str2.isEmpty() ? 1 : -1;
        }
        if (str2 == null) {
            return str.isEmpty() ? -1 : 1;
        }
        if (str.isEmpty()) {
            return -1;
        }
        if (str2.isEmpty()) {
            return 1;
        }
        return this.comparator.compare(str, str2);
    }

    private int compareWithinBlocks(AppVersions appVersions) {
        List<String> within = getWithin();
        List<String> within2 = appVersions.getWithin();
        if (!CollectionUtils.isNullOrEmpty(within) && !CollectionUtils.isNullOrEmpty(within2)) {
            return this.comparator.compare(within.get(0), within2.get(0));
        }
        if (within == null || within.isEmpty()) {
            return (within2 == null || within2.isEmpty()) ? 0 : -1;
        }
        return 1;
    }

    @Override // java.lang.Comparable
    public int compareTo(AppVersions appVersions) {
        String is = getIs();
        String is2 = appVersions.getIs();
        return (is == null && is2 == null) ? compareWithinBlocks(appVersions) : compareIsBlocks(is, is2);
    }

    public int compareToWithinPrioritized(AppVersions appVersions) {
        List<String> within = getWithin();
        List<String> within2 = appVersions.getWithin();
        if (!CollectionUtils.isNullOrEmpty(within) || !CollectionUtils.isNullOrEmpty(within2)) {
            return compareWithinBlocks(appVersions);
        }
        String is = getIs();
        String is2 = appVersions.getIs();
        if (is == null && is2 == null) {
            return 0;
        }
        return compareIsBlocks(is, is2);
    }

    public String getIs() {
        return this.is;
    }

    public List<String> getWithin() {
        return this.within;
    }
}
