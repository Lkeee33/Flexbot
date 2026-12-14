package com.citibox.ble.log;

import kotlin.Metadata;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: ChannelLogEngine.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\"\u0010\u000e\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\"\u0010\u000f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\"\u0010\u0010\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\"\u0010\u0011\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&J\"\u0010\u0012\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/citibox/ble/log/ChannelLogEngine;", "", "logs", "Lkotlinx/coroutines/channels/Channel;", "Lcom/citibox/ble/log/LogMessage;", "getLogs", "()Lkotlinx/coroutines/channels/Channel;", "assert", "", "throwable", "", "tag", "", "message", "debug", "error", "info", "verbose", "warn", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ChannelLogEngine {
    /* JADX INFO: renamed from: assert, reason: not valid java name */
    void mo20286assert(Throwable throwable, String tag, String message);

    void debug(Throwable throwable, String tag, String message);

    void error(Throwable throwable, String tag, String message);

    Channel<LogMessage> getLogs();

    void info(Throwable throwable, String tag, String message);

    void verbose(Throwable throwable, String tag, String message);

    void warn(Throwable throwable, String tag, String message);
}
