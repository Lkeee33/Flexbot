package com.amazon.rabbit.platform.messagequeue;

import androidx.exifinterface.media.ExifInterface;
import java.io.Closeable;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: MessageStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/messagequeue/CloseableIterator;", ExifInterface.GPS_DIRECTION_TRUE, "", "Ljava/io/Closeable;", "MessageQueue-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CloseableIterator<T> extends Iterator<T>, Closeable, KMappedMarker {
}
