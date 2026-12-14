package com.amazon.rabbit.android.presentation.itemverification.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentTransaction$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemVerificationQuestionsData.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/presentation/itemverification/model/ItemVerificationQuestionsData;", "", "header", "", "itemVerificationQuestions", "", "Lcom/amazon/rabbit/android/presentation/itemverification/model/ItemVerificationQuestion;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeader", "()Ljava/lang/String;", "setHeader", "(Ljava/lang/String;)V", "getItemVerificationQuestions", "()Ljava/util/List;", "setItemVerificationQuestions", "(Ljava/util/List;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ItemVerificationQuestionsData {
    public static final int $stable = 8;
    private String header;
    private List<ItemVerificationQuestion> itemVerificationQuestions;

    public ItemVerificationQuestionsData(String header, List<ItemVerificationQuestion> itemVerificationQuestions) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(itemVerificationQuestions, "itemVerificationQuestions");
        this.header = header;
        this.itemVerificationQuestions = itemVerificationQuestions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemVerificationQuestionsData copy$default(ItemVerificationQuestionsData itemVerificationQuestionsData, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = itemVerificationQuestionsData.header;
        }
        if ((i2 & 2) != 0) {
            list = itemVerificationQuestionsData.itemVerificationQuestions;
        }
        return itemVerificationQuestionsData.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public final List<ItemVerificationQuestion> component2() {
        return this.itemVerificationQuestions;
    }

    public final ItemVerificationQuestionsData copy(String header, List<ItemVerificationQuestion> itemVerificationQuestions) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(itemVerificationQuestions, "itemVerificationQuestions");
        return new ItemVerificationQuestionsData(header, itemVerificationQuestions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemVerificationQuestionsData)) {
            return false;
        }
        ItemVerificationQuestionsData itemVerificationQuestionsData = (ItemVerificationQuestionsData) other;
        return Intrinsics.areEqual(this.header, itemVerificationQuestionsData.header) && Intrinsics.areEqual(this.itemVerificationQuestions, itemVerificationQuestionsData.itemVerificationQuestions);
    }

    public final String getHeader() {
        return this.header;
    }

    public final List<ItemVerificationQuestion> getItemVerificationQuestions() {
        return this.itemVerificationQuestions;
    }

    public int hashCode() {
        return this.itemVerificationQuestions.hashCode() + (this.header.hashCode() * 31);
    }

    public final void setHeader(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.header = str;
    }

    public final void setItemVerificationQuestions(List<ItemVerificationQuestion> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemVerificationQuestions = list;
    }

    public String toString() {
        return FragmentTransaction$$ExternalSyntheticOutline0.m("ItemVerificationQuestionsData(header=", this.header, ", itemVerificationQuestions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.itemVerificationQuestions);
    }
}
