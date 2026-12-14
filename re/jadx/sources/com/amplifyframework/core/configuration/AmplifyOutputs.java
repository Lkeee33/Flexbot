package com.amplifyframework.core.configuration;

import androidx.annotation.RawRes;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmplifyOutputs.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/amplifyframework/core/configuration/AmplifyOutputs;", "", "Companion", "Lcom/amplifyframework/core/configuration/AmplifyOutputsResource;", "Lcom/amplifyframework/core/configuration/AmplifyOutputsString;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AmplifyOutputs {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: AmplifyOutputs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/amplifyframework/core/configuration/AmplifyOutputs$Companion;", "", "<init>", "()V", "fromResource", "Lcom/amplifyframework/core/configuration/AmplifyOutputs;", "resourceId", "", "fromString", "json", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        public final AmplifyOutputs fromResource(@RawRes int resourceId) {
            return new AmplifyOutputsResource(resourceId);
        }

        @JvmStatic
        public final AmplifyOutputs fromString(String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            return new AmplifyOutputsString(json);
        }
    }

    @JvmStatic
    static AmplifyOutputs fromResource(@RawRes int i2) {
        return INSTANCE.fromResource(i2);
    }

    @JvmStatic
    static AmplifyOutputs fromString(String str) {
        return INSTANCE.fromString(str);
    }
}
