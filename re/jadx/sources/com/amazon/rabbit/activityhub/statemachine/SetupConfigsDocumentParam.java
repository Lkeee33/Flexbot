package com.amazon.rabbit.activityhub.statemachine;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SetupConfigsDocumentTask.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/activityhub/statemachine/SetupConfigsDocumentParam;", "", "configsDocument", "Lcom/amazon/rabbit/activityhub/statemachine/ConfigsDocument;", "<init>", "(Lcom/amazon/rabbit/activityhub/statemachine/ConfigsDocument;)V", "getConfigsDocument", "()Lcom/amazon/rabbit/activityhub/statemachine/ConfigsDocument;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SetupConfigsDocumentParam {
    public static final int $stable = 8;
    private final ConfigsDocument configsDocument;

    public SetupConfigsDocumentParam(ConfigsDocument configsDocument) {
        this.configsDocument = configsDocument;
    }

    public static /* synthetic */ SetupConfigsDocumentParam copy$default(SetupConfigsDocumentParam setupConfigsDocumentParam, ConfigsDocument configsDocument, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            configsDocument = setupConfigsDocumentParam.configsDocument;
        }
        return setupConfigsDocumentParam.copy(configsDocument);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ConfigsDocument getConfigsDocument() {
        return this.configsDocument;
    }

    public final SetupConfigsDocumentParam copy(ConfigsDocument configsDocument) {
        return new SetupConfigsDocumentParam(configsDocument);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SetupConfigsDocumentParam) && Intrinsics.areEqual(this.configsDocument, ((SetupConfigsDocumentParam) other).configsDocument);
    }

    public final ConfigsDocument getConfigsDocument() {
        return this.configsDocument;
    }

    public int hashCode() {
        ConfigsDocument configsDocument = this.configsDocument;
        if (configsDocument == null) {
            return 0;
        }
        return configsDocument.hashCode();
    }

    public String toString() {
        return "SetupConfigsDocumentParam(configsDocument=" + this.configsDocument + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
