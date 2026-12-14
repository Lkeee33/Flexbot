package com.amazon.texmexconfig.models;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public class ConfigData {
    private Map<String, String> data = new HashMap();
    private Map<String, Treatment> treatments = new HashMap();

    public Map<String, String> getData() {
        return this.data;
    }

    public Map<String, Treatment> getTreatments() {
        return this.treatments;
    }

    public void setData(Map<String, String> map) {
        this.data = map;
    }

    public void setTreatments(Map<String, Treatment> map) {
        this.treatments = map;
    }
}
