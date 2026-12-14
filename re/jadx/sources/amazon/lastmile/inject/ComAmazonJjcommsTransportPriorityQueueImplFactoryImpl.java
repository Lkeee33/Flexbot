package amazon.lastmile.inject;

import com.amazon.jjcomms.transport.PriorityQueue;
import com.amazon.jjcomms.transport.PriorityQueueImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComAmazonJjcommsTransportPriorityQueueImplFactoryImpl.kt */
/* JADX INFO: loaded from: classes.dex */
public interface ComAmazonJjcommsTransportPriorityQueueImplFactoryImpl {

    /* JADX INFO: compiled from: ComAmazonJjcommsTransportPriorityQueueImplFactoryImpl.kt */
    public static final class DefaultImpls {
        public static PriorityQueue.Factory providePriorityQueueImplFactoryImplFactory(ComAmazonJjcommsTransportPriorityQueueImplFactoryImpl comAmazonJjcommsTransportPriorityQueueImplFactoryImpl, PriorityQueueImpl.FactoryImpl priorityQueueImplFactoryImpl) {
            Intrinsics.checkNotNullParameter(priorityQueueImplFactoryImpl, "priorityQueueImplFactoryImpl");
            return priorityQueueImplFactoryImpl;
        }
    }
}
