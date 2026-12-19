package com.techmonkey.wavingflags.client;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Direction;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

public class FlagRenderState extends BlockEntityRenderState {
    public Direction facing = Direction.NORTH;
    public int size = 1;
    public DyeColor baseColor = DyeColor.WHITE;
    public BannerPatternLayers patterns = BannerPatternLayers.EMPTY;
    public float time;
    public float seed;
    public int rotation;
    /** True when Living Wind supplies the wind; the fields below are then used. */
    public boolean livingWind;
    /** Horizontal direction the flag flies toward (unit vector). */
    public float flyX;
    public float flyZ;
    /** Smoothed wind strength (Living Wind units, about 0 to 2.5). */
    public float windStrength;
    /** Wave phase, accumulated so changing wind speed never makes the cloth jump. */
    public float phase;
}
