package com.amplifyframework.core.configuration;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmplifyOutputs.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"AmplifyOutputs", "Lcom/amplifyframework/core/configuration/AmplifyOutputs;", "resourceId", "", "json", "", "core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AmplifyOutputsKt {
    public static final /* synthetic */ AmplifyOutputs AmplifyOutputs(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return AmplifyOutputs.INSTANCE.fromString(json);
    }
}
