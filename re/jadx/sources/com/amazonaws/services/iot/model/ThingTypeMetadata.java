package com.amazonaws.services.iot.model;

import java.io.Serializable;
import java.util.Date;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class ThingTypeMetadata implements Serializable {
    private Date creationDate;
    private Boolean deprecated;
    private Date deprecationDate;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ThingTypeMetadata)) {
            return false;
        }
        ThingTypeMetadata thingTypeMetadata = (ThingTypeMetadata) obj;
        if ((thingTypeMetadata.getDeprecated() == null) ^ (getDeprecated() == null)) {
            return false;
        }
        if (thingTypeMetadata.getDeprecated() != null && !thingTypeMetadata.getDeprecated().equals(getDeprecated())) {
            return false;
        }
        if ((thingTypeMetadata.getDeprecationDate() == null) ^ (getDeprecationDate() == null)) {
            return false;
        }
        if (thingTypeMetadata.getDeprecationDate() != null && !thingTypeMetadata.getDeprecationDate().equals(getDeprecationDate())) {
            return false;
        }
        if ((thingTypeMetadata.getCreationDate() == null) ^ (getCreationDate() == null)) {
            return false;
        }
        return thingTypeMetadata.getCreationDate() == null || thingTypeMetadata.getCreationDate().equals(getCreationDate());
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public Boolean getDeprecated() {
        return this.deprecated;
    }

    public Date getDeprecationDate() {
        return this.deprecationDate;
    }

    public int hashCode() {
        return (((((getDeprecated() == null ? 0 : getDeprecated().hashCode()) + 31) * 31) + (getDeprecationDate() == null ? 0 : getDeprecationDate().hashCode())) * 31) + (getCreationDate() != null ? getCreationDate().hashCode() : 0);
    }

    public Boolean isDeprecated() {
        return this.deprecated;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public void setDeprecated(Boolean bool) {
        this.deprecated = bool;
    }

    public void setDeprecationDate(Date date) {
        this.deprecationDate = date;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getDeprecated() != null) {
            sb.append("deprecated: " + getDeprecated() + ",");
        }
        if (getDeprecationDate() != null) {
            sb.append("deprecationDate: " + getDeprecationDate() + ",");
        }
        if (getCreationDate() != null) {
            sb.append("creationDate: " + getCreationDate());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public ThingTypeMetadata withCreationDate(Date date) {
        this.creationDate = date;
        return this;
    }

    public ThingTypeMetadata withDeprecated(Boolean bool) {
        this.deprecated = bool;
        return this;
    }

    public ThingTypeMetadata withDeprecationDate(Date date) {
        this.deprecationDate = date;
        return this;
    }
}
