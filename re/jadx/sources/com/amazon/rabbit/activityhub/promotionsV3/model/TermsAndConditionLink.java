package com.amazon.rabbit.activityhub.promotionsV3.model;

import a.Q$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TermsAndConditionLink.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/activityhub/promotionsV3/model/TermsAndConditionLink;", "", "stringKey", "", "urlStringKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getStringKey", "()Ljava/lang/String;", "getUrlStringKey", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TermsAndConditionLink {
    public static final int $stable = 0;
    private final String stringKey;
    private final String urlStringKey;

    public TermsAndConditionLink(String stringKey, String str) {
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        this.stringKey = stringKey;
        this.urlStringKey = str;
    }

    public static /* synthetic */ TermsAndConditionLink copy$default(TermsAndConditionLink termsAndConditionLink, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = termsAndConditionLink.stringKey;
        }
        if ((i2 & 2) != 0) {
            str2 = termsAndConditionLink.urlStringKey;
        }
        return termsAndConditionLink.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStringKey() {
        return this.stringKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrlStringKey() {
        return this.urlStringKey;
    }

    public final TermsAndConditionLink copy(String stringKey, String urlStringKey) {
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        return new TermsAndConditionLink(stringKey, urlStringKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermsAndConditionLink)) {
            return false;
        }
        TermsAndConditionLink termsAndConditionLink = (TermsAndConditionLink) other;
        return Intrinsics.areEqual(this.stringKey, termsAndConditionLink.stringKey) && Intrinsics.areEqual(this.urlStringKey, termsAndConditionLink.urlStringKey);
    }

    public final String getStringKey() {
        return this.stringKey;
    }

    public final String getUrlStringKey() {
        return this.urlStringKey;
    }

    public int hashCode() {
        int iHashCode = this.stringKey.hashCode() * 31;
        String str = this.urlStringKey;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("TermsAndConditionLink(stringKey=", this.stringKey, ", urlStringKey=", this.urlStringKey, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
