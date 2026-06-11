package net.alexthedolphin0.hexsable.mixin;

import at.petrak.hexcasting.api.casting.eval.CastingEnvironment;
import at.petrak.hexcasting.api.mod.HexConfig;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.Sable;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CastingEnvironment.class)
class CastingEnvironmentMixin {
    @Shadow
    @Final
    protected ServerLevel world;

    @WrapMethod(method = "isVecInRange")
    private boolean isVecInRange(Vec3 vec, Operation<Boolean> original) {
        return original.call(Sable.HELPER.projectOutOfSubLevel(world,vec));
    }
}