package com.amplifyframework.core.configuration;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AmplifyOutputs.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amplifyframework/core/configuration/AmplifyOutputsString;", "Lcom/amplifyframework/core/configuration/AmplifyOutputs;", "json", "", "<init>", "(Ljava/lang/String;)V", "getJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AmplifyOutputsString implements AmplifyOutputs {
    private final String json;

    public AmplifyOutputsString(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.json = json;
    }

    public static /* synthetic */ AmplifyOutputsString copy$default(AmplifyOutputsString amplifyOutputsString, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = amplifyOutputsString.json;
        }
        return amplifyOutputsString.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getJson() {
        return this.json;
    }

    public final AmplifyOutputsString copy(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return new AmplifyOutputsString(json);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AmplifyOutputsString) && Intrinsics.areEqual(this.json, ((AmplifyOutputsString) other).json);
    }

    public final String getJson() {
        return this.json;
    }

    public int hashCode() {
        return this.json.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("AmplifyOutputsString(json=", this.json, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
