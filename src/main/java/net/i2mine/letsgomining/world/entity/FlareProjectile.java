package net.i2mine.letsgomining.world.entity;

import net.i2mine.letsgomining.particles.ParticleTypesLGM;
import net.minecraft.core.particles.ColorParticleOption;
import net.minecraft.core.particles.ParticleTypes;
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
    private int life = 0;
    private final int maxLife = 160;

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
    protected void defineSynchedData(SynchedEntityData.@NotNull Builder builder) {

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
            for (int i = 0; i < 8; i++) {
                double dx = random.nextFloat()-0.49;
                double dy = random.nextFloat()-0.49;
                double dz = random.nextFloat()-0.49;
                for (ServerPlayer player : level.players())
                    level.sendParticles(player, ColorParticleOption.create(ParticleTypesLGM.FLARE_SMOKE.get(), 1, 0, 0), true, this.getX() + dx, this.getY() + dy, this.getZ() + dz, 0, 0, 0, 0, 0);
            }
        }
    }

    @Override
    public boolean canUsePortal(boolean allowPassengers) {
        return true;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.003;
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
}
