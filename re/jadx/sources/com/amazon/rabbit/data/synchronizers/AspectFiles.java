package com.amazon.rabbit.data.synchronizers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RiseStateMachineBundle.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tJ\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/data/synchronizers/AspectFiles;", "", "queriesDocumentId", "", "<init>", "(Ljava/lang/String;)V", "getQueriesDocumentId", "()Ljava/lang/String;", "getDocumentTypeToIdMap", "", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AspectFiles {
    public static final int $stable = 0;
    private final String queriesDocumentId;

    public AspectFiles(String str) {
        this.queriesDocumentId = str;
    }

    public static /* synthetic */ AspectFiles copy$default(AspectFiles aspectFiles, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aspectFiles.queriesDocumentId;
        }
        return aspectFiles.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueriesDocumentId() {
        return this.queriesDocumentId;
    }

    public final AspectFiles copy(String queriesDocumentId) {
        return new AspectFiles(queriesDocumentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AspectFiles) && Intrinsics.areEqual(this.queriesDocumentId, ((AspectFiles) other).queriesDocumentId);
    }

    public final Map<String, String> getDocumentTypeToIdMap() {
        HashMap map = new HashMap();
        String str = this.queriesDocumentId;
        if (str != null) {
        }
        return map;
    }

    public final String getQueriesDocumentId() {
        return this.queriesDocumentId;
    }

    public int hashCode() {
        String str = this.queriesDocumentId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AspectFiles(queriesDocumentId=", this.queriesDocumentId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
