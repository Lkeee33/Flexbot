package com.amazon.rabbit.platform.messagequeue;

import java.io.Closeable;
import kotlin.Metadata;

/* JADX INFO: compiled from: MessageStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\fH&J\u000f\u0010\r\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\u000eJ\b\u0010\u0010\u001a\u00020\nH&J(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/MessageStore;", "Ljava/io/Closeable;", "insert", "", "message", "Lcom/amazon/rabbit/platform/messagequeue/MessageRecord;", "getStateOrNull", "id", "getMessageOrNull", "updateMessage", "", "getCount", "", "getPendingCount", "()Ljava/lang/Integer;", "getEnqueuedCount", "isOpen", "queryMessagesByPriority", "Lcom/amazon/rabbit/platform/messagequeue/CloseableIterator;", "topic", "state", "eligibilityTimestamp", "", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MessageStore extends Closeable {
    int getCount();

    Integer getEnqueuedCount();

    MessageRecord getMessageOrNull(String id);

    Integer getPendingCount();

    String getStateOrNull(String id);

    String insert(MessageRecord message);

    boolean isOpen();

    CloseableIterator<String> queryMessagesByPriority(String topic, String state, long eligibilityTimestamp);

    boolean updateMessage(String id, MessageRecord message);
}
