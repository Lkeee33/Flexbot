package com.amazon.rabbit.platform.context;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.annotations.SerializedName;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DataStoreResourceProvider.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/platform/context/Transform;", "", "name", "", "inputSource", "dataTransformArn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getInputSource", "getDataTransformArn", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Transform {
    public static final int $stable = 0;

    @SerializedName("dataTransformArn")
    private final String dataTransformArn;

    @SerializedName("inputSource")
    private final String inputSource;

    @SerializedName("name")
    private final String name;

    public Transform(String name, String inputSource, String dataTransformArn) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inputSource, "inputSource");
        Intrinsics.checkNotNullParameter(dataTransformArn, "dataTransformArn");
        this.name = name;
        this.inputSource = inputSource;
        this.dataTransformArn = dataTransformArn;
    }

    public static /* synthetic */ Transform copy$default(Transform transform, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transform.name;
        }
        if ((i2 & 2) != 0) {
            str2 = transform.inputSource;
        }
        if ((i2 & 4) != 0) {
            str3 = transform.dataTransformArn;
        }
        return transform.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInputSource() {
        return this.inputSource;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDataTransformArn() {
        return this.dataTransformArn;
    }

    public final Transform copy(String name, String inputSource, String dataTransformArn) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inputSource, "inputSource");
        Intrinsics.checkNotNullParameter(dataTransformArn, "dataTransformArn");
        return new Transform(name, inputSource, dataTransformArn);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Transform)) {
            return false;
        }
        Transform transform = (Transform) other;
        return Intrinsics.areEqual(this.name, transform.name) && Intrinsics.areEqual(this.inputSource, transform.inputSource) && Intrinsics.areEqual(this.dataTransformArn, transform.dataTransformArn);
    }

    public final String getDataTransformArn() {
        return this.dataTransformArn;
    }

    public final String getInputSource() {
        return this.inputSource;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.dataTransformArn.hashCode() + c$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, 31, this.inputSource);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.inputSource;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Transform(name=", str, ", inputSource=", str2, ", dataTransformArn="), this.dataTransformArn, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
