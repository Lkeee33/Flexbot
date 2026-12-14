package com.amazon.rabbit.android.shared.resources;

import android.content.res.Resources;
import androidx.annotation.ArrayRes;
import androidx.annotation.PluralsRes;
import androidx.annotation.StringRes;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.platform.properties.AppProperties;
import java.util.Arrays;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StringsProvider.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\rH\u0016J+\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\r2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0011\"\u00020\u0001H\u0016¢\u0006\u0002\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u000b2\b\b\u0001\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0016J\u001a\u0010\u0016\u001a\u00020\u000f2\b\b\u0001\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\rH\u0016J3\u0010\u0016\u001a\u00020\u000f2\b\b\u0001\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0011\"\u00020\u0001H\u0016¢\u0006\u0002\u0010\u0017J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\b\b\u0001\u0010\u0019\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u001aJ)\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u0002H\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u001fH\u0002¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/shared/resources/StringsProvider;", "", "resources", "Landroid/content/res/Resources;", "appProperties", "Lcom/amazon/rabbit/platform/properties/AppProperties;", "<init>", "(Landroid/content/res/Resources;Lcom/amazon/rabbit/platform/properties/AppProperties;)V", "getAppProperties$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/platform/properties/AppProperties;", "getText", "", "stringRes", "", "getString", "", "formatArgs", "", "(I[Ljava/lang/Object;)Ljava/lang/String;", "getQuantityText", "pluralsRes", "quantity", "getQuantityString", "(II[Ljava/lang/Object;)Ljava/lang/String;", "getStringArray", "arrayRes", "(I)[Ljava/lang/String;", "runProdSafe", ExifInterface.GPS_DIRECTION_TRUE, "defaultValue", "block", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class StringsProvider {
    public static final int $stable = 8;
    private final AppProperties appProperties;
    private final Resources resources;

    @Inject
    public StringsProvider(Resources resources, AppProperties appProperties) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(appProperties, "appProperties");
        this.resources = resources;
        this.appProperties = appProperties;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getQuantityString$lambda$0(StringsProvider stringsProvider, int i2, int i3) {
        String quantityString = stringsProvider.resources.getQuantityString(i2, i3);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getQuantityString$lambda$1(StringsProvider stringsProvider, int i2, int i3, Object[] objArr) {
        String quantityString = stringsProvider.resources.getQuantityString(i2, i3, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getQuantityText$lambda$0(StringsProvider stringsProvider, int i2, int i3) {
        return stringsProvider.resources.getQuantityText(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getString$lambda$0(StringsProvider stringsProvider, int i2) {
        String string = stringsProvider.resources.getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getString$lambda$1(StringsProvider stringsProvider, int i2, Object[] objArr) {
        String string = stringsProvider.resources.getString(i2, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String[] getStringArray$lambda$0(StringsProvider stringsProvider, int i2) {
        String[] stringArray = stringsProvider.resources.getStringArray(i2);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return stringArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getText$lambda$0(StringsProvider stringsProvider, int i2) {
        return stringsProvider.resources.getText(i2);
    }

    private final <T> T runProdSafe(T defaultValue, Function0<? extends T> block) {
        Object objM21538constructorimpl;
        if (this.appProperties.isDebug()) {
            return block.invoke();
        }
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(block.invoke());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM21541exceptionOrNullimpl = Result.m21541exceptionOrNullimpl(objM21538constructorimpl);
        if (thM21541exceptionOrNullimpl != null) {
            RLog.wtf("StringsProvider", "Failed to evaluate strings in prod, catching exception and returning default empty string.", thM21541exceptionOrNullimpl);
        }
        return Result.m21544isFailureimpl(objM21538constructorimpl) ? defaultValue : (T) objM21538constructorimpl;
    }

    /* JADX INFO: renamed from: getAppProperties$RabbitAndroidCommon_release, reason: from getter */
    public final AppProperties getAppProperties() {
        return this.appProperties;
    }

    public String getQuantityString(@PluralsRes final int pluralsRes, final int quantity) {
        return (String) runProdSafe("", new Function0() { // from class: com.amazon.rabbit.android.shared.resources.StringsProvider$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringsProvider.getQuantityString$lambda$0(this.f$0, pluralsRes, quantity);
            }
        });
    }

    public String getQuantityString(@PluralsRes final int pluralsRes, final int quantity, final Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        return (String) runProdSafe("", new Function0() { // from class: com.amazon.rabbit.android.shared.resources.StringsProvider$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringsProvider.getQuantityString$lambda$1(this.f$0, pluralsRes, quantity, formatArgs);
            }
        });
    }

    public CharSequence getQuantityText(@PluralsRes final int pluralsRes, final int quantity) {
        Object objRunProdSafe = runProdSafe("", new Function0() { // from class: com.amazon.rabbit.android.shared.resources.StringsProvider$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringsProvider.getQuantityText$lambda$0(this.f$0, pluralsRes, quantity);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunProdSafe, "runProdSafe(...)");
        return (CharSequence) objRunProdSafe;
    }

    public String getString(@StringRes int stringRes) {
        return (String) runProdSafe("", new StringsProvider$$ExternalSyntheticLambda0(this, stringRes, 0));
    }

    public String getString(@StringRes final int stringRes, final Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        return (String) runProdSafe("", new Function0() { // from class: com.amazon.rabbit.android.shared.resources.StringsProvider$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringsProvider.getString$lambda$1(this.f$0, stringRes, formatArgs);
            }
        });
    }

    public String[] getStringArray(@ArrayRes final int arrayRes) {
        return (String[]) runProdSafe(new String[0], new Function0() { // from class: com.amazon.rabbit.android.shared.resources.StringsProvider$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringsProvider.getStringArray$lambda$0(this.f$0, arrayRes);
            }
        });
    }

    public CharSequence getText(@StringRes final int stringRes) {
        Object objRunProdSafe = runProdSafe("", new Function0() { // from class: com.amazon.rabbit.android.shared.resources.StringsProvider$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StringsProvider.getText$lambda$0(this.f$0, stringRes);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objRunProdSafe, "runProdSafe(...)");
        return (CharSequence) objRunProdSafe;
    }
}
