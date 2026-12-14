package com.amazon.rabbit.android.keyforbusiness.lockbox.initialisation;

import androidx.exifinterface.media.ExifInterface;
import com.amazon.rabbit.android.keyforbusiness.lockbox.sdk.IloqOperationResult;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IloqInitialisationResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\t"}, d2 = {"getDataOrFailInitialisation", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqOperationResult;", "elseBlock", "Lkotlin/Function1;", "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/initialisation/IloqInitialisationResult$Error;", "", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/sdk/IloqOperationResult;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "RabbitSecureAccessLockbox-Android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class IloqInitialisationResultKt {
    public static final <T> T getDataOrFailInitialisation(IloqOperationResult<? extends T> iloqOperationResult, Function1 elseBlock) {
        Intrinsics.checkNotNullParameter(iloqOperationResult, "<this>");
        Intrinsics.checkNotNullParameter(elseBlock, "elseBlock");
        if (iloqOperationResult instanceof IloqOperationResult.Success) {
            return (T) ((IloqOperationResult.Success) iloqOperationResult).getData();
        }
        if (!(iloqOperationResult instanceof IloqOperationResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        elseBlock.invoke(new IloqInitialisationResult.Error(new IloqSdkInitialisationException(((IloqOperationResult.Error) iloqOperationResult).getReason())));
        throw new KotlinNothingValueException();
    }
}
