package com.amazon.simplex.listeners;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.amazon.rabbitkirchhoff.locationcadence.LocationCadenceMessageParser;
import com.amazon.simplex.SimplexListener;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SimplexLogger.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J'\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0082\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/amazon/simplex/listeners/SimplexLogger;", "Lcom/amazon/simplex/SimplexListener;", "", "tag", "", "eventLogLevel", "Lcom/amazon/simplex/listeners/SimplexLogger$LogLevel;", "viewStateLogLevel", "commandLogLevel", "<init>", "(Ljava/lang/String;Lcom/amazon/simplex/listeners/SimplexLogger$LogLevel;Lcom/amazon/simplex/listeners/SimplexLogger$LogLevel;Lcom/amazon/simplex/listeners/SimplexLogger$LogLevel;)V", "logLevel", "(Ljava/lang/String;Lcom/amazon/simplex/listeners/SimplexLogger$LogLevel;)V", "onEvent", "", "event", "onViewState", "viewState", "onCommand", LocationCadenceMessageParser.KEY_COMMAND, "log", NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Function0;", "LogLevel", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimplexLogger implements SimplexListener<Object, Object, Object> {
    private final LogLevel commandLogLevel;
    private final LogLevel eventLogLevel;
    private final String tag;
    private final LogLevel viewStateLogLevel;

    /* JADX INFO: compiled from: SimplexLogger.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/simplex/listeners/SimplexLogger$LogLevel;", "", "<init>", "(Ljava/lang/String;I)V", "VERBOSE", "DEBUG", "INFO", "NONE", "Simplex_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LogLevel {
        VERBOSE,
        DEBUG,
        INFO,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LogLevel> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SimplexLogger.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimplexLogger(String tag, LogLevel logLevel) {
        this(tag, logLevel, logLevel, logLevel);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
    }

    public SimplexLogger(String tag, LogLevel eventLogLevel, LogLevel viewStateLogLevel, LogLevel commandLogLevel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(eventLogLevel, "eventLogLevel");
        Intrinsics.checkNotNullParameter(viewStateLogLevel, "viewStateLogLevel");
        Intrinsics.checkNotNullParameter(commandLogLevel, "commandLogLevel");
        this.tag = tag;
        this.eventLogLevel = eventLogLevel;
        this.viewStateLogLevel = viewStateLogLevel;
        this.commandLogLevel = commandLogLevel;
    }

    public /* synthetic */ SimplexLogger(String str, LogLevel logLevel, LogLevel logLevel2, LogLevel logLevel3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? LogLevel.DEBUG : logLevel, (i2 & 4) != 0 ? LogLevel.DEBUG : logLevel2, (i2 & 8) != 0 ? LogLevel.DEBUG : logLevel3);
    }

    private final void log(LogLevel logLevel, String tag, Function0<String> msg) {
        int i2 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1) {
            msg.invoke();
            return;
        }
        if (i2 == 2) {
            msg.invoke();
        } else if (i2 == 3) {
            Log.i(tag, msg.invoke());
        } else if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onCommand(Object command) {
        Intrinsics.checkNotNullParameter(command, "command");
        LogLevel logLevel = this.commandLogLevel;
        String str = this.tag;
        int i2 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1) {
            Objects.toString(command);
            return;
        }
        if (i2 == 2) {
            Objects.toString(command);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Log.i(str, "Dispatched command: " + command);
        }
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onEvent(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LogLevel logLevel = this.eventLogLevel;
        String str = this.tag;
        int i2 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1) {
            Objects.toString(event);
            return;
        }
        if (i2 == 2) {
            Objects.toString(event);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Log.i(str, "Received event: " + event);
        }
    }

    @Override // com.amazon.simplex.SimplexListener
    public void onViewState(Object viewState) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        LogLevel logLevel = this.viewStateLogLevel;
        String str = this.tag;
        int i2 = WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1) {
            Objects.toString(viewState);
            return;
        }
        if (i2 == 2) {
            Objects.toString(viewState);
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Log.i(str, "Current view state: " + viewState);
        }
    }
}
