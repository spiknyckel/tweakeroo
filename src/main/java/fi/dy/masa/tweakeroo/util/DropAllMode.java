package fi.dy.masa.tweakeroo.util;

import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.value.BaseOptionListConfigValue;

public class DropAllMode extends BaseOptionListConfigValue
{
    public static final DropAllMode ALL   = new DropAllMode("all",     "tweakeroo.label.drop_all_mode.all");
    public static final DropAllMode LEAVE = new DropAllMode("leave",   "tweakeroo.label.drop_all_mode.leave");

    public static final ImmutableList<DropAllMode> VALUES = ImmutableList.of(ALL, LEAVE);

    private DropAllMode(String name, String translationKey)
    {
        super(name, translationKey);
    }
}
