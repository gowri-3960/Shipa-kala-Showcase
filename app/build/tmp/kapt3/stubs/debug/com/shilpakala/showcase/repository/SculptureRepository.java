package com.shilpakala.showcase.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J`\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u0018\u0010 \u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0006J\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010$J\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@\u00a2\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/shilpakala/showcase/repository/SculptureRepository;", "", "appContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cache", "", "Lcom/shilpakala/showcase/models/Sculpture;", "gson", "Lcom/google/gson/Gson;", "userStore", "Lcom/shilpakala/showcase/repository/UserSculptureStore;", "addUserSculpture", "title", "", "description", "artist", "region", "material", "style", "heightCm", "", "price", "", "currency", "sourceImage", "Landroid/net/Uri;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Double;Ljava/lang/String;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteUserSculpture", "", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findById", "heritageStyles", "Lcom/shilpakala/showcase/models/HeritageStyle;", "loadAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadDefault", "app_debug"})
public final class SculptureRepository {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context appContext = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.repository.UserSculptureStore userStore = null;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.util.List<com.shilpakala.showcase.models.Sculpture> cache;
    
    public SculptureRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context appContext) {
        super();
    }
    
    /**
     * Loads ALL sculptures (default + user-added)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object loadAll(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.shilpakala.showcase.models.Sculpture>> $completion) {
        return null;
    }
    
    /**
     * Load only bundled JSON (internal use)
     */
    private final java.lang.Object loadDefault(kotlin.coroutines.Continuation<? super java.util.List<com.shilpakala.showcase.models.Sculpture>> $completion) {
        return null;
    }
    
    /**
     * Find a sculpture (checks user + default)
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object findById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.shilpakala.showcase.models.Sculpture> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addUserSculpture(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String artist, @org.jetbrains.annotations.NotNull()
    java.lang.String region, @org.jetbrains.annotations.NotNull()
    java.lang.String material, @org.jetbrains.annotations.NotNull()
    java.lang.String style, int heightCm, @org.jetbrains.annotations.Nullable()
    java.lang.Double price, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    android.net.Uri sourceImage, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.shilpakala.showcase.models.Sculpture> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteUserSculpture(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Boolean> $completion) {
        return null;
    }
    
    /**
     * Static heritage content
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.models.HeritageStyle> heritageStyles() {
        return null;
    }
}