package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ListCACertificatesResult implements Serializable {
    private List<CACertificate> certificates;
    private String nextMarker;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListCACertificatesResult)) {
            return false;
        }
        ListCACertificatesResult listCACertificatesResult = (ListCACertificatesResult) obj;
        if ((listCACertificatesResult.getCertificates() == null) ^ (getCertificates() == null)) {
            return false;
        }
        if (listCACertificatesResult.getCertificates() != null && !listCACertificatesResult.getCertificates().equals(getCertificates())) {
            return false;
        }
        if ((listCACertificatesResult.getNextMarker() == null) ^ (getNextMarker() == null)) {
            return false;
        }
        return listCACertificatesResult.getNextMarker() == null || listCACertificatesResult.getNextMarker().equals(getNextMarker());
    }

    public List<CACertificate> getCertificates() {
        return this.certificates;
    }

    public String getNextMarker() {
        return this.nextMarker;
    }

    public int hashCode() {
        return (((getCertificates() == null ? 0 : getCertificates().hashCode()) + 31) * 31) + (getNextMarker() != null ? getNextMarker().hashCode() : 0);
    }

    public void setCertificates(Collection<CACertificate> collection) {
        if (collection == null) {
            this.certificates = null;
        } else {
            this.certificates = new ArrayList(collection);
        }
    }

    public void setNextMarker(String str) {
        this.nextMarker = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getCertificates() != null) {
            sb.append("certificates: " + getCertificates() + ",");
        }
        if (getNextMarker() != null) {
            sb.append("nextMarker: " + getNextMarker());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ListCACertificatesResult withCertificates(Collection<CACertificate> collection) {
        setCertificates(collection);
        return this;
    }

    public ListCACertificatesResult withCertificates(CACertificate... cACertificateArr) {
        if (getCertificates() == null) {
            this.certificates = new ArrayList(cACertificateArr.length);
        }
        for (CACertificate cACertificate : cACertificateArr) {
            this.certificates.add(cACertificate);
        }
        return this;
    }

    public ListCACertificatesResult withNextMarker(String str) {
        this.nextMarker = str;
        return this;
    }
}
