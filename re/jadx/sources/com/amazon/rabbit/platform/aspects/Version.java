package com.amazon.rabbit.platform.aspects;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Aspects.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 1)
@JsonAdapter(VersionAdapter.class)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/platform/aspects/Version;", "", "<init>", "()V", "evaluate", "", "inputVersion", "Lcom/google/gson/JsonElement;", "Lcom/amazon/rabbit/platform/aspects/MaximumVersion;", "Lcom/amazon/rabbit/platform/aspects/MinimumVersion;", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class Version {
    public static final int $stable = 0;

    private Version() {
    }

    public /* synthetic */ Version(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract boolean evaluate(JsonElement inputVersion);
}
