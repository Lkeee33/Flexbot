package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class TestAuthorizationResult implements Serializable {
    private List<AuthResult> authResults;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof TestAuthorizationResult)) {
            return false;
        }
        TestAuthorizationResult testAuthorizationResult = (TestAuthorizationResult) obj;
        if ((testAuthorizationResult.getAuthResults() == null) ^ (getAuthResults() == null)) {
            return false;
        }
        return testAuthorizationResult.getAuthResults() == null || testAuthorizationResult.getAuthResults().equals(getAuthResults());
    }

    public List<AuthResult> getAuthResults() {
        return this.authResults;
    }

    public int hashCode() {
        return 31 + (getAuthResults() == null ? 0 : getAuthResults().hashCode());
    }

    public void setAuthResults(Collection<AuthResult> collection) {
        if (collection == null) {
            this.authResults = null;
        } else {
            this.authResults = new ArrayList(collection);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getAuthResults() != null) {
            sb.append("authResults: " + getAuthResults());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public TestAuthorizationResult withAuthResults(Collection<AuthResult> collection) {
        setAuthResults(collection);
        return this;
    }

    public TestAuthorizationResult withAuthResults(AuthResult... authResultArr) {
        if (getAuthResults() == null) {
            this.authResults = new ArrayList(authResultArr.length);
        }
        for (AuthResult authResult : authResultArr) {
            this.authResults.add(authResult);
        }
        return this;
    }
}
