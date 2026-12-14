package com.amazon.rabbitjj.whatsnew;

import com.amazon.rabbitjj.featureconfigs.ArcusAttributeKeys;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: WhatsNewContentProvider.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbitjj/whatsnew/WhatsNewContentProvider;", "", "availability", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewAvailability;", "getAvailability", "()Lkotlinx/coroutines/flow/StateFlow;", "onDevicePaired", "", ArcusAttributeKeys.JJ_VERSION, "", "pages", "", "Lcom/amazon/rabbitjj/whatsnew/WhatsNewPage;", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface WhatsNewContentProvider {
    StateFlow<WhatsNewAvailability> getAvailability();

    void onDevicePaired(String jjVersion);

    List<WhatsNewPage> pages();
}
