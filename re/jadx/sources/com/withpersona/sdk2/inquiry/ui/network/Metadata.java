package com.withpersona.sdk2.inquiry.ui.network;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneTimeLinkCodeResponse.kt */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/ui/network/Metadata;", "", "ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Metadata {
    public final String oneTimeLinkCode;

    public Metadata(String str) {
        this.oneTimeLinkCode = str;
    }

    public static Metadata copy$default(Metadata metadata, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metadata.oneTimeLinkCode;
        }
        metadata.getClass();
        return new Metadata(str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Metadata) && Intrinsics.areEqual(this.oneTimeLinkCode, ((Metadata) obj).oneTimeLinkCode);
    }

    public final int hashCode() {
        String str = this.oneTimeLinkCode;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Metadata(oneTimeLinkCode=", this.oneTimeLinkCode, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
