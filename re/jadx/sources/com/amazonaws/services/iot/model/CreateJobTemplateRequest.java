package com.amazonaws.services.iot.model;

import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes18.dex */
public class CreateJobTemplateRequest extends AmazonWebServiceRequest implements Serializable {
    private AbortConfig abortConfig;
    private String description;
    private List<String> destinationPackageVersions;
    private String document;
    private String documentSource;
    private String jobArn;
    private JobExecutionsRetryConfig jobExecutionsRetryConfig;
    private JobExecutionsRolloutConfig jobExecutionsRolloutConfig;
    private String jobTemplateId;
    private List<MaintenanceWindow> maintenanceWindows;
    private PresignedUrlConfig presignedUrlConfig;
    private List<Tag> tags;
    private TimeoutConfig timeoutConfig;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateJobTemplateRequest)) {
            return false;
        }
        CreateJobTemplateRequest createJobTemplateRequest = (CreateJobTemplateRequest) obj;
        if ((createJobTemplateRequest.getJobTemplateId() == null) ^ (getJobTemplateId() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getJobTemplateId() != null && !createJobTemplateRequest.getJobTemplateId().equals(getJobTemplateId())) {
            return false;
        }
        if ((createJobTemplateRequest.getJobArn() == null) ^ (getJobArn() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getJobArn() != null && !createJobTemplateRequest.getJobArn().equals(getJobArn())) {
            return false;
        }
        if ((createJobTemplateRequest.getDocumentSource() == null) ^ (getDocumentSource() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getDocumentSource() != null && !createJobTemplateRequest.getDocumentSource().equals(getDocumentSource())) {
            return false;
        }
        if ((createJobTemplateRequest.getDocument() == null) ^ (getDocument() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getDocument() != null && !createJobTemplateRequest.getDocument().equals(getDocument())) {
            return false;
        }
        if ((createJobTemplateRequest.getDescription() == null) ^ (getDescription() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getDescription() != null && !createJobTemplateRequest.getDescription().equals(getDescription())) {
            return false;
        }
        if ((createJobTemplateRequest.getPresignedUrlConfig() == null) ^ (getPresignedUrlConfig() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getPresignedUrlConfig() != null && !createJobTemplateRequest.getPresignedUrlConfig().equals(getPresignedUrlConfig())) {
            return false;
        }
        if ((createJobTemplateRequest.getJobExecutionsRolloutConfig() == null) ^ (getJobExecutionsRolloutConfig() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getJobExecutionsRolloutConfig() != null && !createJobTemplateRequest.getJobExecutionsRolloutConfig().equals(getJobExecutionsRolloutConfig())) {
            return false;
        }
        if ((createJobTemplateRequest.getAbortConfig() == null) ^ (getAbortConfig() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getAbortConfig() != null && !createJobTemplateRequest.getAbortConfig().equals(getAbortConfig())) {
            return false;
        }
        if ((createJobTemplateRequest.getTimeoutConfig() == null) ^ (getTimeoutConfig() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getTimeoutConfig() != null && !createJobTemplateRequest.getTimeoutConfig().equals(getTimeoutConfig())) {
            return false;
        }
        if ((createJobTemplateRequest.getTags() == null) ^ (getTags() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getTags() != null && !createJobTemplateRequest.getTags().equals(getTags())) {
            return false;
        }
        if ((createJobTemplateRequest.getJobExecutionsRetryConfig() == null) ^ (getJobExecutionsRetryConfig() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getJobExecutionsRetryConfig() != null && !createJobTemplateRequest.getJobExecutionsRetryConfig().equals(getJobExecutionsRetryConfig())) {
            return false;
        }
        if ((createJobTemplateRequest.getMaintenanceWindows() == null) ^ (getMaintenanceWindows() == null)) {
            return false;
        }
        if (createJobTemplateRequest.getMaintenanceWindows() != null && !createJobTemplateRequest.getMaintenanceWindows().equals(getMaintenanceWindows())) {
            return false;
        }
        if ((createJobTemplateRequest.getDestinationPackageVersions() == null) ^ (getDestinationPackageVersions() == null)) {
            return false;
        }
        return createJobTemplateRequest.getDestinationPackageVersions() == null || createJobTemplateRequest.getDestinationPackageVersions().equals(getDestinationPackageVersions());
    }

    public AbortConfig getAbortConfig() {
        return this.abortConfig;
    }

    public String getDescription() {
        return this.description;
    }

    public List<String> getDestinationPackageVersions() {
        return this.destinationPackageVersions;
    }

    public String getDocument() {
        return this.document;
    }

    public String getDocumentSource() {
        return this.documentSource;
    }

    public String getJobArn() {
        return this.jobArn;
    }

    public JobExecutionsRetryConfig getJobExecutionsRetryConfig() {
        return this.jobExecutionsRetryConfig;
    }

    public JobExecutionsRolloutConfig getJobExecutionsRolloutConfig() {
        return this.jobExecutionsRolloutConfig;
    }

    public String getJobTemplateId() {
        return this.jobTemplateId;
    }

    public List<MaintenanceWindow> getMaintenanceWindows() {
        return this.maintenanceWindows;
    }

    public PresignedUrlConfig getPresignedUrlConfig() {
        return this.presignedUrlConfig;
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public TimeoutConfig getTimeoutConfig() {
        return this.timeoutConfig;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((getJobTemplateId() == null ? 0 : getJobTemplateId().hashCode()) + 31) * 31) + (getJobArn() == null ? 0 : getJobArn().hashCode())) * 31) + (getDocumentSource() == null ? 0 : getDocumentSource().hashCode())) * 31) + (getDocument() == null ? 0 : getDocument().hashCode())) * 31) + (getDescription() == null ? 0 : getDescription().hashCode())) * 31) + (getPresignedUrlConfig() == null ? 0 : getPresignedUrlConfig().hashCode())) * 31) + (getJobExecutionsRolloutConfig() == null ? 0 : getJobExecutionsRolloutConfig().hashCode())) * 31) + (getAbortConfig() == null ? 0 : getAbortConfig().hashCode())) * 31) + (getTimeoutConfig() == null ? 0 : getTimeoutConfig().hashCode())) * 31) + (getTags() == null ? 0 : getTags().hashCode())) * 31) + (getJobExecutionsRetryConfig() == null ? 0 : getJobExecutionsRetryConfig().hashCode())) * 31) + (getMaintenanceWindows() == null ? 0 : getMaintenanceWindows().hashCode())) * 31) + (getDestinationPackageVersions() != null ? getDestinationPackageVersions().hashCode() : 0);
    }

    public void setAbortConfig(AbortConfig abortConfig) {
        this.abortConfig = abortConfig;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDestinationPackageVersions(Collection<String> collection) {
        if (collection == null) {
            this.destinationPackageVersions = null;
        } else {
            this.destinationPackageVersions = new ArrayList(collection);
        }
    }

    public void setDocument(String str) {
        this.document = str;
    }

    public void setDocumentSource(String str) {
        this.documentSource = str;
    }

    public void setJobArn(String str) {
        this.jobArn = str;
    }

    public void setJobExecutionsRetryConfig(JobExecutionsRetryConfig jobExecutionsRetryConfig) {
        this.jobExecutionsRetryConfig = jobExecutionsRetryConfig;
    }

    public void setJobExecutionsRolloutConfig(JobExecutionsRolloutConfig jobExecutionsRolloutConfig) {
        this.jobExecutionsRolloutConfig = jobExecutionsRolloutConfig;
    }

    public void setJobTemplateId(String str) {
        this.jobTemplateId = str;
    }

    public void setMaintenanceWindows(Collection<MaintenanceWindow> collection) {
        if (collection == null) {
            this.maintenanceWindows = null;
        } else {
            this.maintenanceWindows = new ArrayList(collection);
        }
    }

    public void setPresignedUrlConfig(PresignedUrlConfig presignedUrlConfig) {
        this.presignedUrlConfig = presignedUrlConfig;
    }

    public void setTags(Collection<Tag> collection) {
        if (collection == null) {
            this.tags = null;
        } else {
            this.tags = new ArrayList(collection);
        }
    }

    public void setTimeoutConfig(TimeoutConfig timeoutConfig) {
        this.timeoutConfig = timeoutConfig;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(VectorFormat.DEFAULT_PREFIX);
        if (getJobTemplateId() != null) {
            sb.append("jobTemplateId: " + getJobTemplateId() + ",");
        }
        if (getJobArn() != null) {
            sb.append("jobArn: " + getJobArn() + ",");
        }
        if (getDocumentSource() != null) {
            sb.append("documentSource: " + getDocumentSource() + ",");
        }
        if (getDocument() != null) {
            sb.append("document: " + getDocument() + ",");
        }
        if (getDescription() != null) {
            sb.append("description: " + getDescription() + ",");
        }
        if (getPresignedUrlConfig() != null) {
            sb.append("presignedUrlConfig: " + getPresignedUrlConfig() + ",");
        }
        if (getJobExecutionsRolloutConfig() != null) {
            sb.append("jobExecutionsRolloutConfig: " + getJobExecutionsRolloutConfig() + ",");
        }
        if (getAbortConfig() != null) {
            sb.append("abortConfig: " + getAbortConfig() + ",");
        }
        if (getTimeoutConfig() != null) {
            sb.append("timeoutConfig: " + getTimeoutConfig() + ",");
        }
        if (getTags() != null) {
            sb.append("tags: " + getTags() + ",");
        }
        if (getJobExecutionsRetryConfig() != null) {
            sb.append("jobExecutionsRetryConfig: " + getJobExecutionsRetryConfig() + ",");
        }
        if (getMaintenanceWindows() != null) {
            sb.append("maintenanceWindows: " + getMaintenanceWindows() + ",");
        }
        if (getDestinationPackageVersions() != null) {
            sb.append("destinationPackageVersions: " + getDestinationPackageVersions());
        }
        sb.append(VectorFormat.DEFAULT_SUFFIX);
        return sb.toString();
    }

    public CreateJobTemplateRequest withAbortConfig(AbortConfig abortConfig) {
        this.abortConfig = abortConfig;
        return this;
    }

    public CreateJobTemplateRequest withDescription(String str) {
        this.description = str;
        return this;
    }

    public CreateJobTemplateRequest withDestinationPackageVersions(Collection<String> collection) {
        setDestinationPackageVersions(collection);
        return this;
    }

    public CreateJobTemplateRequest withDestinationPackageVersions(String... strArr) {
        if (getDestinationPackageVersions() == null) {
            this.destinationPackageVersions = new ArrayList(strArr.length);
        }
        for (String str : strArr) {
            this.destinationPackageVersions.add(str);
        }
        return this;
    }

    public CreateJobTemplateRequest withDocument(String str) {
        this.document = str;
        return this;
    }

    public CreateJobTemplateRequest withDocumentSource(String str) {
        this.documentSource = str;
        return this;
    }

    public CreateJobTemplateRequest withJobArn(String str) {
        this.jobArn = str;
        return this;
    }

    public CreateJobTemplateRequest withJobExecutionsRetryConfig(JobExecutionsRetryConfig jobExecutionsRetryConfig) {
        this.jobExecutionsRetryConfig = jobExecutionsRetryConfig;
        return this;
    }

    public CreateJobTemplateRequest withJobExecutionsRolloutConfig(JobExecutionsRolloutConfig jobExecutionsRolloutConfig) {
        this.jobExecutionsRolloutConfig = jobExecutionsRolloutConfig;
        return this;
    }

    public CreateJobTemplateRequest withJobTemplateId(String str) {
        this.jobTemplateId = str;
        return this;
    }

    public CreateJobTemplateRequest withMaintenanceWindows(Collection<MaintenanceWindow> collection) {
        setMaintenanceWindows(collection);
        return this;
    }

    public CreateJobTemplateRequest withMaintenanceWindows(MaintenanceWindow... maintenanceWindowArr) {
        if (getMaintenanceWindows() == null) {
            this.maintenanceWindows = new ArrayList(maintenanceWindowArr.length);
        }
        for (MaintenanceWindow maintenanceWindow : maintenanceWindowArr) {
            this.maintenanceWindows.add(maintenanceWindow);
        }
        return this;
    }

    public CreateJobTemplateRequest withPresignedUrlConfig(PresignedUrlConfig presignedUrlConfig) {
        this.presignedUrlConfig = presignedUrlConfig;
        return this;
    }

    public CreateJobTemplateRequest withTags(Collection<Tag> collection) {
        setTags(collection);
        return this;
    }

    public CreateJobTemplateRequest withTags(Tag... tagArr) {
        if (getTags() == null) {
            this.tags = new ArrayList(tagArr.length);
        }
        for (Tag tag : tagArr) {
            this.tags.add(tag);
        }
        return this;
    }

    public CreateJobTemplateRequest withTimeoutConfig(TimeoutConfig timeoutConfig) {
        this.timeoutConfig = timeoutConfig;
        return this;
    }
}
