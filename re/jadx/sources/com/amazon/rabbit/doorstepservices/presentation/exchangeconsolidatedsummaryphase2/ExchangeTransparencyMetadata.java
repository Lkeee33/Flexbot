package com.amazon.rabbit.doorstepservices.presentation.exchangeconsolidatedsummaryphase2;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExchangeConsolidatedSummaryPhase2Contract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/exchangeconsolidatedsummaryphase2/ExchangeTransparencyMetadata;", "", "orderType", "", Constants.URL_ENCODING, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderType", "()Ljava/lang/String;", "getUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExchangeTransparencyMetadata {
    private final String orderType;
    private final String url;

    public ExchangeTransparencyMetadata(String str, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.orderType = str;
        this.url = url;
    }

    public static /* synthetic */ ExchangeTransparencyMetadata copy$default(ExchangeTransparencyMetadata exchangeTransparencyMetadata, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = exchangeTransparencyMetadata.orderType;
        }
        if ((i2 & 2) != 0) {
            str2 = exchangeTransparencyMetadata.url;
        }
        return exchangeTransparencyMetadata.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOrderType() {
        return this.orderType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final ExchangeTransparencyMetadata copy(String orderType, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new ExchangeTransparencyMetadata(orderType, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeTransparencyMetadata)) {
            return false;
        }
        ExchangeTransparencyMetadata exchangeTransparencyMetadata = (ExchangeTransparencyMetadata) other;
        return Intrinsics.areEqual(this.orderType, exchangeTransparencyMetadata.orderType) && Intrinsics.areEqual(this.url, exchangeTransparencyMetadata.url);
    }

    public final String getOrderType() {
        return this.orderType;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.orderType;
        return this.url.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ExchangeTransparencyMetadata(orderType=", this.orderType, ", url=", this.url, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
