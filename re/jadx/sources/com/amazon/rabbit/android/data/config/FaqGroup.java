package com.amazon.rabbit.android.data.config;

import androidx.compose.runtime.internal.StabilityInferred;
import com.google.common.base.Preconditions;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FaqGroup.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/data/config/FaqGroup;", "", "title", "", "header", "identifier", "faqEntries", "", "Lcom/amazon/rabbit/android/data/config/FaqEntry;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "FaqGroupIdentifier", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FaqGroup {
    public static final int $stable = 8;
    public final List<FaqEntry> faqEntries;
    public final String header;
    public final String identifier;
    public final String title;

    /* JADX INFO: compiled from: FaqGroup.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/amazon/rabbit/android/data/config/FaqGroup$FaqGroupIdentifier;", "", "<init>", "(Ljava/lang/String;I)V", "instant_offers", "delivering_in_california", "block_substitution", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum FaqGroupIdentifier {
        instant_offers,
        delivering_in_california,
        block_substitution;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<FaqGroupIdentifier> getEntries() {
            return $ENTRIES;
        }
    }

    public FaqGroup(String title, String str, String str2, List<FaqEntry> faqEntries) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(faqEntries, "faqEntries");
        this.title = title;
        this.header = str;
        this.identifier = str2;
        this.faqEntries = faqEntries;
        Preconditions.checkNotNull(title, "Unexpected null field: title", new Object[0]);
        Preconditions.checkNotNull(faqEntries, "Unexpected null field: faqEntries", new Object[0]);
    }
}
