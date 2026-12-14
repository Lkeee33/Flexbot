package com.amplifyframework.core.model;

import com.amplifyframework.annotations.InternalAmplifyApi;
import com.amplifyframework.core.model.Model;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelPropertyPath.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u0011*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\u0011B5\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0017J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bH\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amplifyframework/core/model/ModelPath;", "ModelType", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/PropertyContainerPath;", "name", "", "isCollection", "", "parent", "Lcom/amplifyframework/core/model/PropertyPath;", "modelType", "Ljava/lang/Class;", "<init>", "(Ljava/lang/String;ZLcom/amplifyframework/core/model/PropertyPath;Ljava/lang/Class;)V", "getMetadata", "Lcom/amplifyframework/core/model/PropertyPathMetadata;", "getModelType", "Companion", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ModelPath<ModelType extends Model> implements PropertyContainerPath {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isCollection;
    private final Class<ModelType> modelType;
    private final String name;
    private final PropertyPath parent;

    /* JADX INFO: compiled from: ModelPropertyPath.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u0002H\u0005\"\b\b\u0001\u0010\u0006*\u00020\u0007\"\u000e\b\u0002\u0010\u0005*\b\u0012\u0004\u0012\u0002H\u00060\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amplifyframework/core/model/ModelPath$Companion;", "", "<init>", "()V", "getRootPath", "P", "M", "Lcom/amplifyframework/core/model/Model;", "Lcom/amplifyframework/core/model/ModelPath;", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Lcom/amplifyframework/core/model/ModelPath;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InternalAmplifyApi
        public final <M extends Model, P extends ModelPath<M>> P getRootPath(Class<M> clazz) throws IllegalAccessException, ModelException.PropertyPathNotFound {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            try {
                Field declaredField = clazz.getDeclaredField("rootPath");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                P p2 = obj instanceof ModelPath ? (P) obj : null;
                if (p2 != null) {
                    return p2;
                }
                String simpleName = clazz.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                throw new ModelException.PropertyPathNotFound(simpleName, null, 2, null);
            } catch (NoSuchFieldException unused) {
                String simpleName2 = clazz.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                throw new ModelException.PropertyPathNotFound(simpleName2, null, 2, null);
            }
        }
    }

    public ModelPath(String name, boolean z2, PropertyPath propertyPath, Class<ModelType> modelType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        this.name = name;
        this.isCollection = z2;
        this.parent = propertyPath;
        this.modelType = modelType;
    }

    public /* synthetic */ ModelPath(String str, boolean z2, PropertyPath propertyPath, Class cls, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? null : propertyPath, cls);
    }

    @Override // com.amplifyframework.core.model.PropertyPath
    @InternalAmplifyApi
    public PropertyPathMetadata getMetadata() {
        return new PropertyPathMetadata(this.name, this.isCollection, this.parent);
    }

    @Override // com.amplifyframework.core.model.PropertyContainerPath
    @InternalAmplifyApi
    public Class<Model> getModelType() {
        Class<ModelType> cls = this.modelType;
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.amplifyframework.core.model.Model>");
        return cls;
    }
}
