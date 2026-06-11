package net.alexthedolphin0.hexsable.mixin;

import at.petrak.hexcasting.api.casting.circles.CircleExecutionState;
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment;
import at.petrak.hexcasting.api.casting.eval.env.CircleCastEnv;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.api.SubLevelHelper;
import dev.ryanhcode.sable.sublevel.SubLevel;
import dev.ryanhcode.sable.sublevel.system.SubLevelPhysicsSystem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CircleCastEnv.class)
public abstract class CircleCastEnvMixin extends CastingEnvironment {
    protected CircleCastEnvMixin(ServerLevel world) {
        super(world);
    }
    @Shadow
    public abstract CircleExecutionState circleState();

    @WrapOperation(method = "isVecInRangeEnvironment", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/AABB;contains(Lnet/minecraft/world/phys/Vec3;)Z"))
    private boolean isVecInRangeEnvironment(AABB instance, Vec3 vec, Operation<Boolean> original) {
        CircleExecutionState state = this.circleState();
        SubLevel subLevel = Sable.HELPER.getContaining(this.world, state.impetusPos);
        if (subLevel==null) return original.call(instance,vec);
        return original.call(instance, subLevel.logicalPose().transformPositionInverse(vec));
    }
}