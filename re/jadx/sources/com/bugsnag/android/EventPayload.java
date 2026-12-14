package com.bugsnag.android;

import com.amazon.geospatial.offline.OfflineRegionExtentionsKt;
import com.bugsnag.android.internal.ImmutableConfig;
import com.bugsnag.android.internal.JsonHelper;
import com.bugsnag.android.internal.StringUtils;
import com.bugsnag.android.internal.TrimMetrics;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: EventPayload.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class EventPayload implements JsonStream.Streamable, Deliverable {
    public static final Companion Companion = new Companion(0);
    public static final int DEFAULT_MAX_PAYLOAD_SIZE = 999700;
    public final String apiKey;
    public byte[] cachedBytes;
    public final ImmutableConfig config;
    public Event event;
    public final File eventFile;
    public final Notifier notifier;

    /* JADX INFO: compiled from: EventPayload.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bugsnag/android/EventPayload$Companion;", "", "()V", "DEFAULT_MAX_PAYLOAD_SIZE", "", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public EventPayload(String str, Event event, File file, Notifier notifier, ImmutableConfig immutableConfig) {
        this.apiKey = str;
        this.config = immutableConfig;
        this.event = event;
        this.eventFile = file;
        Notifier notifier2 = new Notifier(notifier.name, notifier.version, notifier.url);
        notifier2.dependencies = CollectionsKt___CollectionsKt.toMutableList((Collection) notifier.dependencies);
        this.notifier = notifier2;
    }

    public static EventPayload trimToSize$default(EventPayload eventPayload, int i2, int i3, Object obj) throws IOException {
        TrimMetrics trimMetricsTrimStringValuesTo;
        int i4 = (i3 & 1) != 0 ? DEFAULT_MAX_PAYLOAD_SIZE : i2;
        ImmutableConfig immutableConfig = eventPayload.config;
        if (eventPayload.toByteArray().length > i4) {
            Event eventInvoke = eventPayload.event;
            if (eventInvoke == null) {
                File file = eventPayload.eventFile;
                kotlin.jvm.internal.Intrinsics.checkNotNull(file);
                String str = eventPayload.apiKey;
                if (str == null) {
                    str = immutableConfig.apiKey;
                }
                eventInvoke = new MarshalledEventSource(file, str, immutableConfig.logger).invoke();
                eventPayload.event = eventInvoke;
            }
            EventInternal eventInternal = eventInvoke.impl;
            int i5 = immutableConfig.maxStringValueLength;
            Metadata metadata = eventInternal.metadata;
            List<Thread> list = eventInternal.threads;
            int i6 = 0;
            int i7 = 0;
            for (Map.Entry<String, Map<String, Object>> entry : metadata.store.entrySet()) {
                StringUtils stringUtils = StringUtils.INSTANCE;
                Map<String, Object> value = entry.getValue();
                kotlin.jvm.internal.Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
                Map mapAsMutableMap = TypeIntrinsics.asMutableMap(value);
                stringUtils.getClass();
                TrimMetrics trimMetricsTrimStringValuesTo2 = StringUtils.trimStringValuesTo(i5, mapAsMutableMap);
                i6 += trimMetricsTrimStringValuesTo2.itemsTrimmed;
                i7 += trimMetricsTrimStringValuesTo2.dataTrimmed;
            }
            Iterator<Breadcrumb> it = eventInternal.breadcrumbs.iterator();
            while (it.hasNext()) {
                Map<String, Object> map = it.next().impl.metadata;
                if (map == null) {
                    trimMetricsTrimStringValuesTo = new TrimMetrics(0, 0);
                } else {
                    StringUtils.INSTANCE.getClass();
                    trimMetricsTrimStringValuesTo = StringUtils.trimStringValuesTo(i5, map);
                }
                i6 += trimMetricsTrimStringValuesTo.itemsTrimmed;
                i7 += trimMetricsTrimStringValuesTo.dataTrimmed;
            }
            eventInternal.internalMetrics.setMetadataTrimMetrics(i6, i7);
            int size = list.size();
            int i8 = immutableConfig.maxReportedThreads;
            if (size > i8) {
                list.subList(i8, size).clear();
                list.add(new Thread("", "[" + (size - i8) + " threads omitted as the maxReportedThreads limit (" + i8 + ") was exceeded]", ErrorType.UNKNOWN, false, Thread.State.UNKNOWN, new Stacktrace(new StackTraceElement[]{new StackTraceElement("", "", "-", 0)}, immutableConfig.projectPackages, immutableConfig.logger), immutableConfig.logger));
            }
            eventPayload.cachedBytes = null;
            byte[] byteArray = eventPayload.toByteArray();
            if (byteArray.length > i4) {
                int length = byteArray.length - i4;
                Logger logger = eventInternal.logger;
                int length2 = 0;
                int i9 = 0;
                while (length2 < length && !eventInternal.breadcrumbs.isEmpty()) {
                    Breadcrumb breadcrumbRemove = eventInternal.breadcrumbs.remove(0);
                    JsonHelper.INSTANCE.getClass();
                    length2 += JsonHelper.serialize(breadcrumbRemove).length;
                    i9++;
                }
                if (i9 == 1) {
                    eventInternal.breadcrumbs.add(new Breadcrumb("Removed to reduce payload size", logger));
                } else {
                    List<Breadcrumb> list2 = eventInternal.breadcrumbs;
                    StringBuilder sb = new StringBuilder("Removed, along with ");
                    sb.append(i9 - 1);
                    sb.append(" older breadcrumbs, to reduce payload size");
                    list2.add(new Breadcrumb(sb.toString(), logger));
                }
                eventInternal.internalMetrics.setBreadcrumbTrimMetrics(i9, length2);
                eventPayload.cachedBytes = null;
                eventPayload.toByteArray();
                return eventPayload;
            }
        }
        return eventPayload;
    }

    @Override // com.bugsnag.android.Deliverable
    public final byte[] toByteArray() throws IOException {
        byte[] bArr = this.cachedBytes;
        if (bArr != null) {
            return bArr;
        }
        JsonHelper.INSTANCE.getClass();
        byte[] bArrSerialize = JsonHelper.serialize(this);
        this.cachedBytes = bArrSerialize;
        return bArrSerialize;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws Throwable {
        jsonStream.beginObject();
        jsonStream.name("apiKey");
        jsonStream.value(this.apiKey);
        jsonStream.name("payloadVersion");
        jsonStream.value(OfflineRegionExtentionsKt.OFFLINE_SYSTEM_CELL_BASED_V4);
        jsonStream.name("notifier");
        jsonStream.value(this.notifier);
        jsonStream.name("events");
        jsonStream.beginArray();
        Event event = this.event;
        if (event != null) {
            jsonStream.value(event);
        } else {
            File file = this.eventFile;
            if (file != null) {
                jsonStream.value(file);
            }
        }
        jsonStream.endArray();
        jsonStream.endObject();
    }
}
