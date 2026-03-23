package net.i2mine.letsgomining.world.entity;

import net.i2mine.letsgomining.particles.ParticleTypesLGM;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class FlareProjectile extends Projectile {
    private static final EntityDataAccessor<Integer> COLOR = SynchedEntityData.defineId(FlareProjectile.class, EntityDataSerializers.INT);
    private int life = 0;
    private final int maxLife = 180;

    public FlareProjectile(EntityType<? extends FlareProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public FlareProjectile(double x, double y, double z, Level level) {
        this(EntityTypesLGM.FLARE.get(), level);
        this.setPos(x, y, z);
    }

    public FlareProjectile(LivingEntity owner, Level level) {
        this(owner.getX(), owner.getEyeY() - 0.1F, owner.getZ(), level);
        this.setOwner(owner);
    }

    @Override
    protected @NotNull MovementEmission getMovementEmission() {
        return MovementEmission.NONE;
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    @Override
    public boolean isPickable() {
        return false;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(COLOR, 0xFF0000);
    }

    public int getColor() {
        return this.entityData.get(COLOR);
    }

    public void setColor(int color) {
        this.entityData.set(COLOR, color);
    }

    @Override
    protected void addAdditionalSaveData(@NotNull CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("Color", this.getColor());
    }

    @Override
    protected void readAdditionalSaveData(@NotNull CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("Color"))
            this.setColor(compound.getInt("Color"));
    }

    @Override
    public void tick() {
        this.life++;
        if (this.life > this.maxLife) {
            this.discard();
            return;
        }
        super.tick();

        HitResult hitresult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
        if (hitresult.getType() != HitResult.Type.MISS && !net.neoforged.neoforge.event.EventHooks.onProjectileImpact(this, hitresult)) {
            this.hitTargetOrDeflectSelf(hitresult);
        }

        this.checkInsideBlocks();
        Vec3 vec3 = this.getDeltaMovement();
        double d0 = this.getX() + vec3.x;
        double d1 = this.getY() + vec3.y;
        double d2 = this.getZ() + vec3.z;
        this.updateRotation();
        if (this.isInWater()) {
            this.discard();
            return;
        }

        this.setDeltaMovement(vec3.scale(0.99F));
        this.applyGravity();
        this.setPos(d0, d1, d2);
        if (this.level() instanceof ServerLevel level) {
            RandomSource random = level.getRandom();
            int color = this.smokeColor();
            for (int i = 0; i < 3; i++) {
                double dx = random.nextFloat()-0.49;
                double dy = random.nextFloat()-0.49;
                double dz = random.nextFloat()-0.49;
                for (ServerPlayer player : level.players())
                    level.sendParticles(player, ColorParticleOption.create(ParticleTypesLGM.FLARE_SMOKE.get(), color), true, this.getX() + dx, this.getY() + dy, this.getZ() + dz, 0, 0, 0, 0, 0);
            }
        }
    }

    @Override
    public boolean canUsePortal(boolean allowPassengers) {
        return true;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.0025;
    }

    @Override
    protected void onHitBlock(@NotNull BlockHitResult result) {
        this.discard();
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance) {
        double d0 = 1024.0 * getViewScale();
        return distance < d0 * d0;
    }

    @Override
    public @NotNull AABB getBoundingBoxForCulling() {
        return super.getBoundingBoxForCulling().inflate(10);
    }

    public int getLifetime() {
        return life;
    }

    public int getMaxLifetime() {
        return maxLife;
    }

    public int smokeColor() {
        int color = this.getColor();
        float factor = 0.8f;
        int r = (int)(((color >> 16) & 0xFF) * factor);
        int g = (int)(((color >> 8) & 0xFF) * factor);
        int b = (int)((color & 0xFF) * factor);

        r = Math.min(255, Math.max(0, r));
        g = Math.min(255, Math.max(0, g));
        b = Math.min(255, Math.max(0, b));

        return (r << 16) | (g << 8) | b;
    }
}
