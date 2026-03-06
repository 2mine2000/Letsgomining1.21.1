package net.i2mine.letsgomining.data.tags;

import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.tags.TagKey;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.HashSet;
import java.util.Set;

public class Tag<T> {
    private final Set<T> objects = new HashSet<>();
    private final Set<TagKey<T>> tags = new HashSet<>();
    private final IntrinsicHolderTagsProvider.IntrinsicTagAppender<T> appender;
    private final Consumer<T> consumer;

    private Tag(IntrinsicHolderTagsProvider.IntrinsicTagAppender<T> appender, Consumer<T> consumer) {
        this.appender = appender;
        this.consumer = consumer;
    }

    public void accept() {
        this.consumer.accept(this);
    }

    public void save() {
        for (TagKey<T> tagKey : this.tags)
            this.appender.addTag(tagKey);
        for (T object : this.objects)
            this.appender.add(object);
    }

    public void acceptAndSave() {
        this.accept();
        this.save();
    }

    public void add(T object) {
        this.objects.add(object);
    }

    public void add(DeferredHolder<T, ?> deferred) {
        this.add(deferred.get());
    }

    public void addTag(TagKey<T> tag) {
        this.tags.add(tag);
    }

    public Set<T> getObjects() {
        return Set.copyOf(this.objects);
    }

    public Set<TagKey<T>> getTags() {
        return Set.copyOf(this.tags);
    }

    public static <T> Tag<T> of(IntrinsicHolderTagsProvider.IntrinsicTagAppender<T> appender, Consumer<T> consumer) {
        return new Tag<>(appender, consumer);
    }

    public interface Consumer<T> extends java.util.function.Consumer<Tag<T>> {}
}
