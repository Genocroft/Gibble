package com.genocraft.gibble.entity.entity;

import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;

public class CustomMovementGoal extends Goal {

    private PathfinderMob mob;
    private  RandomSource random;

    private double jumpDelay;
    private int minDelay;
    private int maxDelay;

    private double jumpStrength;
    private double moveStrength;

    public CustomMovementGoal(PathfinderMob mob, int minDelay, int maxDelay, double jumpStrength, double moveStrength) {
        this.mob = mob;
        this.random = mob.getRandom();
        this.minDelay = minDelay;
        this.maxDelay = maxDelay;
        this.jumpStrength = jumpStrength;
        this.moveStrength = moveStrength;
        this.jumpDelay = 0;
    }

    @Override
    public boolean canUse() {
        return true;
    }

    @Override
    public boolean canContinueToUse() {
        return true;
    }

    @Override
    public void tick() {
        if (mob.onGround()) {
            LivingEntity target = mob.getTarget();
            if (target != null && target.isAlive()) {
                double x =  target.getX() - mob.getX();
                double y = target.getY() - mob.getY();
                float rotation = (float)(Mth.atan2(y,x) * (180 / Math.PI) - 90);
            }
        }
    }
}