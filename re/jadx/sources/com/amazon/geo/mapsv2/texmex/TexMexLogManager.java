package com.amazon.geo.mapsv2.texmex;

import androidx.compose.material3.DatePickerDefaults$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.util.PlatformExtensionsKt;
import com.amazon.majixplatform.log.MLog;
import com.amazon.texmexconfig.managers.LogManager;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TexMexLogManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/amazon/geo/mapsv2/texmex/TexMexLogManager;", "Lcom/amazon/texmexconfig/managers/LogManager;", "<init>", "()V", "log", "", "func", "", "txt", "logLevel", "Lcom/amazon/texmexconfig/managers/LogManager$LogLevel;", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TexMexLogManager implements LogManager {

    /* JADX INFO: compiled from: TexMexLogManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogManager.LogLevel.values().length];
            try {
                iArr[LogManager.LogLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogManager.LogLevel.SEVERE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogManager.LogLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.amazon.texmexconfig.managers.LogManager
    public void log(String func, String txt, LogManager.LogLevel logLevel) {
        int i2 = logLevel == null ? -1 : WhenMappings.$EnumSwitchMapping$0[logLevel.ordinal()];
        if (i2 == 1) {
            MLog mLog = MLog.INSTANCE;
            String log_tag = PlatformExtensionsKt.getLOG_TAG(this);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            MLog.i$default(mLog, log_tag, DatePickerDefaults$$ExternalSyntheticOutline0.m(logLevel + ": " + func + "- " + txt, "format(...)", 0, new Object[0]), null, null, 12, null);
            return;
        }
        if (i2 == 2) {
            MLog mLog2 = MLog.INSTANCE;
            String log_tag2 = PlatformExtensionsKt.getLOG_TAG(this);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            MLog.e$default(mLog2, log_tag2, DatePickerDefaults$$ExternalSyntheticOutline0.m(logLevel + ": " + func + "- " + txt, "format(...)", 0, new Object[0]), null, null, 12, null);
            return;
        }
        if (i2 != 3) {
            MLog mLog3 = MLog.INSTANCE;
            String log_tag3 = PlatformExtensionsKt.getLOG_TAG(this);
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            MLog.i$default(mLog3, log_tag3, DatePickerDefaults$$ExternalSyntheticOutline0.m(logLevel + ": " + func + "- " + txt, "format(...)", 0, new Object[0]), null, null, 12, null);
            return;
        }
        MLog mLog4 = MLog.INSTANCE;
        String log_tag4 = PlatformExtensionsKt.getLOG_TAG(this);
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        MLog.w$default(mLog4, log_tag4, DatePickerDefaults$$ExternalSyntheticOutline0.m(logLevel + ": " + func + "- " + txt, "format(...)", 0, new Object[0]), null, null, 12, null);
    }
}
