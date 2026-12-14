package com.jayway.jsonpath.internal.path;

import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.EvaluationListener;
import com.jayway.jsonpath.PathNotFoundException;
import com.jayway.jsonpath.internal.EvaluationAbortException;
import com.jayway.jsonpath.internal.EvaluationContext;
import com.jayway.jsonpath.internal.Path;
import com.jayway.jsonpath.internal.PathRef;
import com.jayway.jsonpath.internal.Utils;
import com.jayway.jsonpath.spi.json.JsonProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes16.dex */
public final class EvaluationContextImpl implements EvaluationContext {
    private static final EvaluationAbortException ABORT_EVALUATION = new EvaluationAbortException();
    public final Configuration configuration;
    public final boolean forUpdate;
    public final CompiledPath path;
    public final Object pathResult;
    public final Object rootDocument;
    public final ArrayList updateOperations;
    public final Object valueResult;
    public final HashMap<Path, Object> documentEvalCache = new HashMap<>();
    public int resultIndex = 0;

    public static class FoundResultImpl implements EvaluationListener.FoundResult {
        public final String path;
        public final Object result;

        public FoundResultImpl(String str, Object obj) {
            this.path = str;
            this.result = obj;
        }
    }

    public EvaluationContextImpl(CompiledPath compiledPath, Object obj, Configuration configuration, boolean z2) {
        Utils.notNull(compiledPath, "path can not be null", new Object[0]);
        Utils.notNull(obj, "root can not be null", new Object[0]);
        Utils.notNull(configuration, "configuration can not be null", new Object[0]);
        this.forUpdate = z2;
        this.path = compiledPath;
        this.rootDocument = obj;
        this.configuration = configuration;
        this.valueResult = configuration.jsonProvider.createArray();
        this.pathResult = configuration.jsonProvider.createArray();
        this.updateOperations = new ArrayList();
    }

    public final void addResult(String str, PathRef pathRef, Object obj) {
        if (this.forUpdate) {
            this.updateOperations.add(pathRef);
        }
        Configuration configuration = this.configuration;
        JsonProvider jsonProvider = configuration.jsonProvider;
        Collection<EvaluationListener> collection = configuration.evaluationListeners;
        jsonProvider.setArrayIndex(this.valueResult, this.resultIndex, obj);
        configuration.jsonProvider.setArrayIndex(this.pathResult, this.resultIndex, str);
        this.resultIndex++;
        if (collection.isEmpty()) {
            return;
        }
        Iterator<EvaluationListener> it = collection.iterator();
        while (it.hasNext()) {
            if (EvaluationListener.EvaluationContinuation.ABORT == it.next().resultFound(new FoundResultImpl(str, obj))) {
                throw ABORT_EVALUATION;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <T> T getValue(boolean z2) {
        CompiledPath compiledPath = this.path;
        boolean zIsPathDefinite = compiledPath.root.isPathDefinite();
        T t2 = (T) this.valueResult;
        if (!zIsPathDefinite) {
            return t2;
        }
        if (this.resultIndex == 0) {
            throw new PathNotFoundException("No results for path: " + compiledPath.root.toString());
        }
        Configuration configuration = this.configuration;
        JsonProvider jsonProvider = configuration.jsonProvider;
        JsonProvider jsonProvider2 = configuration.jsonProvider;
        int length = jsonProvider.length(t2);
        T t3 = length > 0 ? (T) jsonProvider2.getArrayIndex(t2, length - 1) : null;
        return (t3 == null || !z2) ? t3 : (T) jsonProvider2.unwrap(t3);
    }
}
