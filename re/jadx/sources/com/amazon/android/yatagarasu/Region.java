package com.amazon.android.yatagarasu;

import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class Region extends BaseConfigurationScope {
    private final Set<String> countries;
    private final Map<String, Endpoint> endpointMap;
    private final String name;

    public Region(OverridableConf overridableConf, String str) {
        this(overridableConf, str, null, null);
    }

    public Region(OverridableConf overridableConf, String str, Set<String> set, Map<String, Endpoint> map) {
        super(overridableConf);
        this.name = str;
        this.countries = set == null ? new HashSet<>() : set;
        this.endpointMap = map == null ? new HashMap<>() : map;
    }

    public Region(String str) {
        this(null, str);
    }

    public Region(String str, Set<String> set, Map<String, Endpoint> map) {
        this(null, str, set, map);
    }

    public void addCountry(String str) {
        if (str == null) {
            return;
        }
        this.countries.add(str);
    }

    public void addEndpoint(Endpoint endpoint) {
        this.endpointMap.put(endpoint.getName(), endpoint);
    }

    public boolean endpointDefined(String str) {
        return str != null && this.endpointMap.containsKey(str);
    }

    public Set<String> getCountries() {
        return new HashSet(this.countries);
    }

    public Endpoint getEndpoint(String str) {
        if (str == null) {
            return null;
        }
        return this.endpointMap.get(str);
    }

    public Set<Endpoint> getEndpoints() {
        return ImmutableSet.copyOf((Collection) this.endpointMap.values());
    }

    public String getName() {
        return this.name;
    }

    public boolean includesCountry(String str) {
        return str != null && this.countries.contains(str);
    }
}
