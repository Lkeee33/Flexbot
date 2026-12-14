package com.amazon.rabbit.lapin.utils;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NowProvider.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lapin/utils/NowProvider;", "", "now", "Ljava/time/ZonedDateTime;", "nowInstant", "Ljava/time/Instant;", "nowInEpochMilli", "", "nowIsoString", "", "LapinCommon-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface NowProvider {

    /* JADX INFO: compiled from: NowProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static long nowInEpochMilli(NowProvider nowProvider) {
            return NowProvider.super.nowInEpochMilli();
        }

        @Deprecated
        public static String nowIsoString(NowProvider nowProvider) {
            return NowProvider.super.nowIsoString();
        }
    }

    ZonedDateTime now();

    default long nowInEpochMilli() {
        return nowInstant().toEpochMilli();
    }

    Instant nowInstant();

    default String nowIsoString() {
        String str = now().format(DateTimeFormatter.ISO_DATE_TIME);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
