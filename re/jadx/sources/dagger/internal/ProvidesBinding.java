package dagger.internal;

import a.G$$ExternalSyntheticOutline0;
import com.amazonaws.services.s3.model.InstructionFileId;
import org.apache.commons.lang3.StringUtils$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes19.dex */
public abstract class ProvidesBinding<T> extends Binding<T> {
    protected final String methodName;
    protected final String moduleClass;

    public ProvidesBinding(String str, boolean z2, String str2, String str3) {
        super(str, null, z2, StringUtils$$ExternalSyntheticLambda0.m(str2, InstructionFileId.DOT, str3, "()"));
        this.moduleClass = str2;
        this.methodName = str3;
    }

    @Override // dagger.internal.Binding, javax.inject.Provider
    public abstract T get();

    @Override // dagger.internal.Binding
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append("[key=");
        sb.append(this.provideKey);
        sb.append(" method=");
        sb.append(this.moduleClass);
        sb.append(InstructionFileId.DOT);
        return G$$ExternalSyntheticOutline0.m(sb, this.methodName, "()]");
    }
}
