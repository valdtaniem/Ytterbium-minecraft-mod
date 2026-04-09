package dev.yixboost.ytterbium.items;

import dev.yixboost.ytterbium.ModEffects;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.entity.effect.StatusEffectInstance;

public class YtterbiumStaff extends Item {
    public YtterbiumStaff(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        if (world.isClient()) return ActionResult.PASS;

        ServerWorld serverWorld = (ServerWorld) world;

        Vec3d start = user.getEyePos();
        Vec3d end = start.add(user.getRotationVec(1.0F).multiply(12));

        BlockHitResult hit = world.raycast(
                new RaycastContext(start, end,
                        RaycastContext.ShapeType.COLLIDER,
                        RaycastContext.FluidHandling.NONE,
                        user)
        );

        Vec3d terminus = hit.getType() != HitResult.Type.MISS ? hit.getPos() : end;
        Vec3d direction = terminus.subtract(start);
        double length = direction.length();
        Vec3d step = direction.normalize();

        int particleCount = (int)(length * 6);

        for (int i = 0; i < particleCount; i++) {
            double t = (double) i / particleCount;
            Vec3d pos = start.add(step.multiply(t * length));

            if (i % 10 == 0 && i != 0) {
                serverWorld.spawnParticles(
                        ParticleTypes.ELECTRIC_SPARK,
                        pos.x, pos.y, pos.z,
                        2, 0.04, 0.04, 0.04, 0.01
                );
            }
        }

        serverWorld.spawnParticles(ParticleTypes.BUBBLE, terminus.x, terminus.y, terminus.z, 1, 0, 0, 0, 0);
        serverWorld.spawnParticles(ParticleTypes.POOF, terminus.x, terminus.y, terminus.z, 1, 0, 0, 0, 0);
        serverWorld.spawnParticles(ParticleTypes.ELECTRIC_SPARK, terminus.x, terminus.y, terminus.z, 5, 0, 0, 0, 0);

        Box beam = new Box(start.x, start.y, start.z, terminus.x, terminus.y, terminus.z).expand(0.4);

        world.getEntitiesByClass(LivingEntity.class, beam, e -> e != user)
                .forEach(e -> e.addStatusEffect(new StatusEffectInstance(ModEffects.RADIATION, 30, 50)));

        return ActionResult.SUCCESS;
    }

    @Override
    public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {

        double ax = attacker.getX();
        double ay = attacker.getY();
        double az = attacker.getZ();

        double tx = target.getX();
        double ty = target.getY();
        double tz = target.getZ();

        target.setPosition(ax, ay, az);
        attacker.setPosition(tx, ty, tz);
    }
}