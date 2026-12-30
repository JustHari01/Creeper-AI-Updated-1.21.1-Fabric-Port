// Modified by JustHari01 on 2026-12-30 for Fabric 1.21.1. See README.md.
package com.srgnis.creeperaiupdated.mixin;

import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.PrioritizedGoal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Set;

@Mixin(ActiveTargetGoal.class)
public interface ActiveTargetGoalAccessor {

    @Accessor("targetClass")
    Class<?> creeperaiupdated$getTargetClass();

    @Accessor("targetPredicate")
    public TargetPredicate getTargetPredicate();
}
