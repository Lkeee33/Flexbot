package com.amazon.rabbit.asl.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: States.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u0014\u0010\u001a\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/asl/model/Errors;", "", "<init>", "()V", "ALL", "", "getALL", "()Ljava/lang/String;", "TIMEOUT", "getTIMEOUT", "TASK_FAILED", "getTASK_FAILED", "PERMISSIONS", "getPERMISSIONS", "RESULT_PATH_MATCH_FAILURE", "getRESULT_PATH_MATCH_FAILURE", "PARAMETER_PATH_FAILURE", "getPARAMETER_PATH_FAILURE", "BRANCH_FAILED", "getBRANCH_FAILED", "MAP_ITERATION_FAILED", "getMAP_ITERATION_FAILED", "NO_CHOICE_MATCHED", "getNO_CHOICE_MATCHED", "MISSING_STATE", "getMISSING_STATE", "INTRINSIC_FAILURE", "getINTRINSIC_FAILURE", "RabbitAndroidStatesLanguage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Errors {
    public static final Errors INSTANCE = new Errors();
    private static final String ALL = "States.ALL";
    private static final String TIMEOUT = "States.Timeout";
    private static final String TASK_FAILED = "States.TaskFailed";
    private static final String PERMISSIONS = "States.Permissions";
    private static final String RESULT_PATH_MATCH_FAILURE = "States.ResultPathMatchFailure";
    private static final String PARAMETER_PATH_FAILURE = "States.ParameterPathFailure";
    private static final String BRANCH_FAILED = "States.BranchFailed";
    private static final String MAP_ITERATION_FAILED = "States.MapIterationFailed";
    private static final String NO_CHOICE_MATCHED = "States.NoChoiceMatched";
    private static final String MISSING_STATE = "States.Missing";
    private static final String INTRINSIC_FAILURE = "States.IntrinsicFailure";

    private Errors() {
    }

    public final String getALL() {
        return ALL;
    }

    public final String getBRANCH_FAILED() {
        return BRANCH_FAILED;
    }

    public final String getINTRINSIC_FAILURE() {
        return INTRINSIC_FAILURE;
    }

    public final String getMAP_ITERATION_FAILED() {
        return MAP_ITERATION_FAILED;
    }

    public final String getMISSING_STATE() {
        return MISSING_STATE;
    }

    public final String getNO_CHOICE_MATCHED() {
        return NO_CHOICE_MATCHED;
    }

    public final String getPARAMETER_PATH_FAILURE() {
        return PARAMETER_PATH_FAILURE;
    }

    public final String getPERMISSIONS() {
        return PERMISSIONS;
    }

    public final String getRESULT_PATH_MATCH_FAILURE() {
        return RESULT_PATH_MATCH_FAILURE;
    }

    public final String getTASK_FAILED() {
        return TASK_FAILED;
    }

    public final String getTIMEOUT() {
        return TIMEOUT;
    }
}
