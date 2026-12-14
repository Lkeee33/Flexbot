package com.amazon.rabbit.android.texttranslation.business;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextTranslationContract.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/texttranslation/business/TextTranslationContract;", "", "translateTextRequests", "", "Lcom/amazon/rabbit/android/texttranslation/business/RawTextItem;", "<init>", "(Ljava/util/List;)V", "getTranslateTextRequests", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidTextTranslation_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TextTranslationContract {
    private final List<RawTextItem> translateTextRequests;

    public TextTranslationContract(List<RawTextItem> translateTextRequests) {
        Intrinsics.checkNotNullParameter(translateTextRequests, "translateTextRequests");
        this.translateTextRequests = translateTextRequests;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TextTranslationContract copy$default(TextTranslationContract textTranslationContract, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = textTranslationContract.translateTextRequests;
        }
        return textTranslationContract.copy(list);
    }

    public final List<RawTextItem> component1() {
        return this.translateTextRequests;
    }

    public final TextTranslationContract copy(List<RawTextItem> translateTextRequests) {
        Intrinsics.checkNotNullParameter(translateTextRequests, "translateTextRequests");
        return new TextTranslationContract(translateTextRequests);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TextTranslationContract) && Intrinsics.areEqual(this.translateTextRequests, ((TextTranslationContract) other).translateTextRequests);
    }

    public final List<RawTextItem> getTranslateTextRequests() {
        return this.translateTextRequests;
    }

    public int hashCode() {
        return this.translateTextRequests.hashCode();
    }

    public String toString() {
        return j$a$$ExternalSyntheticOutline1.m("TextTranslationContract(translateTextRequests=", CrashDetailKeys.CLOSED_PARENTHESIS, this.translateTextRequests);
    }
}
