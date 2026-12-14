package com.amazon.rabbit.returns.business.data;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.datastore.DataStoreDelegateKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.data.preferences.RabbitPreferences;
import com.amazon.rabbit.android.data.preferences.Scope;
import com.withpersona.sdk2.commonmark.parser.Parser$Builder$$ExternalSyntheticLambda0;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartOfWorkReturnStore.kt */
/* JADX INFO: loaded from: classes17.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/returns/business/data/StartOfWorkReturnStore;", "Lcom/amazon/rabbit/android/data/preferences/RabbitPreferences;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "tag", "", "sessionIdPrefTag", "startOfWorkStateReturnMachineCompletion", "completedForSessionIdPrefTag", "mSharedPreferences", "Landroid/content/SharedPreferences;", "getScope", "Lcom/amazon/rabbit/android/data/preferences/Scope;", "clear", "", "getStoredSessionId", "setStoredSessionId", "sessionID", "getStartOfWorkReturnFlowCompletionFlag", "", "setStartOfWorkReturnFlowCompletionFlag", "completionStatusFlag", "getCompletedForSessionId", "setCompletedForSessionId", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class StartOfWorkReturnStore implements RabbitPreferences {
    private final String completedForSessionIdPrefTag;
    private SharedPreferences mSharedPreferences;
    private final String sessionIdPrefTag;
    private final String startOfWorkStateReturnMachineCompletion;
    private final String tag;

    @Inject
    public StartOfWorkReturnStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullExpressionValue("StartOfWorkReturnStore", "getSimpleName(...)");
        this.tag = "StartOfWorkReturnStore";
        this.sessionIdPrefTag = "StartOfWorkReturnSessionId";
        this.startOfWorkStateReturnMachineCompletion = "StartOfWorkReturnStateMachineCompletionFlag";
        this.completedForSessionIdPrefTag = "StartOfWorkReturnCompletedForSessionId";
        SharedPreferences sharedPreferences = context.getSharedPreferences("StartOfWorkReturnStore", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.mSharedPreferences = sharedPreferences;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public void clear() {
        this.mSharedPreferences.edit().clear().commit();
    }

    public String getCompletedForSessionId() {
        String string = this.mSharedPreferences.getString(this.completedForSessionIdPrefTag, "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("[RTS] [SOW] Completed-for session ID: ", string, this.tag);
        return string == null ? "" : string;
    }

    @Override // com.amazon.rabbit.android.data.preferences.RabbitPreferences
    public Scope getScope() {
        return Scope.TRANSPORTER;
    }

    public boolean getStartOfWorkReturnFlowCompletionFlag() {
        boolean z2 = this.mSharedPreferences.getBoolean(this.startOfWorkStateReturnMachineCompletion, false);
        Parser$Builder$$ExternalSyntheticLambda0.m("[RTS] [SOW] Get StartOfWork Return StateMachine Completion Status: ", this.tag, z2);
        return z2;
    }

    public String getStoredSessionId() {
        String string = this.mSharedPreferences.getString(this.sessionIdPrefTag, "");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("[RTS] [SOW] Stored session ID: ", string, this.tag);
        return string == null ? "" : string;
    }

    public void setCompletedForSessionId(String sessionID) {
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("[RTS] [SOW] Setting completed-for session ID: ", sessionID, this.tag);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(this.completedForSessionIdPrefTag, sessionID);
        editorEdit.commit();
    }

    public void setStartOfWorkReturnFlowCompletionFlag(boolean completionStatusFlag) {
        Parser$Builder$$ExternalSyntheticLambda0.m("[RTS] [SOW] Setting StartOfWork Return StateMachine Completion Status: ", this.tag, completionStatusFlag);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putBoolean(this.startOfWorkStateReturnMachineCompletion, completionStatusFlag);
        editorEdit.apply();
    }

    public void setStoredSessionId(String sessionID) {
        Intrinsics.checkNotNullParameter(sessionID, "sessionID");
        DataStoreDelegateKt$$ExternalSyntheticOutline0.m("[RTS] [SOW] Setting current session ID: ", sessionID, this.tag);
        SharedPreferences.Editor editorEdit = this.mSharedPreferences.edit();
        editorEdit.putString(this.sessionIdPrefTag, sessionID);
        editorEdit.commit();
    }
}
