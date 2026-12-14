package com.amazon.texmexconfig.models;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public class Treatment {
    private String name = "";
    private Map<String, String> variables = new HashMap();

    public String getName() {
        return this.name;
    }

    public Map<String, String> getVariables() {
        return this.variables;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setVariables(Map<String, String> map) {
        this.variables = map;
    }
}
