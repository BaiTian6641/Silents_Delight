package com.scouter.silentsdelight.items;

import com.scouter.silentsdelight.effects.SDEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class SDFoods {
    public static final int BRIEF_DURATION = 600;
    public static final int SHORT_DURATION = 1200;
    public static final int MEDIUM_DURATION = 3600;
    public static final int LONG_DURATION = 6000;

    public static final FoodProperties WARDEN_EAR = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.3F)
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties WARDEN_EAR_ON_A_STICK = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.3F)
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties BAKED_WARDEN_EAR_ON_A_STICK = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.6F)
            .effect(new MobEffectInstance(SDEffects.WARDENS_SENSE, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties WARDEN_EAR_FRIED_RICE = new FoodProperties.Builder()
            .nutrition(14).saturationModifier(0.75f)
            .effect(new MobEffectInstance(ModEffects.COMFORT, LONG_DURATION, 0), 1.0F)
            .effect(new MobEffectInstance(SDEffects.WARDENS_SENSE, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties SCULK_SENSOR_TENDRIL = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(0.1F)
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties SCULK_SENSOR_TENDRIL_ROLL = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(0.6f)
            .build();

    public static final FoodProperties SCULK_SENSOR_TENDRIL_SLICE = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.5f).fast()
            .build();

    public static final FoodProperties SCULK_SENSOR_SPRINKLES = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(0.5f).fast()
            .effect(new MobEffectInstance(SDEffects.WARDENS_SENSE, SHORT_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties SCULK_BARBECUE_STICK = new FoodProperties.Builder()
            .nutrition(8).saturationModifier(0.9f)
            .build();

    public static final FoodProperties SCULK_SOUP = new FoodProperties.Builder()
            .nutrition(12).saturationModifier(0.8f)
            .effect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties SCULK_VEIN_SALAD = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(0.6f)
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0F)
            .build();

    public static final FoodProperties SCULK_CATALYST_PIE_CRUST = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.2f)
            .build();

    public static final FoodProperties SCULK_CATALYST_PIE_SLICE = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.3f).fast()
            .effect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, BRIEF_DURATION, 0, false, false), 1.0F)
            .build();

    public static final FoodProperties SCULK_SHRIEKER_SHAKE = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.3f).alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.ABSORPTION, SHORT_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties WARDEN_HEART = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.6f)
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.WEAKNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties MINCED_WARDEN_HEART = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.3f).fast()
            .effect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.WEAKNESS, BRIEF_DURATION, 0), 1.0F)
            .build();

    public static final FoodProperties WARDEN_HEART_PATTY = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(0.8f).fast()
            .build();

    public static final FoodProperties HEARTBURGER = new FoodProperties.Builder()
            .nutrition(15).saturationModifier(1f).fast()
            .effect(new MobEffectInstance(SDEffects.WARDENS_SENSE, LONG_DURATION, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, BRIEF_DURATION, 2), 1.0F)
            .build();

    public static final FoodProperties PLATE_OF_WARDEN_HEART = new FoodProperties.Builder()
            .nutrition(10).saturationModifier(1f).fast()
            .effect(new MobEffectInstance(SDEffects.WARDENS_SENSE, LONG_DURATION, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, BRIEF_DURATION, 2), 1.0F)
            .build();
}