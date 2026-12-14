package com.amplifyframework.storage;

import a.F$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.geostudio.models.RabbitGeoStudioLaunchContext;
import com.amplifyframework.annotations.InternalAmplifyApi;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Date;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StorageItem.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fB3\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÆ\u0003JG\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/amplifyframework/storage/StorageItem;", "", RabbitGeoStudioLaunchContext.PARAM_PATH, "", "key", MetricsConfigurationConstants.SIZE_KEY, "", "lastModified", "Ljava/util/Date;", "eTag", "pluginResults", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/Date;Ljava/lang/String;Ljava/lang/Object;)V", "(Ljava/lang/String;JLjava/util/Date;Ljava/lang/String;Ljava/lang/Object;)V", "getPath", "()Ljava/lang/String;", "getKey$annotations", "()V", "getKey", "getSize", "()J", "getLastModified", "()Ljava/util/Date;", "getETag", "getPluginResults", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class StorageItem {
    private final String eTag;
    private final String key;
    private final Date lastModified;
    private final String path;
    private final Object pluginResults;
    private final long size;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated
    public StorageItem(String key, long j2, Date lastModified, String eTag, Object obj) {
        this(key, key, j2, lastModified, eTag, obj);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lastModified, "lastModified");
        Intrinsics.checkNotNullParameter(eTag, "eTag");
    }

    @InternalAmplifyApi
    public StorageItem(String path, String key, long j2, Date lastModified, String eTag, Object obj) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lastModified, "lastModified");
        Intrinsics.checkNotNullParameter(eTag, "eTag");
        this.path = path;
        this.key = key;
        this.size = j2;
        this.lastModified = lastModified;
        this.eTag = eTag;
        this.pluginResults = obj;
    }

    public static /* synthetic */ StorageItem copy$default(StorageItem storageItem, String str, String str2, long j2, Date date, String str3, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            str = storageItem.path;
        }
        if ((i2 & 2) != 0) {
            str2 = storageItem.key;
        }
        if ((i2 & 4) != 0) {
            j2 = storageItem.size;
        }
        if ((i2 & 8) != 0) {
            date = storageItem.lastModified;
        }
        if ((i2 & 16) != 0) {
            str3 = storageItem.eTag;
        }
        if ((i2 & 32) != 0) {
            obj = storageItem.pluginResults;
        }
        Object obj3 = obj;
        Date date2 = date;
        long j3 = j2;
        return storageItem.copy(str, str2, j3, date2, str3, obj3);
    }

    @Deprecated
    public static /* synthetic */ void getKey$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getLastModified() {
        return this.lastModified;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getETag() {
        return this.eTag;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Object getPluginResults() {
        return this.pluginResults;
    }

    public final StorageItem copy(String path, String key, long size, Date lastModified, String eTag, Object pluginResults) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lastModified, "lastModified");
        Intrinsics.checkNotNullParameter(eTag, "eTag");
        return new StorageItem(path, key, size, lastModified, eTag, pluginResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StorageItem)) {
            return false;
        }
        StorageItem storageItem = (StorageItem) other;
        return Intrinsics.areEqual(this.path, storageItem.path) && Intrinsics.areEqual(this.key, storageItem.key) && this.size == storageItem.size && Intrinsics.areEqual(this.lastModified, storageItem.lastModified) && Intrinsics.areEqual(this.eTag, storageItem.eTag) && Intrinsics.areEqual(this.pluginResults, storageItem.pluginResults);
    }

    public final String getETag() {
        return this.eTag;
    }

    public final String getKey() {
        return this.key;
    }

    public final Date getLastModified() {
        return this.lastModified;
    }

    public final String getPath() {
        return this.path;
    }

    public final Object getPluginResults() {
        return this.pluginResults;
    }

    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m((this.lastModified.hashCode() + F$$ExternalSyntheticOutline1.m(c$$ExternalSyntheticOutline0.m(this.path.hashCode() * 31, 31, this.key), 31, this.size)) * 31, 31, this.eTag);
        Object obj = this.pluginResults;
        return iM + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        String str = this.path;
        String str2 = this.key;
        long j2 = this.size;
        Date date = this.lastModified;
        String str3 = this.eTag;
        Object obj = this.pluginResults;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("StorageItem(path=", str, ", key=", str2, ", size=");
        sbM.append(j2);
        sbM.append(", lastModified=");
        sbM.append(date);
        sbM.append(", eTag=");
        sbM.append(str3);
        sbM.append(", pluginResults=");
        sbM.append(obj);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
