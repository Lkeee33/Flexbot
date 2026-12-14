package com.amazonaws.mobileconnectors.iot;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.amazonaws.AmazonClientException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes18.dex */
class OfflineQueueManager {
    private static final int TIMEOUT_SECONDS = 15;
    private final boolean fullQueueKeepsOldest;
    private Handler handler;
    private final HandlerFactory handlerProvider;
    private HandlerThread handlerThread;
    private final HandlerThreadFactory mHandlerThreadFactory;
    private final int offlinePublishQueueBound;
    private final ConcurrentLinkedQueue<QueuedMessage> queue;
    private final Map<QueuedMessage, Runnable> timeouts;

    public interface HandlerFactory {
        Handler create(Looper looper);
    }

    public interface HandlerThreadFactory {
        HandlerThread create(String str);
    }

    public OfflineQueueManager(int i2, boolean z2) {
        this(i2, z2, new OfflineQueueManager$$ExternalSyntheticLambda0(), new OfflineQueueManager$$ExternalSyntheticLambda1(), new HashMap());
    }

    @VisibleForTesting
    public OfflineQueueManager(int i2, boolean z2, HandlerThreadFactory handlerThreadFactory, HandlerFactory handlerFactory, Map<QueuedMessage, Runnable> map) {
        this.queue = new ConcurrentLinkedQueue<>();
        this.offlinePublishQueueBound = i2;
        this.fullQueueKeepsOldest = z2;
        this.mHandlerThreadFactory = handlerThreadFactory;
        this.handlerProvider = handlerFactory;
        this.timeouts = map;
    }

    private void createHandler() {
        HandlerThread handlerThreadCreate = this.mHandlerThreadFactory.create("Message timeout thread");
        this.handlerThread = handlerThreadCreate;
        handlerThreadCreate.start();
        this.handler = this.handlerProvider.create(this.handlerThread.getLooper());
    }

    private void maybeDestroyHandler() {
        if (this.queue.isEmpty()) {
            this.handlerThread.quit();
            this.handlerThread = null;
            this.handler = null;
        }
    }

    private void notifyFailure(QueuedMessage queuedMessage, AmazonClientException amazonClientException) {
        queuedMessage.getActionListener().onFailure(null, amazonClientException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: timeoutMessage, reason: merged with bridge method [inline-methods] */
    public void lambda$offer$0(QueuedMessage queuedMessage) {
        synchronized (this.queue) {
            try {
                this.timeouts.remove(queuedMessage);
                if (this.queue.remove(queuedMessage)) {
                    notifyFailure(queuedMessage, new OfflineBufferTimeoutException(15));
                }
                maybeDestroyHandler();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public void offer(final QueuedMessage queuedMessage) {
        synchronized (this.queue) {
            try {
                if (this.offlinePublishQueueBound <= 0) {
                    notifyFailure(queuedMessage, new OfflineBufferSizeExceededException(this.offlinePublishQueueBound, this.fullQueueKeepsOldest));
                    return;
                }
                if (this.queue.isEmpty()) {
                    createHandler();
                } else if (this.queue.size() >= this.offlinePublishQueueBound) {
                    if (this.fullQueueKeepsOldest) {
                        notifyFailure(queuedMessage, new OfflineBufferSizeExceededException(this.offlinePublishQueueBound, this.fullQueueKeepsOldest));
                        return;
                    } else {
                        QueuedMessage queuedMessagePoll = this.queue.poll();
                        if (queuedMessagePoll != null) {
                            notifyFailure(queuedMessagePoll, new OfflineBufferSizeExceededException(this.offlinePublishQueueBound, this.fullQueueKeepsOldest));
                        }
                    }
                }
                this.queue.offer(queuedMessage);
                Runnable runnable = new Runnable() { // from class: com.amazonaws.mobileconnectors.iot.OfflineQueueManager$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$offer$0(queuedMessage);
                    }
                };
                this.timeouts.put(queuedMessage, runnable);
                this.handler.postDelayed(runnable, TimeUnit.SECONDS.toMillis(15L));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public QueuedMessage poll() {
        QueuedMessage queuedMessagePoll;
        synchronized (this.queue) {
            try {
                queuedMessagePoll = this.queue.poll();
                if (queuedMessagePoll != null) {
                    this.handler.removeCallbacks(this.timeouts.remove(queuedMessagePoll));
                    maybeDestroyHandler();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return queuedMessagePoll;
    }
}
