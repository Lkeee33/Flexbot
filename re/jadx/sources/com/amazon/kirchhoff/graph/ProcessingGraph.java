package com.amazon.kirchhoff.graph;

import androidx.camera.camera2.internal.Camera2CameraImpl$$ExternalSyntheticOutline1;
import com.amazon.kirchhoff.nodes.DataConsumer;
import com.amazon.kirchhoff.nodes.DataConsumerOptions;
import com.amazon.kirchhoff.nodes.DataNode;
import com.amazon.kirchhoff.nodes.DataProducer;
import com.amazon.kirchhoff.nodes.ProducerConfig;
import com.amazon.majixplatform.log.MLog;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ProcessingGraph.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u0016\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000eH\u0096@¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J&\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&H\u0096@¢\u0006\u0004\b(\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/amazon/kirchhoff/graph/ProcessingGraph;", "Lcom/amazon/kirchhoff/graph/DataPipelineGraph;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "nodeIndex", "Lcom/amazon/kirchhoff/graph/NodeIndex;", "listeners", "Ljava/util/concurrent/ConcurrentSkipListSet;", "Lcom/amazon/kirchhoff/graph/DataPipelineGraphListener;", "makeProducerConfig", "Lcom/amazon/kirchhoff/nodes/ProducerConfig;", "identifier", "", "version", "addListener", "", "listener", "removeListener", "addProducer", "producer", "Lcom/amazon/kirchhoff/nodes/DataProducer;", "(Lcom/amazon/kirchhoff/nodes/DataProducer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeProducer", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addProducerToIndex", "subscribeToProducer", "consumer", "Lcom/amazon/kirchhoff/nodes/DataConsumer;", "options", "Lcom/amazon/kirchhoff/nodes/DataConsumerOptions;", "(Lcom/amazon/kirchhoff/nodes/DataProducer;Lcom/amazon/kirchhoff/nodes/DataConsumer;Lcom/amazon/kirchhoff/nodes/DataConsumerOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unsubscribeFromProducer", "(Ljava/lang/String;Lcom/amazon/kirchhoff/nodes/DataConsumer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findNodeByIdentifier", "Lcom/amazon/kirchhoff/nodes/DataNode;", "shutdown", "Lkotlin/Result;", "", "shutdown-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "Kirchhoff-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProcessingGraph implements DataPipelineGraph {
    public static final String LOG_TAG = "PGRAPH";
    private final ConcurrentSkipListSet<DataPipelineGraphListener> listeners;
    private final NodeIndex nodeIndex;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.amazon.kirchhoff.graph.ProcessingGraph$removeProducer$1, reason: invalid class name */
    /* JADX INFO: compiled from: ProcessingGraph.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.graph.ProcessingGraph", f = "ProcessingGraph.kt", i = {0}, l = {64}, m = "removeProducer", n = {"identifier"}, nl = {65}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProcessingGraph.this.removeProducer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.kirchhoff.graph.ProcessingGraph$subscribeToProducer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProcessingGraph.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.graph.ProcessingGraph", f = "ProcessingGraph.kt", i = {0, 0, 0}, l = {110}, m = "subscribeToProducer", n = {"producer", "consumer", "options"}, nl = {117}, s = {"L$0", "L$1", "L$2"}, v = 2)
    public static final class C15511 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C15511(Continuation<? super C15511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProcessingGraph.this.subscribeToProducer(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.amazon.kirchhoff.graph.ProcessingGraph$unsubscribeFromProducer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ProcessingGraph.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.amazon.kirchhoff.graph.ProcessingGraph", f = "ProcessingGraph.kt", i = {0, 0}, l = {127}, m = "unsubscribeFromProducer", n = {"identifier", "consumer"}, nl = {132}, s = {"L$0", "L$1"}, v = 2)
    public static final class C15521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C15521(Continuation<? super C15521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ProcessingGraph.this.unsubscribeFromProducer(null, null, this);
        }
    }

    public ProcessingGraph(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.nodeIndex = new NodeIndex();
        this.listeners = new ConcurrentSkipListSet<>(new ProcessingGraph$$ExternalSyntheticLambda1());
    }

    private final synchronized void addProducerToIndex(DataProducer producer) {
        this.nodeIndex.addNodeToIndex(producer);
        MLog.i$default(MLog.INSTANCE, LOG_TAG, "Added producer " + Reflection.getOrCreateKotlinClass(producer.getClass()) + " with identifier '" + producer.getIdentifier() + "' to graph", null, null, 12, null);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((DataPipelineGraphListener) it.next()).graphAddedProducer(producer.getIdentifier());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int listeners$lambda$0(DataPipelineGraphListener dataPipelineGraphListener, DataPipelineGraphListener dataPipelineGraphListener2) {
        return Intrinsics.compare(dataPipelineGraphListener.hashCode(), dataPipelineGraphListener2.hashCode());
    }

    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public void addListener(DataPipelineGraphListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.listeners.contains(listener)) {
            return;
        }
        this.listeners.add(listener);
        MLog.i$default(MLog.INSTANCE, LOG_TAG, "Added " + Reflection.getOrCreateKotlinClass(listener.getClass()) + " listener instance to graph", null, null, 12, null);
    }

    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public Object addProducer(DataProducer dataProducer, Continuation<? super Unit> continuation) throws NodeError {
        try {
            addProducerToIndex(dataProducer);
            return Unit.INSTANCE;
        } catch (NodeError e2) {
            MLog mLog = MLog.INSTANCE;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline3.m("Error adding producer ", Reflection.getOrCreateKotlinClass(dataProducer.getClass()), " with identifier '", dataProducer.getIdentifier(), "' to graph: ");
            sbM.append(e2);
            MLog.e$default(mLog, LOG_TAG, sbM.toString(), null, null, 12, null);
            throw e2;
        }
    }

    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public synchronized DataNode findNodeByIdentifier(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return this.nodeIndex.findNodeByIdentifier(identifier);
    }

    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public ProducerConfig makeProducerConfig(String identifier, String version) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(version, "version");
        return new ProducerConfig(identifier, version, this.scope);
    }

    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public void removeListener(DataPipelineGraphListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        MLog.i$default(MLog.INSTANCE, LOG_TAG, "Removed " + Reflection.getOrCreateKotlinClass(listener.getClass()) + " listener instance from graph", null, null, 12, null);
        this.listeners.remove(listener);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public Object removeProducer(String str, Continuation<? super DataProducer> continuation) throws NodeError {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objRemoveNodeFromIndex = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objRemoveNodeFromIndex);
                NodeIndex nodeIndex = this.nodeIndex;
                anonymousClass1.L$0 = str;
                anonymousClass1.label = 1;
                objRemoveNodeFromIndex = nodeIndex.removeNodeFromIndex(str, false, anonymousClass1);
                if (objRemoveNodeFromIndex == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objRemoveNodeFromIndex);
            }
            DataProducer dataProducer = (DataProducer) objRemoveNodeFromIndex;
            MLog.i$default(MLog.INSTANCE, LOG_TAG, "Removed node with identifier '" + str + "' from graph", null, null, 12, null);
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                ((DataPipelineGraphListener) it.next()).graphRemovedProducer(str);
            }
            return dataProducer;
        } catch (NodeError e2) {
            MLog.e$default(MLog.INSTANCE, LOG_TAG, "Error removing node with identifier '" + str + "' from graph: " + e2, null, null, 12, null);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    /* JADX INFO: renamed from: shutdown-IoAF18A */
    public Object mo13062shutdownIoAF18A(Continuation<? super Result<Boolean>> continuation) {
        ProcessingGraph$shutdown$1 processingGraph$shutdown$1;
        if (continuation instanceof ProcessingGraph$shutdown$1) {
            processingGraph$shutdown$1 = (ProcessingGraph$shutdown$1) continuation;
            int i2 = processingGraph$shutdown$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                processingGraph$shutdown$1.label = i2 - Integer.MIN_VALUE;
            } else {
                processingGraph$shutdown$1 = new ProcessingGraph$shutdown$1(this, continuation);
            }
        } else {
            processingGraph$shutdown$1 = new ProcessingGraph$shutdown$1(this, continuation);
        }
        Object obj = processingGraph$shutdown$1.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = processingGraph$shutdown$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            NodeIndex nodeIndex = this.nodeIndex;
            processingGraph$shutdown$1.label = 1;
            if (nodeIndex.removeAll(processingGraph$shutdown$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Result.Companion companion = Result.Companion;
        return Result.m21538constructorimpl(Boxing.boxBoolean(true));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public Object subscribeToProducer(DataProducer dataProducer, DataConsumer dataConsumer, DataConsumerOptions dataConsumerOptions, Continuation<? super Unit> continuation) {
        C15511 c15511;
        if (continuation instanceof C15511) {
            c15511 = (C15511) continuation;
            int i2 = c15511.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c15511.label = i2 - Integer.MIN_VALUE;
            } else {
                c15511 = new C15511(continuation);
            }
        } else {
            c15511 = new C15511(continuation);
        }
        Object obj = c15511.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c15511.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.nodeIndex.findNodeByIdentifier(dataProducer.getIdentifier()) == null) {
                addProducerToIndex(dataProducer);
            }
            if ((dataConsumer instanceof DataProducer) && this.nodeIndex.findNodeByIdentifier(dataConsumer.getIdentifier()) == null) {
                addProducerToIndex((DataProducer) dataConsumer);
            }
            NodeIndex nodeIndex = this.nodeIndex;
            c15511.L$0 = dataProducer;
            c15511.L$1 = dataConsumer;
            c15511.L$2 = SpillingKt.nullOutSpilledVariable(dataConsumerOptions);
            c15511.label = 1;
            if (nodeIndex.addConsumerToNode(dataProducer, dataConsumer, dataConsumerOptions, c15511) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dataConsumer = (DataConsumer) c15511.L$1;
            dataProducer = (DataProducer) c15511.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((DataPipelineGraphListener) it.next()).graphSubscribedConsumerToProducer(dataProducer.getIdentifier(), dataConsumer.getIdentifier());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.amazon.kirchhoff.graph.DataPipelineGraph
    public Object unsubscribeFromProducer(String str, DataConsumer dataConsumer, Continuation<? super Unit> continuation) {
        C15521 c15521;
        if (continuation instanceof C15521) {
            c15521 = (C15521) continuation;
            int i2 = c15521.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c15521.label = i2 - Integer.MIN_VALUE;
            } else {
                c15521 = new C15521(continuation);
            }
        } else {
            c15521 = new C15521(continuation);
        }
        Object obj = c15521.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c15521.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            MLog.i$default(MLog.INSTANCE, LOG_TAG, Camera2CameraImpl$$ExternalSyntheticOutline1.m("Removed ", dataConsumer.getIdentifier(), " from ", str), null, null, 12, null);
            NodeIndex nodeIndex = this.nodeIndex;
            c15521.L$0 = str;
            c15521.L$1 = dataConsumer;
            c15521.label = 1;
            if (nodeIndex.removeConsumerFromNode(str, dataConsumer, c15521) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dataConsumer = (DataConsumer) c15521.L$1;
            str = (String) c15521.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((DataPipelineGraphListener) it.next()).graphUnsubscribedConsumerFromProducer(str, dataConsumer.getIdentifier());
        }
        return Unit.INSTANCE;
    }
}
