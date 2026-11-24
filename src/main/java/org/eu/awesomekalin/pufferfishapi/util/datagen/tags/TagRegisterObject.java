package org.eu.awesomekalin.pufferfishapi.util.datagen.tags;

import org.eu.awesomekalin.pufferfishapi.holders.TagKeyHolder;

import javax.annotation.Nullable;

public record TagRegisterObject(Object[] objects, String modId, String tagId, @Nullable TagKeyHolder<?> tagKeyHolder) {
}
