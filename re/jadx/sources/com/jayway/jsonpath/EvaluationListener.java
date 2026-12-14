package com.jayway.jsonpath;

/* JADX INFO: loaded from: classes16.dex */
public interface EvaluationListener {

    public enum EvaluationContinuation {
        CONTINUE,
        ABORT
    }

    public interface FoundResult {
    }

    EvaluationContinuation resultFound(FoundResult foundResult);
}
