package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListTargetsForSecurityProfileResult implements Serializable {
    private String nextToken;
    private List<SecurityProfileTarget> securityProfileTargets;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListTargetsForSecurityProfileResult)) {
            return false;
        }
        ListTargetsForSecurityProfileResult listTargetsForSecurityProfileResult = (ListTargetsForSecurityProfileResult) obj;
        if ((listTargetsForSecurityProfileResult.getSecurityProfileTargets() == null) ^ (getSecurityProfileTargets() == null)) {
            return false;
        }
        if (listTargetsForSecurityProfileResult.getSecurityProfileTargets() != null && !listTargetsForSecurityProfileResult.getSecurityProfileTargets().equals(getSecurityProfileTargets())) {
            return false;
        }
        if ((listTargetsForSecurityProfileResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listTargetsForSecurityProfileResult.getNextToken() == null || listTargetsForSecurityProfileResult.getNextToken().equals(getNextToken());
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public List<SecurityProfileTarget> getSecurityProfileTargets() {
        return this.securityProfileTargets;
    }

    public int hashCode() {
        return (((getSecurityProfileTargets() == null ? 0 : getSecurityProfileTargets().hashCode()) + 31) * 31) + (getNextToken() != null ? getNextToken().hashCode() : 0);
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public void setSecurityProfileTargets(Collection<SecurityProfileTarget> collection) {
        if (collection == null) {
            this.securityProfileTargets = null;
        } else {
            this.securityProfileTargets = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getSecurityProfileTargets() != null) {
            sb.append("securityProfileTargets: " + getSecurityProfileTargets() + ",");
        }
        if (getNextToken() != null) {
            sb.append("nextToken: " + getNextToken());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListTargetsForSecurityProfileResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public ListTargetsForSecurityProfileResult withSecurityProfileTargets(Collection<SecurityProfileTarget> collection) {
        setSecurityProfileTargets(collection);
        return this;
    }

    public ListTargetsForSecurityProfileResult withSecurityProfileTargets(SecurityProfileTarget... securityProfileTargetArr) {
        if (getSecurityProfileTargets() == null) {
            this.securityProfileTargets = new ArrayList(securityProfileTargetArr.length);
        }
        for (SecurityProfileTarget securityProfileTarget : securityProfileTargetArr) {
            this.securityProfileTargets.add(securityProfileTarget);
        }
        return this;
    }
}
