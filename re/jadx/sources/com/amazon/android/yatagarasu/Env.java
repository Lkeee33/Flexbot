package com.amazon.android.yatagarasu;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Env extends BaseConfigurationScope {
    private final String name;
    private final Map<String, Region> regionMap;

    public Env(OverridableConf overridableConf, String str) {
        this(overridableConf, str, null);
    }

    public Env(OverridableConf overridableConf, String str, Map<String, Region> map) {
        super(overridableConf);
        this.name = str;
        this.regionMap = map == null ? new HashMap<>() : map;
    }

    public Env(String str) {
        this((OverridableConf) null, str);
    }

    public Env(String str, Map<String, Region> map) {
        this(null, str, map);
    }

    public void addRegion(Region region) {
        if (region == null) {
            return;
        }
        this.regionMap.put(region.getName(), region);
    }

    public String getName() {
        return this.name;
    }

    public Region getRegion(String str) {
        if (str == null) {
            return null;
        }
        return this.regionMap.get(str);
    }

    public Region getRegionByCountry(String str) {
        for (Region region : this.regionMap.values()) {
            if (region.includesCountry(str)) {
                return region;
            }
        }
        return null;
    }

    public boolean includesRegion(String str) {
        return str != null && this.regionMap.containsKey(str);
    }
}
